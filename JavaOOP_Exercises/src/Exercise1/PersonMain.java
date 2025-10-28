package Exercise1;
public class PersonMain {

    String name;
    int age;

    PersonMain(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public static void main (String[] args) {

        PersonMain person1 = new PersonMain("Aries", 20);
        PersonMain person2 = new PersonMain("Mark", 16);
        
        System.out.println("I am " + person1.name + " and I am " + person1.age + " years old");
        System.out.println("I am " + person2.name + " and I am " + person2.age + " years old");
    }
}