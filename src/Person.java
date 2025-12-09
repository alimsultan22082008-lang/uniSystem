public class Person {
    private String name;
    private int age;

    public Person(String name,int age){
        setName(name);
        setAge(age);
    }

    public void printInfo(){
        System.out.println(
                "Person:\n" +
                        "  Name: " + getName() + "\n" +
                        "  Age: " + getAge()
        );

    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if(age<0){
            System.out.println("Age must be greatest than 0!");
        }else {
            this.age = age;
        }
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if(name == null || name.trim().isEmpty()){
            System.out.println("You must enter your name!");
        } else {
            this.name = name;
        }

    }
}
