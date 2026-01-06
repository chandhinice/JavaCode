package arrayPrograms;

public class ReversearrayElements {

	public static void main(String[] args) {
    int arr[]= {12,23,45,56,67,78};
    int b[]=arr;
    int j=arr.length-1;
    int temp;
    int c[]=new int[arr.length];
   // System.out.println(c.length);
	/*
	 * for(int i=0;i<c.length;i++) { c[i]=arr[j--]; System.out.print(c[i]+" "); }
	 */
    
    //reverse the array and store in the same array
    for(int i=0;i<arr.length;i++)
    {
    	if(j>i) 
    	{
    	  temp=arr[i];
    	  arr[i]=arr[j-i];
    	   arr[j-i]=temp;
    	}
    	System.out.print(arr[i]+" ");
    }

}
}
