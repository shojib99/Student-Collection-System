public class Main {
    public static void main(String[] args) {
        System.out.println("====== LAB 07: STUDENT COLLECTION (ITERATOR PATTERN) ======\n");

        StudentCollection collection = new StudentCollection(10);

    
        collection.addStudent(new Student("22234103001", "Shojib"));
        collection.addStudent(new Student("22234103002", "Sumaiya"));
        collection.addStudent(new Student("22234103003", "Sudipto"));
        collection.addStudent(new Student("22234103004", "Shahid"));
        collection.addStudent(new Student("22234103005", "Tanvir"));

    
        Iterator<Student> iterator = collection.createIterator();

        System.out.println("[+] Traversing Students via Custom Iterator:\n");
        while (iterator.hasNext()) {
            Student student = iterator.next();
            System.out.println(" -> " + student);
        }
    }
}