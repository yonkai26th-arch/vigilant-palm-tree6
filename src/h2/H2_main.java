package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int n = 12345, digits = 0;
		int [] a = new int [9];
			
		int copy = n;
		digits = 1;
		
		while(!(copy/10 == 0)) {
			digits++;
			copy = copy/10;
		}
		for(int i = 0; i<9;i++) {
			a[8-i] = n % 10;
			//System.out.println(i+1+"-ter Durchlauf!");
			//System.out.println("n ist: "+n);
			//System.out.println("n mod 10 ist: "+n % 10);
			n = n/10;
			
			if(n == 0) break;
		}
		
		
		System.out.println("digits: "+digits);

		System.out.println("a: "+Arrays.toString(a));


	}

}
