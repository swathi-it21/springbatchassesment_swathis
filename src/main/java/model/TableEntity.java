package model;

import model.Reservation;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class TableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int tableId;

    private int capacity;
    private String location;

    @OneToMany(mappedBy = "tableEntity", cascade = CascadeType.ALL)
    private Set<Reservation> reservations = new HashSet<>();

    // Getters and Setters
    public int getTableId() { return tableId; }
    public void setTableId(int tableId) { this.tableId = tableId; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Set<Reservation> getReservations() { return reservations; }
    public void setReservations(Set<Reservation> reservations) { this.reservations = reservations; }
}
