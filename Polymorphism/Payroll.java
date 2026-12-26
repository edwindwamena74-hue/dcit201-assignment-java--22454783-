public class Payroll {
public static double totalPayroll(Employee[] staff){
    double total=0;
    for (Employee e: staff){
        total+=e.calculatepay();

    }
    return total;
}
public static double calculateBonus(Employee e){
    return 0.10*e.calculatepay();
    
}
public static double calculateBonus(Employee e, double percent){
    return percent*e.calculatepay();
}
public static String describe(Employee e) {
    if (e instanceof HourlyEmployee h) {
        return "Hours worked: " + h.getHoursWorked();
    }
    else if (e instanceof CommissionEmployee c) {
        return "Total sales: GHS " + c.getSalesTotal();
    }
    else {
        return "Employee role: " + e.getRole();
    }
}
}