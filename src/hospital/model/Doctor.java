package hospital.model;

public class Doctor extends Person {
    private String specialization;
    private String roomNumber;

    // Constructor
    public Doctor(int id, String name, int age, String phone, String specialization, String roomNumber) {
        super(id, name, age, phone);
        setSpecialization(specialization);
        setRoomNumber(roomNumber);
    }

    // Getters

    public String getSpecialization() {
        return specialization;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    // Setters

    public void setSpecialization(String value) {
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("Specialization cannot be blank");
        }
        specialization = value.trim();
    }

    public void setRoomNumber(String value) {
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("Room number cannot be blank");
        }
        roomNumber = value.trim();
    }

    // Methods

    @Override 
    public String getRole() {
        return "Doctor";
    }

    @Override 
    public String summary() {
        return super.summary() + "| Specialization: " + specialization + "| Room Number: " + roomNumber;
    }
}
