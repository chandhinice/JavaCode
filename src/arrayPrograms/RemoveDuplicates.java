package arrayPrograms;

import java.util.LinkedHashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		int a[]= {12, 34, 12, 45, 34, 56, 34, 67};
		LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
		for(int n:a)
		{

			set.add(n);
		}

		System.out.println(set);
	}

}
