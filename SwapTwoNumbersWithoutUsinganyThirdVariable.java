package BitManipulationPractice;

public class SwapTwoNumbersWithoutUsinganyThirdVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int x = 3, y = 4;

	        System.out.println("Before swap: x = " + x + " and y = " + y);

	        // swap using XOR
	        x = x ^ y;
	        y = x ^ y;
	        x = x ^ y;

	        System.out.println("After swap: x = " + x + " and y = " + y);

	}

}
