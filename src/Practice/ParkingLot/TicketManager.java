package Practice.ParkingLot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class TicketManager {
    private final HashMap<String, Ticket> activeTickets = new HashMap<>();

    public Ticket issueTicekt(Vehicle vehicle, int[] parkedSpot) {

        String vehicleType = vehicle.getVehicleType();
        String vehicleNumber = vehicle.getVehicleNumber();

        // 2. Generate a clean 4-digit random integer (1000 to 9999) instead of a decimal
        int randomSeq = (int) (Math.random() * 9000) + 1000;
        LocalDateTime now = LocalDateTime.now();
        // 3. Create the composite Ticket ID (e.g., TKT-20261203-4821)
        String datePart = now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String ticketId = String.format("TKT-%s-%04d", datePart, randomSeq);
        // 4. Format a readable entry timestamp
        String entryTime = now.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));

        int row = parkedSpot[0];
        int col = parkedSpot[1];
        String spotLocation = String.format("R%dC%d", row, col);

        // 5. Return the receipt using the formatted 'ticket' string
        Ticket ticket = new Ticket(ticketId, entryTime, vehicleType, vehicleNumber, parkedSpot);
        saveTicket(ticket);
        activeTickets.put(ticketId,ticket);
        return ticket;
    }
    public void saveTicket(Ticket ticket) {
            String vehicleType = ticket.getVehicleType();
            String vehicleNumber = ticket.getVehicleNumber();
            int[] parkingSpot = ticket.getParkingSpot();
            String ticketId = ticket.getTicketId();
            String entryTime = ticket.getEntryTime();

            String spotLocation = String.format("R%dC%d", parkingSpot[0], parkingSpot[1]);
        System.out.println( """
       ========================================
                SMART PARKING RECEIPT
       ========================================
       Ticket ID    : %s
       Entry Time   : %s
       Vehicle Type : %s
       Vehicle No.  : %s
       Parking Spot : %s
       ========================================
       Please keep this ticket for exit billing.
       """.formatted(
                    ticketId, // Fixed: was previously passing 'ticketNo'
                    entryTime,
                    vehicleType,
                    vehicleNumber,
                    spotLocation
            )
        );
    }

    public Boolean findTicket(String ticketId) {
        return activeTickets.containsKey(ticketId);
    }
    public Ticket getTicket(String ticketId) {
        boolean isValidTicket = findTicket(ticketId);
        if (isValidTicket){
            return activeTickets.get(ticketId);
        }
        return null;
    }



    public void removeTicket(String ticketId) {
        activeTickets.remove(ticketId);
    }

    public List<Ticket> getTicketList(String vehicleType) {
        return activeTickets.values().stream().filter(x -> x.getVehicleType().equalsIgnoreCase(vehicleType)).toList();
    }
}
