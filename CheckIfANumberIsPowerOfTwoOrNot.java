package BitManipulationPractice;

public class CheckIfANumberIsPowerOfTwoOrNot {
	public static boolean isPowerOfTwo(int n) {
	    return (n & (n - 1)) == 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println(isPowerOfTwo(8));

	}

}
