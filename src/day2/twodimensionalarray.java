package day2;

public class twodimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][]=new int[3][2];
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		
		/*
		 * int a[][]= {{100,200},
		 *  {300,400}, 
		 *  {500,600}};
		 */
		
		/*
		 * System.out.println(a.length);///give no of rows
		 * System.out.println(a[0].length);// give no of column in specif row
		 */
		
		//reading data from 2s array
		/*
		 * for(int i=0;i<=2;i++) {
		 * 
		 * for(int j=0;j<=1;j++) {
		 * 
		 * System.out.println(a[i][j]);
		 * 
		 * }
		 * 
		 * }
		 */
		/*
		 * for(int i=0;i<=2;i++) {
		 * 
		 * for(int j=0;j<=1;j++) {
		 * 
		 * System.out.print(a[i][j]+ " ");
		 * 
		 * } System.out.println();
		 * 
		 * }
		 */
		//enhanced forloop
		for(int arr[]:a) {
			for(int x:arr) {
				System.out.println(x);
			}
		}
	}

}
