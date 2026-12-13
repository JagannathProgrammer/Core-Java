package JumpStatements.java;

public class LargestNumber {
	
	static int findLargest(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int result = findLargest(50, 30);

        System.out.println("Largest number = " + result);

	}

}
