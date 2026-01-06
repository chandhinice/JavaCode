package arrayPrograms;

public class PrintDuplicateelements {
	
	public static void main(String[] args) {
		
		int[]a= {2,5,2,6,4,5,7,4};
		
		for(int i=0;i<a.length;i++)
		{
			int count=1;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
					count++;
			}
			if(count>1)
				System.out.println(a[i]);
		}
	}

}
