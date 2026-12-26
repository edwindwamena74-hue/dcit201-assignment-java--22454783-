public class Employee {
private String name;
private String staffId;
private double monthlySalary;

public Employee(String name,String staffId, double monthlySalary ){
    this.name=name;
    this.staffId=staffId;
    this.monthlySalary=monthlySalary;


}

public String getName(){
    return name;
}
public String getStaffId(){
    return staffId;

}
public String getRole(){
    return "Salaried";
}
public double calculatepay(){
    return monthlySalary;
}


@Override
public String toString(){
   return "Emplyee ID: " + staffId
   + "| Name: " + name
   + "| Role: " + getRole()
   + "| Pay: GHS " + calculatepay();
}
}
