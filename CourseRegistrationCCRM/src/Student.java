import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Course> registeredCourses;

    public Student(String name) {
        this.name = name;
        this.registeredCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Course> getRegisteredCourses() {
        return registeredCourses;
    }

    // Calculate total credits
    public int getTotalCredits() {
        int total = 0;
        for (Course c : registeredCourses) {
            total += c.getCredits();
        }
        return total;
    }

    // Add a course if credit limit is okay
    public boolean addCourse(Course course) {
        if (getTotalCredits() + course.getCredits() <= 21) {
            registeredCourses.add(course);
            return true;
        } else {
            return false;
        }
    }

    // Drop a course
    public boolean dropCourse(String courseCode) {
        for (Course c : registeredCourses) {
            if (c.getCode().equals(courseCode)) {
                registeredCourses.remove(c);
                return true;
            }
        }
        return false;
    }
}
