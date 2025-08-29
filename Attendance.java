import java.util.Arrays;
import java.util.Scanner;


abstract class Person {
    private String name;
    private int id;
    private String department;

    public Person(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public String getName() 
    {
        return name; 
    }
    public int getId() 
    {
        return id; 
    }
    public String getDepartment() 
    {
        return department; 
    }

    public void setName(String name) 
    {
        this.name = name; 
    }
    public void setId(int id) 
    {
        this.id = id; 
    }
    public void setDepartment(String department) 
    {
        this.department = department; 
    }

    abstract void showdetails();
}

class Employee extends Person {
    static int employeeCount = 0;

    public Employee(String name, int id, String department) {
        super(name, id, department);
        employeeCount++;
    }

    static void showEmployeeCount() {
        System.out.println("Total employee count: " + employeeCount);
    }

    @Override
    public void showdetails() {
        System.out.println("Employee Details:");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Department: " + getDepartment());
    }
}

interface Markable {
    void markAttendance();
    int calculatePresentDays();
}


class AttendanceEmployee extends Employee implements Markable {
    private int[] attendanceArray;

    public AttendanceEmployee(String name, int id, String department) {
        super(name, id, department);
        this.attendanceArray = new int[7];
    }

    @Override
    public void markAttendance() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Attendance (7 values of 0/1):");
        for (int i = 0; i < 7; i++) {
            attendanceArray[i] = sc.nextInt();
            while (attendanceArray[i] != 0 && attendanceArray[i] != 1) {
                System.out.println("Invalid input! Please enter 0 for absent and 1 for present.");
                attendanceArray[i] = sc.nextInt();
            }
        }
    }

    @Override
    public int calculatePresentDays() {
        int count = 0;
        for (int i : attendanceArray) {
            if (i == 1) count++;
        }
        return count;
    }

    public void displayAttendance() {
        System.out.println("Attendance: " + Arrays.toString(attendanceArray));
        System.out.println("Total Present Days: " + calculatePresentDays());
    }
}

class Helper {
    static void printInstructions() {
        System.out.println("Please enter attendance for 7 days.");
        System.out.println("Enter 0 for absent and 1 for present.");
    }
}

// 6. Main Class
public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Helper.printInstructions();
        AttendanceEmployee[] employees = new AttendanceEmployee[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            while (true) {
                boolean hasNumber = false;
                for (char c : name.toCharArray()) {
                    if (Character.isDigit(c)) {
                        hasNumber = true;
                        break;
                    }
                }
                if (hasNumber) {
                    System.out.println("Invalid input! Name should not contain numbers.");
                    System.out.print("Please re-enter Name: ");
                    name = sc.nextLine();
                } else {
                    break;
                }
            }
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            employees[i] = new AttendanceEmployee(name, id, department);
            employees[i].markAttendance();
        }

        for (AttendanceEmployee emp : employees) {
            emp.showdetails();
            emp.displayAttendance();
        }

        Employee.showEmployeeCount();

        sc.close();
    }
    
}


