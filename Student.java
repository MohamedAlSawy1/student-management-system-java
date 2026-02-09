public class Student {

    private int id;
    private String name;
    private int age;
    private String major;

    // Constructor
    public Student(int id, String name, int age, String major) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.major = major;
    }

    // Getters & Setters (Encapsulation)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // Display student info
    public void displayStudent() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Major: " + major);
    }
}
