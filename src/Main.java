import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        //Сourses
        Course pl2 = new Course("Programming Languages II", "Azhar Kazakbaeva", 6);
        Course discrete = new Course("Discrete Mathematics I", "Lilia Abdieva", 6);
        Course calculus = new Course("Calculus II", "Huseyin Chebsi", 6);
        Course english = new Course("English Language II", "Murrey Elder", 4);


        // Plan Items (polymorphism)
        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new AssignmentTask("Lab 2", pl2, 3, 2));
        items.add(new ExamPreparation("Midterm Prep", discrete, 5, 4));
        items.add(new AssignmentTask("Integration Practice", calculus, 4, 3));
        items.add(new ClubEvent("Debate Club Meeting", 1, 1));

        System.out.println("=== ALL PLAN ITEMS ===");
        for (PlanItem item : items) {
            item.printInfo();   // polymorphism
        }

        // Mark first item completed
        items.get(0).markCompleted();

        // Calculate total remaining hours
        int total = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                total += item.getEstimatedHours();
            }
        }
        System.out.println("\nTotal remaining hours: " + total);


        // Find most urgent
        PlanItem mostUrgent = items.get(0);
        for (PlanItem item : items) {
            if (item.calculateUrgency() < mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("\nMost urgent activity:");
        mostUrgent.printInfo();
    }
}

//SUPERCLASS
class PlanItem {

    protected String title;
    protected int daysUntil;
    protected int estimatedHours;
    protected boolean completed;

    public PlanItem(String title, int daysUntil, int estimatedHours) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    public void markCompleted() {
        completed = true;
    }
    public boolean isCompleted() {
        return completed;
    }
    public int getEstimatedHours() {
        return estimatedHours;
    }
    public int calculateUrgency() {
        return daysUntil;
    }
    public void printInfo() {
        System.out.println("PlanItem: " + title +
                ", Days left: " + daysUntil +
                ", Completed: " + completed);
    }
}

//ASSIGNMENT
class AssignmentTask extends PlanItem {

    private Course course;

    public AssignmentTask(String title, Course course,
                          int estimatedHours, int daysUntil) {
        super(title, daysUntil, estimatedHours);
        this.course = course;
    }
    @Override
    public int calculateUrgency() {
        return daysUntil - 1; // assignments more urgent
    }
    @Override
    public void printInfo() {
        System.out.println("Assignment: " + title +
                ", Course: " + course.getName() +
                ", Days left: " + daysUntil +
                ", Completed: " + completed);
    }
}

// EXAM PREP
class ExamPreparation extends PlanItem {

    private Course course;

    public ExamPreparation(String title, Course course,
                           int estimatedHours, int daysUntil) {
        super(title, daysUntil, estimatedHours);
        this.course = course;
    }

    @Override
    public int calculateUrgency() {
        return daysUntil - 2; // exams most urgent
    }
    @Override
    public void printInfo() {
        System.out.println("Exam Preparation: " + title +
                ", Course: " + course.getName() +
                ", Days left: " + daysUntil +
                ", Completed: " + completed);
    }
}

//CLUB EVENT
class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }
    @Override
    public void printInfo() {
        System.out.println("Club Event: " + title +
                ", Happens in: " + daysUntil + " days");
    }
}

// COURSE
class Course {

    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        return "Course{name='" + name +
                "', instructor='" + instructor +
                "', credits=" + credits + "}";
    }
}