package hospital.model;

public class Patient extends Person {
    private String ailment;
    private String bloodGroup;

    //Constructor
    public Patient(int id, String name, int age, String phone, String ailment, String bloodGroup) {
        super(id, name, age, phone);
        setAilment(ailment);
        setBloodGroup(bloodGroup);
    }

    //Getters

    public String getAilment() {
        return ailment;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    //Setters

    public void setAilment(String ailment) {
        if(ailment == null || ailment.isBlank()) {
            throw new IllegalArgumentException("Ailment cannot be null or blank");
        }
        this.ailment = ailment;
    }

    public void setBloodGroup(String bloodGroup) {
        if(bloodGroup == null || bloodGroup.isBlank() || !bloodGroup.matches("(?i)A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-")) {
            throw new IllegalArgumentException("Enter a valid blood group");
        }
        this.bloodGroup = bloodGroup.toUpperCase();
    }

    // Methods

    @Override 
    public String getRole() {
        return "Patient";
    }
    
    @Override
    public String summary() {
        return super.summary() + " | Ailment: " + ailment + " | Blood Group: " + bloodGroup;
    }
}
