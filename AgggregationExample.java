class Department{
    private String location;

    public Department(String location) {
        this.location = location;
    }
    public String getLocation() {
        return location;
    }

}
class Student{
    private String name;
    private int age;
    private Department[] department;
    public Department[] getDepartment() {
        return department;
    }
    Student(String name,int age, Department[] department){
        this.name = name;
        this.age = age;
        this.department = department;
    }
    public void showDetails() {
        

        for (Department dept : getDepartment()) {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Departments:");
            System.out.println(dept.getLocation());
            
        }
    }
}
class AgggregationExample {
    public static void main(String[] args) {
        Department department1 = new Department("cs");
        Department department2 = new Department("it");
        Department[] departments = { department1, department2 };
        Student student = new Student("Taro Sakamoto", 20, departments);
        student.showDetails();
    }
}