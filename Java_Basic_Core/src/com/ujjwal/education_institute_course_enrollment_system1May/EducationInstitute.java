package com.ujjwal.education_institute_course_enrollment_system1May;

public class EducationInstitute 
{
	  private Course courses[];
	  private Offer offers[];
	public EducationInstitute(Course[] courses, Offer[] offers)
	{
		super();
		this.courses = courses;
		this.offers = offers;
	}
	public Course[] getCourses()
	{
		return courses;
	}
	
	public Offer[] getOffers() 
	{
		return offers;
	}

	public void enrollStudentInCourse(int courseId, String studentName)
	{
//		Dhoni has enrolled in the course: Science
		boolean flag=false;
		for(Course match:this.getCourses()) {
			if(match.getCourseId()==courseId)
			{
				flag=true;
				System.out.println(studentName+" has enrolled in the course: "+match.getCourseName());
			}
		}
		if(!flag)System.err.println("not matched id with course");
	}
	  
	  
}
