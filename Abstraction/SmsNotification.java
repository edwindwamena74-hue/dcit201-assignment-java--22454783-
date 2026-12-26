public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
    super(recipient, message);
}
@Override
public String getChannel(){
    return "SMS";
}
@Override
public boolean isValidRecipient(){
    return getRecipient().matches("0[0-9]{9}");

}
@Override
public double getCost(){
    return(getMessage().length()/160.0)*0.05;

}@Override
public String schedule(String dateTime){
    return "Sms scheduled for " +dateTime
    + " to " + getRecipient();
}

}
