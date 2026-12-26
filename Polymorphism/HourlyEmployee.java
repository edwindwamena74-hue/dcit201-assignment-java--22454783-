public class HourlyEmployee extends Employee {
private double hourlyRate;
private double hoursWorked;

public HourlyEmployee(String name, String staffId,double hourlyRate,double hoursWorked){
super(name, staffId, 0);
this.hourlyRate=hourlyRate;
this.hoursWorked=hoursWorked;
}
@Override
public double calculatepay(){
    if(hoursWorked>160){
        return (160*hourlyRate) +((hoursWorked-160))*hourlyRate*1.5;
    }
    return hourlyRate*hoursWorked;
}

@Override
public String getRole(){

return "Hourly";
}
public double getHoursWorked(){
    return hoursWorked;
}


}
