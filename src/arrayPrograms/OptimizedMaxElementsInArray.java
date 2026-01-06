package arrayPrograms;

public class OptimizedMaxElementsInArray {

	public static void main(String[] args) {
		int[] a= {300, 34, 21, 46, 64,200, 2, 43};
		int max=Integer.MIN_VALUE;
		int secmax=Integer.MIN_VALUE;
		int thirdmax=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{  thirdmax=secmax;
			secmax=max;
					max=a[i];
			}
			else if(a[i]>secmax && a[i]!=max) 
			{
				thirdmax=secmax;
				secmax=a[i];
			}
			else if(a[i]>thirdmax && a[i]!=max && a[i]!=secmax)
			{
				thirdmax=a[i];
			}

		}
		System.out.println("max element is :"+max);
		System.out.println("secmax element is :"+secmax);
		System.out.println("secmax element is :"+thirdmax);
	}
}
