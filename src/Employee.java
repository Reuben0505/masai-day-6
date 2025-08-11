public class Employee {
    Integer empID;
    String eName;
    double Salary;

    public Employee(){
    }
    public Employee(Integer empID, String eName, double salary) {
        this.empID = empID;
        this.eName = eName;
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empID=" + empID +
                ", eName='" + eName + '\'' +
                ", Salary=" + Salary +
                '}';
    }

    public Integer getEmpID() {
        return empID;
    }

    public void setEmpID(Integer empID) {
        this.empID = empID;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }
}
