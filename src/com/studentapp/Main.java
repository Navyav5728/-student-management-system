package com.studentapp;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********** Student Management System ************");
		Student s1 = new Student("Navya tt", 32, "S-1");
		System.out.println(s1);
		s1.enrollCourse("java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("DSA");
		s1.enrollCourse("c#");
		//System.out.println(s1);
		s1.printStudentInfo();
		Student s2 = new Student("Jaggu", 32, "S-11");
		s2.enrollCourse("java");
		//System.out.println(s2);
		s2.printStudentInfo();
		Student s3 = new Student("Bhargu", 19, "S-3");
		s3.enrollCourse("Devops");
		//System.out.println(s3);
		s3.printStudentInfo();
	}

}
