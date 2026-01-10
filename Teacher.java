public class Teacher extends Person{
    private double salary;
    private String subject;
    
    public Teacher(String name,String dateOfBirth,double salary,String subject){
        super(name,dateOfBirth);
        this.salary=salary;
        this.subject=subject;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("salary:"+salary);
        System.out.println("subject:"+subject);
    }
}