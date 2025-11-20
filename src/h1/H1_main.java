package h1;

import java.util.Arrays;

public class H1_main {

	public static void main(String[] args) {
		int [] myArray = {5,6,7,3,6,9,1,4,90,298};
		//int [] copyMyArray = myArray.clone();
		//int a = myArray.length-1;
		//int x = myArray[a];
		
		for (int i = 0; i<myArray.length/2;i++) {
			int tmp = myArray[i];
			myArray[i] = myArray[myArray.length-1-i];
			myArray[myArray.length-1-i] = tmp;
		}
			
	for (int j = 0; j<myArray.length;j++) {
		System.out.println(myArray[j]);
	} // oder
	System.out.println(Arrays.toString(myArray));
		
	}

}
