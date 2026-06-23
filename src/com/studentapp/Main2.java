package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main2 {
	private static List<Student> studentList;//why static ; static variables can be accessed in static methods
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********** Student Management System ************");
		 studentList=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Info");
	String name=	sc.next();// if you want to read input in string format
	System.out.println("You have the entered name " + name);
	System.out.println("Enter Student Age");
	int age= sc.nextInt();//if you want to read input in int format
	System.out.println("Student Age is: "+ age);
		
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
		System.out.println(studentList);
		
	}
	public static Student findStudentById(String studentID) {
		Student result=null;//as it is local varaible initializing explicitly
		try {
		result=studentList.stream().filter(s->s.getStudentID().equalsIgnoreCase(studentID)).findFirst().orElseThrow(()-> new RuntimeException("No data found") );
		//getStudentID is string data so use string method
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID" + studentID + " not found");
		}
		return result;
	}

}
