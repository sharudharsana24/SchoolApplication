public class CollegeStudent extends Student{
    private String collegeName;
    private String year;
    
    public CollegeStudent(String name,String dateOfBirth,int StudentId,String collegeName,String year){
        super(name,dateOfBirth,StudentId);
        this.collegeName=collegeName;
        this.year=year;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("collegeName:"+collegeName);
        System.out.println("year:"+year);
    }
}