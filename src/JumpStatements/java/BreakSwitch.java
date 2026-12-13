package JumpStatements.java;

public class BreakSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int choice = 2;

        switch (choice) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        System.out.println("Switch statement completed.");


	}

}
