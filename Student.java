public class Student implements Comparable<Student> {
    private final String name;
    private final int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(grade, other.grade);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return grade == s.grade && name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + grade;
    }

    @Override
    public String toString() {
        return name + "(" + grade + ")";
    }
}