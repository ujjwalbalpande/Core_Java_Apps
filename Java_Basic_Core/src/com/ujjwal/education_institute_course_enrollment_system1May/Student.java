package com.ujjwal.education_institute_course_enrollment_system1May;

public class Student
{
	String  name;
	EducationInstitute institute;
	public Student(String name, EducationInstitute institute)
	{
		super();
		this.name = name;
		this.institute = institute;
	}
	public void viewCoursesAndFees()
	{
		synchronized (institute) {
		System.out.println("Available Courses:");
		int updater=1;
		for(Course cou:institute.getCourses())
		{
			System.out.println(updater+". "+cou.getCourseName()+" - Fee: Rs."+cou.getCourseFee());
			updater++;
		}
		}
	}
	public void viewOffers()
	{
		synchronized (institute) {
		System.out.println("Ongoing Offers: ");
		for(Offer off:institute.getOffers())
		{
			System.out.println(off.getOfferText());
		}
		}
	}
	public void enrollInCourse(int courseId)
	{
		synchronized (institute) {
			institute.enrollStudentInCourse(courseId, name);
			
		}
	}
}
