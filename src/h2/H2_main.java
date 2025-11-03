package h2;

public class H2_main {
	public static void main(String[] args) {
		int jahr = 2100;
		boolean schalt = false;
		int a = 4;
		int rest = jahr % a;
		if (rest == 0 && jahr % 100 != 0) {
			schalt = true;
		} else if (rest == 0 && jahr % 400 == 0) {
			schalt = true;
		} else {
			schalt = false;
		}
		System.out.println("Das Jahr " + jahr);
		System.out.println("ist ein Schaltjahr: " + schalt);

	}

}
