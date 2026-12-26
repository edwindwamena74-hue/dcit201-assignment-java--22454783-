public class Vipbus extends Vehicle{
private boolean hasWifi;
Vipbus(String registrationNumber, int Capacity, double baseFare,String company,boolean hasWifi){
super(registrationNumber, Capacity, baseFare);
}
@Override
public double calculateFare(double km){
return 1.5 *super.calculateFare(km);
}

@Override
public String getDetails(){
    return super.getDetails() + "|  Wifi Availability " +(hasWifi ? "Yes"  :  "No");
}
}


