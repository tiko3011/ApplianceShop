package Users;

public class Employee extends User{
    private String department;

    public Employee(int id, String name, String email, String password, String department) {
        super(id, name, email, password);
        this.department = department;
    }
    public Employee(){

    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }



    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
