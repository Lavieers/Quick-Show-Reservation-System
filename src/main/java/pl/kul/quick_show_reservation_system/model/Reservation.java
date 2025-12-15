package pl.kul.quick_show_reservation_system.model;

import java.time.LocalDateTime;

public class Reservation {
    private UserModel user;
    private String seatType;
    private String rowNumber;
    private String seatNumber;
    private LocalDateTime reservationTime;

    public Reservation() {
    }

    public Reservation(UserModel user, String seatType, String rowNumber, String seatNumber, LocalDateTime reservationTime) {
        this.user = user;
        this.seatType = seatType;
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
        this.reservationTime = reservationTime;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        this.seatType = seatType;
    }

    public String getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(String rowNumber) {
        this.rowNumber = rowNumber;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    public String getUsername() {
        return user != null ? user.getUsername() : null;
    }

    public String getCustomerName() {
        return user != null ? user.getFirstName() + " " + user.getLastName() : null;
    }
}
