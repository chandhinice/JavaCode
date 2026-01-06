package arrayPrograms;

public class DescendingOrder {

	public static void main(String[] args) {
		int[] a= {12, 21, 10, 2, 43, 25,4};
		for(int j=1;j<=a.length;j++)
		{	
		for(int i=0;i<a.length-1;i++)
		{
			if(a[i]<a[i+1])
			{
				int temp=a[i];
				a[i]=a[i+1];
				a[i+1]=temp;
			}
		}
		
		}
		for(int num:a)
			System.out.print(num+" ");
		}
	}


