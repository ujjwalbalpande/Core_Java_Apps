package com.ujjwal.education_institute_course_enrollment_system1May;

public class EducationInstituteApp {

	public static void main(String[] args) throws InterruptedException 
	{
		Course []course = {new Course(101,"Mathematics",3000),new Course(102,"Science",2500),new Course(103,"English",1000)};
		
		Offer []offer = {new Offer("Special discount: Get 20% off on all courses!"),new Offer("Limited time offer: Enroll in any two courses and get one course free!")};
		
		EducationInstitute education = new EducationInstitute(course, offer);
	
		Student stu = new Student("Virat", education);
		Student stu1 = new Student("Dhoni", education);
		
		Thread t=new Thread()
				{
					@Override 
					public void run()
					{
						stu.enrollInCourse(101);
						stu.viewCoursesAndFees();
						stu.viewOffers();
					}
				};
				
				t.start();
				
				
				t.join();
				System.out.println("================================================================");
				Thread t1=new Thread()
				{

			@Override
			public void run() {
				stu1.enrollInCourse(102);
				stu1.viewCoursesAndFees();
				stu1.viewOffers();
			}
		};
		
		
		t1.start();
		
		

	}

}
