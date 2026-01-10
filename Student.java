public class Student extends Person{
    private int StudentId;
    
    public Student(String name,String dateOfBirth,int StudentId){
        super(name,dateOfBirth);
        this.StudentId=StudentId;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("StudentId:"+StudentId);
    }
}