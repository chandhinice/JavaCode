package arrayPrograms;

public class RightRotationOfArrayElements {

	public static void main(String[] args) {
		int arr[]= {10, 20, 30, 40, 50};
		int temp;
		for(int j=1;j<=arr.length;j++)
		{
			 temp=arr[arr.length-1];
		for(int i=arr.length-1;i>=0;i--)
		{   if(i>0)
			 arr[i]=arr[i-1];
				
		}
		 arr[0]=temp;
		}
		  
		for(int b:arr)
		{
			System.out.print(b+" ");
		}
			
	}

}
