package arrayPrograms;

public class FstScndThrdMinElement {

	public static void main(String[] args) {
		
			int[] a= {12, 34, 21, 46, 64,200, 2, 43};
			int min=Integer.MAX_VALUE;
			int secmin=Integer.MAX_VALUE;
			int thirdmin=Integer.MAX_VALUE;
			for(int i=0;i<a.length;i++)
			{
				if(a[i]<min)
				{  thirdmin=secmin;
				secmin=min;
				min=a[i];
				}
				else if(a[i]<secmin&& a[i]!=min) 
				{
					thirdmin=secmin;
					secmin=a[i];
				}
				else if(a[i]<thirdmin && a[i]!=min && a[i]!=secmin)
				{
					thirdmin=a[i];
				}

			}
			System.out.println("min element is :"+min);
			System.out.println("secmin element is :"+secmin);
			System.out.println("thirdmin element is :"+thirdmin);
		
	}

}
