package pl.kul.quick_show_reservation_system.service;

import pl.kul.quick_show_reservation_system.model.Reservation;
import pl.kul.quick_show_reservation_system.model.UserModel;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private static final String RESERVATIONS_FILE = "database/reservations.txt";
    private final List<Reservation> reservations = new ArrayList<>();

    public void updateReservations() {
        try (BufferedReader reader = new BufferedReader(new FileReader(RESERVATIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                reservations.add(parseReservation(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Reservation parseReservation(String line) {
        String[] parts = line.split(";");
        if (parts.length < 5) return null;

        Reservation reservation = new Reservation();
        UserModel user = new UserModel();
        user.setUsername(parts[0]);
        reservation.setUser(user);
        reservation.setSeatType(parts[1]);
        reservation.setRowNumber(parts[2]);
        reservation.setSeatNumber(parts[3]);
        reservation.setReservationTime(LocalDateTime.parse(parts[4], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        return reservation;
    }

}
