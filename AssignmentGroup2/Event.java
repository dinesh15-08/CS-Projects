package AssignmentGroup2;


public abstract class Event implements Registrable {

    private String eventId;
    private String eventName;
    private double expenses;
    private int registeredParticipants;

   
    public Event() {
        eventId = "N/A";
        eventName = "Unnamed Event";
        expenses = 0.0;
        registeredParticipants = 0;
    }

   
    public Event(String eventId, String eventName, double expenses,
                 int registeredParticipants) {

        this.eventId = eventId;
        this.eventName = eventName;
        this.expenses = expenses;
        this.registeredParticipants = registeredParticipants;
    }

    
    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public double getExpenses() {
        return expenses;
    }

    public int getRegisteredParticipants() {
        return registeredParticipants;
    }

   
    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setExpenses(double expenses) {
        this.expenses = expenses;
    }

    public void setRegisteredParticipants(int participants) {
        this.registeredParticipants = participants;
    }

    
    @Override
    public void register() {
        registeredParticipants++;
    }

  
    @Override
    public int viewRegisteredNumber() {
        return registeredParticipants;
    }

    
    public abstract double calculateRevenue();

    
    @Override
    public String toString() {
        return String.format(
            "Event ID: %s\nEvent Name: %s\nExpenses: RM %.2f\nParticipants: %d",
            eventId, eventName, expenses, registeredParticipants
        );
    }
}
