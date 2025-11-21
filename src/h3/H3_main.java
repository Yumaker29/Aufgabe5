package h3;

public class H3_main {

	public static void main(String[] args) {
		int[][] einheiten = {
                {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
                new int[15]   
        };
		
        int input = 6279;   
        int rest = input;

        for (int i = 0; i < einheiten[0].length; i++) {

            int wert = einheiten[0][i];

            if (wert <= rest) {
                einheiten[1][i] = rest / wert; 
                rest = rest % wert;
            }
        }

        System.out.println("Input: " + input + " Cent");
        System.out.println("Werte:");
        for (int w : einheiten[0]) System.out.print(w + " ");
        System.out.println("\nAnzahl:");
        for (int an : einheiten[1]) System.out.print(an + " ");

	}

}
