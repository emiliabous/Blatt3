package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = true;

		int rest = max - fix;
		if (rest == 0) {
			istVoll = true;
		}
		if (rest > 0 && wartend > 0 && wartend >= rest) {
			fix = max;
			wartend = wartend - rest;
			istVoll = true;
		}
		if (rest > 0 && wartend > 0 && wartend < rest) {
			fix = fix + wartend;
			wartend = 0;
			istVoll = false;
		}
		System.out.println("Maximale Plätze:" + max);
		System.out.println("Vergebene Fixplätze: " + fix);
		System.out.println("Warteliste: " + wartend);
		System.out.println("Ist voll: " + istVoll);
	}
}
