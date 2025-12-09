public class Teacher extends Person{
    private double salary;
    private String subject;
    public Teacher(String name,int age,double salary,String subject){
        super(name, age);
        setSalary(salary);
        setSubject(subject);
    }
    public void setSalary(double salary){
        if(salary<0){
            System.out.println("Salary must greatest than 0!");
        }else{
            this.salary=salary;
        }
    }
    public double getSalary(){
        return salary;
    }
    public void setSubject(String subject){
        if(subject == null || subject.trim().isEmpty()){
            System.out.println("Enter your subject!");
        } else {
            this.subject = subject;
        }

    }
    public String getSubject(){
        return subject;
    }
    public void raiseSalary(double amount){
        salary+=amount;
    }

    @Override
    public void printInfo(){
        System.out.println(
                "Teacher:\n" +
                        "  Name: " + getName() + "\n" +
                        "  Age: " + getAge() + "\n" +
                        "  Salary: " + getSalary() + "\n" +
                        "  Subject: " + getSubject()
        );

    }
}
