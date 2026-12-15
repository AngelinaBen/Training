package day5;

public class Student {
	
	String name;
	int age;
	String branch;
	Student(String Name, int Age, String Branch){
		name=Name;
		age=Age;
		branch=Branch;
		System.out.println("Student Object is created..");
	}
public static void main(String[] args) {
	/*
	Student s1=new Student();
	s1.name="Akshay";
	s1.age=21;
	s1.branch="CSE";*/
	
System.out.println("------------------------------------------------------------");


Student s1=new Student("Angelina",21,"CSE");

System.out.println("Name: "+s1.name);
System.out.println("Age: "+s1.age);
System.out.println("Branch: "+s1.branch);


}
}
