public class Student extends School{

    public Student(String name, int id, int age) {
        super(name, id, age);
    }

    @Override
    void learn() {
        super.learn();
    }

    @Override
    void study() {
        super.study();
    }
}
