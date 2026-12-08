package Practice.ParkingLot;

public class Exit {


    private Payment payment = new Payment();;

    public void exitVehicle(ParkingLotManager parkingLotManager, TicketManager ticketManager, String ticketId){
        boolean isValidTicket = ticketManager.findTicket(ticketId);
        Ticket ticket = ticketManager.getTicket(ticketId);
        if (isValidTicket) {
            boolean isPaymentDone = payment.payment();
            if (isPaymentDone) {
                System.out.println("Payment is done. Vehicle can exit.");
                parkingLotManager.removeVehicle(ticket);
            } else {
                System.out.println("Payment is not done. Please complete the payment before exiting.");
            }
        }else{
            System.out.println("Invalid Ticket ID. Cannot update parking lot.");
        }
    }
}
