package day2;

import java.util.Arrays;

public class SingleDarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declare array
		/*Approach1
		int a[]=new int[5];//declaration 
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;*/
		
		//approach2: declaration and assigning
		int a[]= {1,2,3,4,5}; //the size of the array will be 5
		
		//size of an array
		//System.out.println(a.length);
		//System.out.println(a[2]);
		//multiple data
		//System.out.println(Arrays.toString(a));
		//noraml formloop
		/*for (int i=0;i<=a.length-1;i++) {
			System.out.println(a[i]);
		}*/
		
		//enhanced forloop
		 for(int x:a) {
			 System.out.println(x);
			 
		 }
	
		
		


	}

}
