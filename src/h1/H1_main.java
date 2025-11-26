package h1;

public class H1_main {
	public static boolean isMirrorArray(int[] a, int[] b) {
		if (a.length == b.length) {
			for (int i = 0; i < a.length; i++) {
				if (a[i] != b[a.length - i - 1]) {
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
