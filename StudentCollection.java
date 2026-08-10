public class StudentCollection {
    private Student[] students;
    private int count = 0;

    public StudentCollection(int capacity) {
        this.students = new Student[capacity];
    }

    public void addStudent(Student student) {
        if (count < students.length) {
            students[count++] = student;
        }
    }

    public Iterator<Student> createIterator() {
        return new StudentIterator(this.students, count);
    }
}