package hospital.model;

// Abstract class for person
public abstract class Person {
    private final int id;
    private String name;
    private int age;
    private String phone;

    // Protected Constructor
    protected Person(int id, String name, int age, String phone) {
        this.id = id;
        setName(name);
        setAge(age);
        setPhone(phone);
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    // Setters

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        this.age = age;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isEmpty() || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits");
        }
        this.phone = phone;
    }

    // Abstract method to be implemented by subclasses
    public abstract String getRole();

    // Method to return a summary of the person's information
    public String summary() {
        return getRole() + "| ID:"+ id + "| Name: " + name + "| Age: " + age + "| Phone: " + phone;
    }
}
