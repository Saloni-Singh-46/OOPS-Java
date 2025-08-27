package student;

public class Teststudent {
	public static void main(String[] args){
        Student student1=new Student(1,"Addy","CSEAI",'C');//parameterized constructor
        Student student2=new Student();//default constructor
        Student student3=new Student(student1);
        RegularStudent rs=new RegularStudent(1,"Saloni","AI",'C',94,   "H506");
        HostelStudent hs=new HostelStudent(1,"Meera","AIML",'D',76,"H809","Sarojini");
        hs.payFee();
        // rs.displayInfo();
        // rs.payFee();
        // student1.payFee();
        // student1.Department="AI";
        //student1.Name="Rohan";
        // student1.RollNo=1;
        // student1.Section='E';
        // student1.Department="AIML";
        // student1.displayInfo();
        // student1.playing();
        // student1.studying(6);
        // student2.displayInfo();
        // student2.studying(9);
        // student3.displayInfo();
//        rs.displayInfo();
    }
}
