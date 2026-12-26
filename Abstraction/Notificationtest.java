public class Notificationtest {
public static void main(String[] args) {

NotificationService service = new NotificationService();
SmsNotification sms = new SmsNotification(
        "0241234567", "Your registration was successful.");

EmailNotification email = new EmailNotification(
        "student@gmail.com", "Welcome to our notification service.");

PushNotification push = new PushNotification(
        "tok_12345678", "You have a new notification.");

SmsNotification invalidSms = new SmsNotification(
        "1234567890", "This number is invalid.");
        service.add(sms);
        SmsNotification longSms = new SmsNotification(
        "0551234567",
        "I was walking down the road and i saw a nice lady. "
        + "i got her number and we starting talking "
        + "now i have a date tommorow."
        
);
service.add(longSms);
double totalCost = service.sendAll();

System.out.println("Total notification cost: GHS " + totalCost);
service.scheduleAll("Monday 10:00 AM");
}

}
