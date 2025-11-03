package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = -100;
		double monEingang = 50;
		int rating = -2;
		boolean warnhinweis = true;
		boolean negativ = false;

		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}
		if (guthaben > 0) {
			rating = rating + 3;
		}
		if (guthaben == 0) {
			rating = rating + 2;
		}
		if (guthaben < 0) {
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating = rating + 1;
			}
		}
		if (guthaben < 0) {
			if (Math.abs(monEingang) < Math.abs(guthaben)) {
				rating = rating - 1;
			}
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		} else {
			warnhinweis = false;
		}

		System.out.println("Guthaben hat den Wert " + guthaben);
		System.out.println("Der Monatliche Eingang beträgt " + monEingang);
		System.out.println("Das Rating ist " + rating);
		System.out.println("Warnhinweis:" + warnhinweis);
		System.out.println("negativ:" + negativ);
	}
}
