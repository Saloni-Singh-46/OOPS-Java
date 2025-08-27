package student;

public class RegularStudent extends Student{
    int attend_per;
    String classRoom;

    public RegularStudent(int RollNo,String Name,String Department,char Section,int attend_per,String classRoom){
        super(RollNo,Name,Department,Section);
        this.attend_per=attend_per;
        this.classRoom=classRoom;
    }
    public void submitAssignment(){
        System.out.println("The student has submitted the assignment in hard copy");
    }
    public void payFee(){
        super.payFee();
        System.out.println("The student in classroom "+classRoom+" has submitted the tution fee + lab fee + library fee");
    }
    public void displayInfo(){
        System.out.println("The name of the student is "+Name+" and the Department is "+Department+". The section is "+Section+" and his attendace is "+attend_per+". The classroom he studies in is "+classRoom);
    }

}
