public abstract class School {
    private String name;
    private int id;
    private int age;

    public School(String name, int id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    void teach(){
        System.out.println("Teacher teaches!");
    }

    void learn(){
        System.out.println("Teacher teaches!");
    }

    void study(){
        System.out.println("I study");
    }

    public String getName() {
        return name;
    }
}
