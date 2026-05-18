package UI;
import Repository.Student_Repository;
import java.util.Scanner;

import Model.StudentBean;

import java.util.List;


public class Student_UI {
	
	    Scanner sc = new Scanner(System.in);
	    Student_Repository repo = new Student_Repository();

	    public void addStudentUI() {
	        try {
	            System.out.print("Enter name: "); String name = sc.nextLine();
	            System.out.print("Enter email: "); String email = sc.nextLine();
	            
	            StudentBean s = new StudentBean();
	            s.setName(name);
	            s.setEmail(email);
	            
	            int id = repo.saveStudent(s);
	            System.out.println("Success! Student ID: " + id);
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    public void displayAll() {
	        try {
	            List<StudentBean> students = repo.getAllStudents();
	            System.out.println("\nID | Name | Email");
	            for (StudentBean s : students) {
	                System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEmail());
	            }
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
      	    }
	}


