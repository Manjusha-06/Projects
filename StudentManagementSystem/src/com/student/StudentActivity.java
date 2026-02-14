package com.student;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import com.student.Student;

public class StudentActivity {
	
	ArrayList<Student> list=new ArrayList<>();
	Scanner sc=new Scanner(System.in);
//CRUD OPERATIONS
	/* <!--- Create or adding the data--> */
  public void getStudentDetails()
  {
	  Student stu=new Student();
	  System.out.println("Enter student Details: ");
	  System.out.println("Student Name: ");
	  stu.setSname(sc.next());
	  sc.nextLine();
	  System.out.println("Student Id: ");
	  stu.setIdno(sc.nextInt());
	  sc.nextLine();
	  System.out.println("Studnet Department: ");
	  stu.setDname(sc.next());
	  sc.nextLine();
	  System.out.println("Studnet Marks:");
	  stu.setMarks(sc.nextInt());
	  sc.nextLine();
	  //Here we are adding all the details into the list
	  list.add(stu);
  }
  
	/* <!--- Reading the data --> */
  public void readStudentDetails()
  {
	  if(list.isEmpty())
	  {
		  System.out.println("No students record is found");
	  }
	  for(Student stu1:list)
	  {
		  System.out.println(stu1);
	  }
  }
  
	/* <!--- Update the data --> */
  public void updateStudentDetails()
  {
	  System.out.println("Enter the  student Id to update ");
	  int id=sc.nextInt();
	  for(Student stu:list)
	  {
		  if(stu.getIdno()==id)
		  {
			  sc.nextLine();
			  System.out.println("Enter new name: ");
			  stu.setSname(sc.next());
			  sc.nextLine();
			  System.out.println("Enter new Marks:");
			  stu.setMarks(sc.nextInt());
			  sc.nextLine();
		  }
		  else
		  {
			  System.out.println("Id not matched");
		  }
	  }
	  
  }
  
	/* <!--Deleting the student record--> */
  public void deleteStudentDetails() {
	    System.out.print("Enter student ID to delete: ");
	    int id = sc.nextInt();

	    Iterator<Student> itr = list.iterator();
	    while (itr.hasNext()) {
	        Student s = itr.next();
	        if (s.getIdno() == id) {
	            itr.remove();   
	            System.out.println("Student deleted successfully");
	            return;
	        }
	    } 
	    System.out.println("Student not found");
	}
  
}
