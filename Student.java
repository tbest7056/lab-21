public class Student {
    String name;
    int gradeLevel;
    double average;
    public void displayStudentInfo() {
        System.out.println("name: " + name);
        System.out.println("grade level: " + gradeLevel);
        System.out.println("average: " + average);
        System.out.println("----------------------");
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "alice";
        s1.gradeLevel = 10;
        s1.average = 85.2;

        Student s2 = new Student();
        s2.name = "bob";
        s2.gradeLevel = 11;
        s2.average = 78.9;
        s1.displayStudentInfo();
        s2.displayStudentInfo();
    }
}