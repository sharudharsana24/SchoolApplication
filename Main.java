class Main{
    public static void main(String args[]){
        Person person=new Person("john","23-07-2003");
        Teacher teacher=new Teacher("priya","24-09-2005",50000.0,"science");
        Student student=new Student("dhoni","24-07-2005",75);
        CollegeStudent college=new CollegeStudent("virat","07-07-2018",18,"srm college","fourth year");
        System.out.println("person details:");
        person.displayInfo();
        System.out.println();
        System.out.println("Teacher details:");
        teacher.displayInfo();
        System.out.println();
        System.out.println("Student details:");
        student.displayInfo();
        System.out.println();
        System.out.println("CollegeStudent details:");
        college.displayInfo();
    }
}