package h3;

public class H3_main {

	public static boolean compareArraysVal(int[] a, int[] b) {
		if (a.length == b.length) {
			for (int i = 0; i < a.length; i++) {

				int counter_a = 0;
				for (int j = 0; j < a.length; j++) {
					if (a[j] == a[i]) {
						counter_a = counter_a + 1;
					}
				}

				int counter_b = 0;
				for (int j = 0; j < a.length; j++) {
					if (b[j] == a[i]) {
						counter_b = counter_b + 1;
					}
				}

				if (counter_a != counter_b) {
					return false;
				}
			}
			return true;
		}
		return false;
	}

	public static void main(String[] args) {


	}

}
