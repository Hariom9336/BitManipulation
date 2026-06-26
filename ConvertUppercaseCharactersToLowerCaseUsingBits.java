package BitManipulationPractice;

public class ConvertUppercaseCharactersToLowerCaseUsingBits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Convert uppercase characters to lowercase
		for (char ch = 'A'; ch <= 'Z'; ch++) {
		    System.out.println((char)(ch | ' '));
		}

	}

}
