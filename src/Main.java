//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // project logic

        // in this school i have several objects
        // 1. School 2. Student 3. Teacher
        /*
        * 1. School -> abstract class where stduent adn teacher inherit some behaviours
        * 1.1. School states, 1. name 2. id 3. age
        * 1.2. School behavours 1. study() 2. learn() 3. teach()
        *
        * 2. Student -> inherit school have unique states and behaviurs too
        *
        * 3. Teacher - > inherits school "       "        "          "
        *
        * */

        School john = new Teacher("John", 1234, 30);
        john.teach();

     }
}