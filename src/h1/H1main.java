package h1;

public class H1main {

	public static void main(String[] args) {
		int [] myArray = {0, 1, 2, 3, 4,  5, 6, 7, 8, 9};
		
		for (int i = 0; i < myArray.length / 2; i++) {
			int temp = myArray[i];
			myArray[i] = myArray[myArray.length - 1 - i];
			myArray[myArray.length - 1 - i] = temp;
		}
		
		for (int value : myArray) {
			System.out.print(value + " ");
		}

	}

}
