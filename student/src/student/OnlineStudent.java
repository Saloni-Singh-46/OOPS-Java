package student;

public class OnlineStudent extends Student{
    int attend_per;
    int internetSpeed;
    public OnlineStudent(int RollNo,String Name,String Department,char Section,int attend_per,int internetSpeed) {
    	super(RollNo,Name,Department,Section);
    	this.attend_per=attend_per;
    	this.internetSpeed=internetSpeed;
    	
    }
}