package arrayPrograms;

public class EvenNumbersInArray {

	public static void main(String[] args) {
		int[] arr= {12,23,45,46,32,56,101};
		System.out.println(arr.length);
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0)
				System.out.print(arr[i]+" ");
		}
	}

}
