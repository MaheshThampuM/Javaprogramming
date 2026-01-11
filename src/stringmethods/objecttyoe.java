package stringmethods;

import java.util.Arrays;

public class objecttyoe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object a[]=new Object[3];
		a[0]=5;
		a[1]="Mahesh";
		a[2]="#";
		
		System.out.println(Arrays.toString(a));
		
		for(Object x:a) {
			System.out.println(x);
		}



	}

}
