//Student Data
import java.util.*;
class Student{
	String name;
	int rollNo;
	Student(String name,int rollNo){
		this.name=name;
		this.rollNo=rollNo;
	}}
class Course{
	String course;
	Course(String course){
		this.course=course;
	}}
class Assesment{
	private int assesmentID;
	private int mark;
	void setID(int id){
		this.assesmentID=id;
	}
	void setMark(int m){
		this.mark=m;
	}
	int getID(){
		return this.assesmentID;
	}
	int getMark(){
		return this.mark;
	}
}
class StudentData{
	void display(Student []students,Course []courses){
	for(int i=0;i<2;i++){
		System.out.println("Student "+(i+1)+" Name: "+students[i].name);
		System.out.println("Student "+(i+1)+" RollNo: "+students[i].rollNo);
		System.out.println("Student "+(i+1)+" Course Enrolled: "+courses[i].course);
	}
	}
	void passed(Student []students,Assesment []assesment){
		for(int i=0;i<2;i++){
			if(assesment[i].getMark()>=40){
				System.out.println(students[i].name+" Passed");
			}
		}
	}
	void totalAndAverage(Assesment []assesment){
		int total=0;
		for(int i=0;i<2;i++){
			total+=assesment[i].getMark();
		}
		System.out.println("Overall Total:"+total);
		System.out.println("Overall Average:"+total/2);
	}
}
public class Main{
	public static void main(String arg[]){
	Scanner sc=new Scanner(System.in);
	Student students[]=new Student[2];
	Course courses[]=new Course[2];
	Assesment assesment[]=new Assesment[2];
	for(int i=0;i<2;i++){
		System.out.println("Enter student "+(i+1)+" Name/rollNo/course/id/mark");
		String name=sc.next();
		int rollNo=sc.nextInt();
		students[i]=new Student(name,rollNo);
		String course=sc.next();
		courses[i]=new Course(course);
		assesment[i]=new Assesment();
		int id=sc.nextInt();
		assesment[i].setID(id);
		int mark=sc.nextInt();
		assesment[i].setMark(mark);
	}
	StudentData data=new StudentData();
	data.display(students,courses);
	data.passed(students,assesment);
	data.totalAndAverage(assesment);
}}
