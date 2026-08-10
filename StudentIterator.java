public class StudentIterator implements Iterator<Student> {
    private Student[] students;
    private int position = 0;
    private int totalCount;

    public StudentIterator(Student[] students, int totalCount) {
        this.students = students;
        this.totalCount = totalCount;
    }

    @Override
    public boolean hasNext() {
        return position < totalCount;
    }

    @Override
    public Student next() {
        if (this.hasNext()) {
            return students[position++];
        }
        return null;
    }
}