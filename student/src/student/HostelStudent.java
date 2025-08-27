package student;

public class HostelStudent extends RegularStudent{
	String hostel_name;
	public HostelStudent(int RollNo,String Name,String Department,char Section,String hostel_name) {
		super(RollNo,Name,Department,Section,attend_per,classRoom);
		this.hostel_name=hostel_name;
	}
	public void payFee(){
        super.payFee();
        System.out.println("The student in classroom "+classRoom+" has submitted the tution fee + lab fee + library fee");
    }
}
