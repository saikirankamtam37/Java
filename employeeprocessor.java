public class employeeprocessor {
    public static void main(String[] args) {
        // ELC
        employee obj = new employee(201, "bob", 5);
        obj.setEmpdesg("junior");
        obj.setEmpsal(50000);
        obj.display();
        obj.promoteemployee();
    }
}
