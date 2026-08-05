public class Teacher extends School{
    public Teacher(String name, int id, int age) {
        super(name, id, age);
    }



    @Override
    void teach() {
        System.out.println(getName()+" is a teaching!");
    }


}
