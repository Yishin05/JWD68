package Main;
import UI.Student_UI;
import java.util.Scanner;

public class Main_App {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Student_UI studentUI = new Student_UI();

	        while (true) {
	            System.out.println("\n===== STUDENT SYSTEM =====");
	            System.out.println("1. Add Student\n2. View All\n0. Exit");
	            System.out.print("Choose: ");
	            int ch = sc.nextInt();
	            
	            if (ch == 1) studentUI.addStudentUI();
	            else if (ch == 2) studentUI.displayAll();
	            else if (ch == 0) break;
	        }
	        sc.close();
	    }
	}
	

	

