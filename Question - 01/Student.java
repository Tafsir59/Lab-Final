public class Student {
    private String id;
    private String name;
    private double cgpa;

    public Student(String id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        setCgpa(cgpa);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 4.0) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA. Must be between 0.0 and 4.0");
            this.cgpa = 0.0;
        }
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", CGPA: " + cgpa);
    }

    public static void main(String[] args) {
        Student s1 = new Student("IT24021", "Alice", 3.8);
        s1.display();

        Student s2 = new Student("IT24022", "Bob", 4.5);
        s2.display();

        s2.setCgpa(3.5);
        s2.display();
    }
}
