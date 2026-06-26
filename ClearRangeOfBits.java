package BitManipulationPractice;

public class ClearRangeOfBits {
	public static int clearBitsinRange(int n, int i, int j) {
	    int a = ((~0) << (j + 1));
	    int b = (1 << i) - 1;
	    int bitMask = a | b;
	    return n & bitMask;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println(clearBitsinRange(10, 2, 4));

	}

}
