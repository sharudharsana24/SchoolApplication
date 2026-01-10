public class Person{
    protected String name;
    protected String dateOfBirth;
    
    public Person(String name,String dateOfBirth){
        this.name=name;
        this.dateOfBirth=dateOfBirth;
    }
    
    public void displayInfo(){
        System.out.println("Name:"+name);
        System.out.println("dateOfBirth:"+dateOfBirth);
    }
}