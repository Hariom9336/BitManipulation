package BitManipulationPractice;

public class ClearLastIthBit {
	 public static int clearIBits(int n, int i) {
	        int bitMask = (~0) << i;
	        return n & bitMask;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println(clearIBits(15, 2));

	}

}
