package arrayPrograms;

public class FindTargetElement {

	public static void main(String[] args) {
		int arr[]= {23,112,67,56,78,99};
		int targetElement=99;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==targetElement)
				System.out.println(targetElement+" found at index "+i);
			  
		}
	}

}
