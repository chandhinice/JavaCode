package arrayPrograms;

public class UniqueElements {

	public static void main(String[] args) {
		int[] a= {2, 3, 4, 2, 5, 3, 6};
		 for(int i=0;i<a.length;i++)
		 {  int count=1;
			 for(int j=0;j<a.length;j++)
			 {
				 if(a[i]==a[j] && i!=j)
					 count++;
			 }
			 if(count==1)
				 System.out.println(a[i]);

		 
		 }
	}

}
