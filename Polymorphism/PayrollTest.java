public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama", "E001", 2000),
            new HourlyEmployee("Kofi", "E002", 20, 170),
            new CommissionEmployee("Yaw", "E003", 1500, 10000, 0.05),
            new Intern("Abena", "E004")
        };

    
    for (Employee e : staff) {
    System.out.println(e);
    System.out.println("Total Payroll: GHS " +
    Payroll.totalPayroll(staff));
    System.out.println("Ama's Bonus: GHS " +
    Payroll.calculateBonus(staff[0]));
    System.out.println("Ama's 15% Bonus: GHS " +
    Payroll.calculateBonus(staff[0], 0.15));
    
}
    

for (Employee e : staff) {
    System.out.println(Payroll.describe(e));
}

}
}