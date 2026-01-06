package arrayPrograms;

public class SecondMaxElement {

	public static void main(String[] args) {
		int[] a= {12, 34, 21, 46, 64,200, 2, 43};
		int max=a[0];
		int secmax=a[0];
		int thirdmax=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		
		}
		System.out.println("max element is :"+max);
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>secmax && a[i]!=max)
			{
				secmax=a[i];
			}
			
		}
		System.out.println("secmax element is :"+secmax);
		//third max element
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>thirdmax && a[i]!=max && a[i]!=secmax)
			{
				thirdmax=a[i];
			}
			
		}
		System.out.println("secmax element is :"+thirdmax);
		}

	

}
