package componentScanAnnotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("employee")//default should the class name without uppercase
public class Employee {
    @Value("2003150")
    private int EmplyeeID;
    @Value("${java.home}")
    private String firstName;
    private String lastName;

    @Value("#{4*4}")
    private double salary;

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getEmplyeeID() {
        return EmplyeeID;
    }

    public void setEmplyeeID(int emplyeeID) {
        EmplyeeID = emplyeeID;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "EmplyeeID=" + EmplyeeID +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + salary +
                '}';
    }
}
