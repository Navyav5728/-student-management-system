package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {
	private static List<Student> studentList;//why static ; static variables can be accessed in static methods
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********** Student Management System ************");
		 studentList=new ArrayList<>();
		Student s1 = new Student("Navya tt", 32, "S-1");
	
		s1.enrollCourse("java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("DSA");
		s1.enrollCourse("c#");
		
		Student s2 = new Student("Jaggu", 32, "S-11");
		s2.enrollCourse("java");
		
		Student s3 = new Student("Bhargu", 19, "S-3");
		s3.enrollCourse("Devops");
		Student s4 = new Student("Aarya", 29, "S-4");
		s4.enrollCourse("Devops");
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		Student result=findStudentById("S-1");
System.out.println("Result:" + result);
sortByName();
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
