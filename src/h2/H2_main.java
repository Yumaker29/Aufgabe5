package h2;

public class H2_main {

	public static void main(String[] args) {
		  int n = 299;
	        int digits = 0;
	        int[] a = new int[9];

	        int temp = n;
	        while (temp > 0) {
	            digits++;
	            temp /= 10;
	        }

	       temp = n;
	        for (int i = 8; i >= 9 - digits; i--) {
	            a[i] = temp % 10;
	            temp /= 10;
	        }
	        
	        System.out.println("Anzahl der Ziffern: " + digits);
	        System.out.print("Array-Inhalt: ");
	        for (int i = 0; i < a.length; i++) {
	            System.out.print(a[i] + " ");
	        }
	}

}
