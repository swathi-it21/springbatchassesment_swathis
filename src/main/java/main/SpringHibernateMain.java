package main;

import model.Customer;
import model.Reservation;
import model.TableEntity;
import model.Order;
import model.OrderItem;
import model.MenuItem;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;                 

import java.time.LocalDate;
import java.time.LocalTime;

public class SpringHibernateMain {
    public static void main(String[] args) {
        // Load Hibernate configuration
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Customer.class);
        cfg.addAnnotatedClass(Reservation.class);
        cfg.addAnnotatedClass(TableEntity.class);
        cfg.addAnnotatedClass(Order.class);
        cfg.addAnnotatedClass(OrderItem.class);
        cfg.addAnnotatedClass(MenuItem.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        try {
            // Create customer
            Customer customer1 = new Customer();
            customer1.setName("John Doe");
            customer1.setEmail("john@example.com");
            customer1.setPhone("1234567890");

            // Create table (Hibernate will auto-generate tableId)
            TableEntity table1 = new TableEntity();
            table1.setCapacity(4);
            table1.setLocation("Near Window");

            // Create reservation
            Reservation reservation1 = new Reservation();
            reservation1.setDate(LocalDate.of(2025, 9, 1));   // yyyy, MM, dd
            reservation1.setTime(LocalTime.of(19, 30));       // hh, mm
            reservation1.setCustomer(customer1);
            reservation1.setTableEntity(table1);

            // Link reservation with customer and table
            customer1.getReservations().add(reservation1);
            table1.getReservations().add(reservation1);

            // Create menu items
            MenuItem pizza = new MenuItem();
            pizza.setName("Margherita Pizza");
            pizza.setPrice(350.0);

            MenuItem pasta = new MenuItem();
            pasta.setName("Pasta Alfredo");
            pasta.setPrice(400.0);


            // Create order
            Order order1 = new Order();
            order1.setDate(LocalDate.of(2025, 9, 1)); // matches the field "date"
            order1.setCustomer(customer1);


            // Create order items
            OrderItem item1 = new OrderItem();
            item1.setOrder(order1);
            item1.setMenuItem(pizza);
            item1.setQuantity(2);

            OrderItem item2 = new OrderItem();
            item2.setOrder(order1);
            item2.setMenuItem(pasta);
            item2.setQuantity(1);

            // Add items to order
            order1.getOrderItems().add(item1);
            order1.getOrderItems().add(item2);

            // Link order to customer
            customer1.getOrders().add(order1);

            // Persist entities
            session.persist(customer1);  // cascades save to reservation + order
            session.persist(table1);
            session.persist(pizza);
            session.persist(pasta);

            tx.commit();
            System.out.println(" Data saved successfully!");
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}
