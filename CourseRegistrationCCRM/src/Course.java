public class Course {
    private String code;
    private String name;
    private int credits;

    // Constructor
    public Course(String code, String name, int credits) {
        this.code = code;
        this.name = name;
        this.credits = credits;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCredits() { return credits; }

    // To display course details
    @Override
    public String toString() {
        return code + " - " + name + " (" + credits + " credits)";
    }
}
