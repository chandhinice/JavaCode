package arrayPrograms;

public class MaxAndMinElementInArray {

	public static void main(String[] args) {
      int[]a= {12, 34, 2, 56, 122, 1, 23};
      int max=a[0];
      int min=a[0];
      for(int i=1;i<a.length;i++)
      {
    	  if(a[i]>max) {
    		  max=a[i];
    	  }
    	  if(a[i]<min)
    	  {
    		  min=a[i];
    	  }
      }
      System.out.println("max element is :"+max);
      System.out.println("Min elemet is :"+min);

	}

}
