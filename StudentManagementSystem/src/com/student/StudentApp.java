package com.student;

import java.util.Scanner;

public class StudentApp {

	public static void main(String[] args) {
		StudentActivity service=new StudentActivity();
		Scanner sc=new Scanner(System.in);
		int choice;
		do
		{
			System.out.println("---Student Management System----");
			System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            
            //using switch case selecting the required option
            switch(choice) {
            case 1:
            	service.getStudentDetails();
            	break;
            case 2:
            	service.readStudentDetails();
            	break;
            case 3:
            	service.updateStudentDetails();
            	break;
            case 4:
            	service.deleteStudentDetails();
            	break;
            default:
            	System.out.println("Invalid choice");
            	
            }
            
		}while(choice<5);
		
		
	}

}
