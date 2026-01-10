package day2;

public class assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		2) Print Even and Odd numbers  from array.
//	a={1,2,3,4,5,6}
//	Even= 3
//	Odd=3
		
		int a[]={1,2,3,4,5,7};
		int j=0;
		int k=0;
		
		for(int i=0;i<=a.length-1;i++) {
			if(a[i]%2==0) {
				//System.out.println("even="+a[i]);
				j++;
			}
			else {
				//System.out.println("odd"+a[i]);
				k++;
			}
		}
		System.out.println("odd="+k+"|"+"even="+j);

	}

}
