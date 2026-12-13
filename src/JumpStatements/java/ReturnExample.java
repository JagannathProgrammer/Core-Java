package JumpStatements.java;

public class ReturnExample {
	static void checkNumber(int num) {

        if (num < 0) {
            System.out.println("Negative number detected!");
            return;
        }

        System.out.println("Number is: " + num);
        System.out.println("Method completed successfully.");
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	        checkNumber(-5);

	        System.out.println("Main method continues.");

	}

}
