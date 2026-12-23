package AssignmentGroup2;


public class NonAcademicEvent extends Event {

    private double registrationFee;

    
    public NonAcademicEvent() {
        super();
        registrationFee = 0.0;
    }

  
    public NonAcademicEvent(String eventId, String eventName,
                            double expenses, int participants,
                            double registrationFee) {

        super(eventId, eventName, expenses, participants);
        this.registrationFee = registrationFee;
    }

   
    public double getRegistrationFee() {
        return registrationFee;
    }


    public void setRegistrationFee(double registrationFee) {
        this.registrationFee = registrationFee;
    }

    
    @Override
    public double calculateRevenue() {

        double grossRevenue =
            getRegisteredParticipants() * registrationFee;

        return grossRevenue - getExpenses();
    }

    
    @Override
    public String toString() {

        return super.toString()
            + String.format(
                "\nEvent Type: Non-Academic Event"
                + "\nRegistration Fee: RM %.2f"
                + "\nNet Revenue: RM %.2f",
                registrationFee, calculateRevenue()
            );
    }
}
