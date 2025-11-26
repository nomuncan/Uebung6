package p2;

public class P2_main {

	public static boolean pairwiseDifferent(int[] someNumbers) {
	
		for(int i=0; i< someNumbers.length; i++) {
			for(int j=0; j< someNumbers.length;j++) {
				if(i != j && someNumbers[i]== someNumbers[j]){
					return false;
				}
			}
		}
		return true;
	}
	
	
	
	public static void main(String[] args) {
		
		
		

	}

}
