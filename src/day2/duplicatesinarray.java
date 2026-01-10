package day2;

import java.util.Scanner;

public class duplicatesinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,12,10,20,10,40,40,50};
		int j=0;
		boolean sts=false;
		Scanner sc= new Scanner(System.in);
		int num=sc.nextInt();
		for(int i=0;i<=a.length-1;i++) {
			if(num==a[i]) {
				i++;
				j++;
				sts=true;
			}
		}if(sts==true) {
			System.out.println("duplicated"+j+"times");
		}
		else {
			System.out.println("not");
		}

	}

}
