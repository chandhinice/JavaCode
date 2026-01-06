package twoDarray;

import java.util.Arrays;

public class TwoDArray {
	public static void main(String[] args) {
		//declare an  two dimensional array
		int arr[][] = {
				{ 1, 1, 1, 1 },
				{ 1, 1, 0, 1 },
				{ 1, 1, 1, 1 },
				{ 1, 1, 1, 0 }
		};
	
		int temp[][] = new int[arr.length][];
		for (int i = 0; i < arr.length; i++) {
			temp[i] = arr[i].clone();
		}

		

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr[i].length; j++) {
				if (arr[i][j] == 0) {
				

					for (int k = 0; k < temp.length; k++) {

						temp[k][j] = 0;
						temp[i][k] = 0;
					}

				}
			}

		}

		for (int i = 0; i < temp.length; i++) {
			System.out.println(Arrays.toString(temp[i]));
		}
	}
	   

}

