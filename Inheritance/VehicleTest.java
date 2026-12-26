public class VehicleTest {
public static void main(String[] args) {
    Vehicle[] vehicles = {
    new Vehicle("GR-1234-24", 15, 10.0),
    new Trotro("GR-5678-24", 18, 5.0, "Madina-Circle"),
    new Taxi("GR-9012-24", 10.0, true),
    new IntercityBus("GR-3456-24", 50, 20.0, "VIP Jeoun"),
    new Vipbus("GR-7890-24", 45, 30.0, "STC", true)

    
};
for(Vehicle v : vehicles){
    System.out.println(v.getDetails());
    System.out.println("Fare for 20km: GHS  " + v.calculateFare(20));
}
}
}
