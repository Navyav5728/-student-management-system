package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	private static List<Student> studentList;//why static ; static variables can be accessed in static methods
	private static Scanner scanner;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********** Student Management System ************");
		 studentList=new ArrayList<>();
		Student s1 = new Student("Navya tt", 32, "S-1");
	scanner=new Scanner(System.in);
	while(true) {
		System.out.println("***************Welcome*********************");
	System.out.println("Select an Option");
	System.out.println("1.Register a Student");
	System.out.println("2.Find a student with studentId");
	System.out.println("3.List all Student Information");
	System.out.println("4.List Student Information is sort order");
	System.out.println("5.Exit");
	int option=scanner.nextInt();
	
	switch (option){
		case 1:
			enrollStudent(scanner);
				break;
		case 2:
			findStudentById(scanner);
				break;
		case 3:
			printAllStudentData();
				break;
		case 4:
			sortByName();
				break;
		case 5:
			Exit();
				break;
			default: System.out.println("Invalid option selected .... Enter between 1 to 5");
	}
	
	}	
	}
	
	private static void Exit() {
		// TODO Auto-generated method stub
		System.out.println("Good Bye");
		System.exit(0);
	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
		System.out.println("Print All Student Data");
		for(Student student:studentList) {
		student.printStudentInfo();
		}
		System.out.println("*******************");
		}
		else {
			System.err.println("Student List is Empty!!!");
		}
	}
	private static void enrollStudent(Scanner scanner2) {
		
		System.out.println("Enter Student Name");
		String studentName=scanner2.next();
		System.out.println("Enter Student Age");
		int studentAge=scanner2.nextInt();
		System.out.println("Enter StudentId");
		String studentId=scanner2.next();
		Student newStudent=new Student(studentName,studentAge,studentId);
		studentList.add(newStudent);
		//System.out.println("Student Added Succefully");
		while(true) {
		System.out.println("Enter the course to be enrolled...Type done to exit");
		
		String courseName=scanner2.next();
		if(courseName.equalsIgnoreCase("done")) {
			break;// to exit the loop
		}
		newStudent.enrollCourse(courseName);
		//System.out.println("Course enrolled successfully");
	}
		newStudent.printStudentInfo();
	}
	private static void sortByName() {
		Comparator<Student> studentNameComparator=(o1,o2)->o1.getName().compareTo(o2.getName());
				/*new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				
				return o1.getName().compareTo(o2.getName());
			}
			
		};*/
		Collections.sort(studentList,studentNameComparator);
		printAllStudentData();
		//System.out.println(studentList);
		
	}
	public static void findStudentById(Scanner scanner2) {
		Student studentFound=null;//as it is local varaible initializing explicitly
		System.out.println("Enter the student Id");
			String studentId=scanner2.next();	
					
				
		try {
		studentFound=studentList.stream().filter(student->student.getStudentID().equalsIgnoreCase(studentId)).findFirst().orElseThrow(()-> new RuntimeException("No data found") );
		//getStudentID is string data so use string method
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID" + scanner2 + " not found");
		}
		studentFound.printStudentInfo();
	}

}
