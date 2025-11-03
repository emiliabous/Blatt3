package p3;

public class P3_main {
	public static void main(String[] args) {
		int a = 5;
		a = Math.abs(a);
		System.out.println("Der Betrag ist " + a);

		a = a * a;
		System.out.println("Das Quadrat ist " + a);

		if (a % 2 == 0) {
			System.out.println("Die Zahl ist gerade.");
		} else {
			System.out.println("Die Zahl ist ungerade.");
		}
	}

}
