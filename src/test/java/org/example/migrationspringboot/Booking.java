package org.example.migrationspringboot;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Booking {
    private String customerName;

    private String phoneNumber;

    @Email(message = "L'adresse email est invalide")
    private String email;

    @Max(value = 9, message = "Les numéros de chambres sont compris entre 1 à 9 uniquement")
    private int roomNumber;

    private String roomDescription;

    @NotNull(message = "La date est obligatoire")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate bookingDate;

    // Constructeur par défaut (Indispensable pour Jackson/JSON)
    public Booking() {}

    // Constructeur complet
    public Booking(String customerName, String phoneNumber, String email, int roomNumber, String roomDescription, LocalDate bookingDate) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.roomNumber = roomNumber;
        this.roomDescription = roomDescription;
        this.bookingDate = bookingDate;
    }

    // Getters et Setters
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String name) { this.customerName = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phone) { this.phoneNumber = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomDescription() { return roomDescription; }
    public void setRoomDescription(String desc) { this.roomDescription = desc; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate date) { this.bookingDate = date; }
}