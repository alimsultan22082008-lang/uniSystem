import java.util.ArrayList;
import java.util.List;

public class  Main{
    public static void main(String[] args){
        List<Person> people=new ArrayList<>();
        people.add(new Person("Sultan",17));
        people.add(new Student("Sultan",17,"250103075",4.0));
        people.add(new Teacher("Sultan",17,1000000.0,"Info-Math"));
        people.add(new Student("Amire",99,"250104569",4.0));
        for(Person p:people){
            p.printInfo();
            System.out.println("----------------------------------------------");
        }
    }
}