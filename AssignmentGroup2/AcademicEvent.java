package AssignmentGroup2;


public class AcademicEvent extends Event {

    private double fund;

   
    public AcademicEvent() {
        super();
        fund = 0.0;
    }

   
    public AcademicEvent(String eventId, String eventName,
                         double expenses, int participants, double fund) {

        super(eventId, eventName, expenses, participants);
        this.fund = fund;
    }

  
    public double getFund() {
        return fund;
    }

   
    public void setFund(double fund) {
        this.fund = fund;
    }

    
    @Override
    public double calculateRevenue() {
        return fund - getExpenses();
    }

    
    @Override
    public String toString() {

        return super.toString()
            + String.format(
                "\nEvent Type: Academic Event"
                + "\nCollege Fund: RM %.2f"
                + "\nNet Revenue: RM %.2f",
                fund, calculateRevenue()
            );
    }
}
