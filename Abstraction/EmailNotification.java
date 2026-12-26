public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
    super(recipient, message);
}
@Override
public String getChannel() {
    return "Email";
}
@Override
public boolean isValidRecipient() {
    String email = getRecipient();

    int atPosition = email.indexOf("@");
    int dotPosition = email.indexOf(".", atPosition);

    return atPosition > 0 && dotPosition > atPosition;
}
@Override
public double getCost() {
    return 0.0;
}
@Override
public String schedule(String dateTime) {
    return "Email scheduled for " + dateTime
            + " to " + getRecipient();
}


}
