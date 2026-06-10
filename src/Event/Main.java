package Event;

public class Main {
    public static void main(String[] args) {
        PasswordChangeEvent eventOne = new PasswordChangeEvent("3424324");
        AccountTransferEvent eventTwo = new AccountTransferEvent("2345");
        MissedPaymentEvent eventThree = new MissedPaymentEvent("423424");

        Event[] events = {eventOne, eventTwo, eventThree};

        for(Event e : events) {
            System.out.println(e.getTimeStamp());
            e.process();
            System.out.println();
        }
    }
}
