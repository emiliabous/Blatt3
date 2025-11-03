package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 1;
		int b = 2;
		int c = 3;
		int d = 4;

		d = d - d;
		if (a == b) {
			d = d + 1;
		}
		if (a == b || a == c) {
			d = d + 1;
		}
		if (a + b >= c) {
			d = d + 1;
		}
		if (a + b + c >= 100) {
			d = d + 1;
		}
		System.out.println("Die Anzahl der wahren Aussagen ist " + d);
	}

}
