package day2;

import java.util.Scanner;

public class searchinganArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,30,40,50,60};
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number");
		boolean status=false;
		int an =sc.nextInt();
		/* int sn=0; */
		for(int i=0;i<=a.length-i;i++) {
			
			if(an==a[i]) {
				System.out.println("found");
				status=true;
				break;
			}
	
			
		}if(status==false) {
			System.out.println("not found");
		}
		
	}

}
