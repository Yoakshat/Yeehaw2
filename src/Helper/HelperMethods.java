package Helper;

public final class HelperMethods {
	
	// random number from minimum and maximum
	public static int minMax(int min, int max) {
		return min + (int)(Math.random() * (max - min));
	}
	
	public static int numberOdds(double[] odds) {
		// example: [0.2, 0.3, 0.2, 0.2, 0.1] 
		double num = Math.random();
		
		int pick = 0;  
		while(true) {
			double total = 0;
			for(int i = 0; i <= pick; i++) {
				total += odds[i];
			}
			
			if(num <= total) {
				return pick; 
			}
			pick++; 
		}
	}
}
