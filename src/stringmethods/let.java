package stringmethods;

import java.util.Scanner;

public class let {

	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter the numbe");
		Scanner sc=new Scanner(System.in);
		
		String letter= sc.next();
		System.out.println("enter the letter to find out the re appearnce");
		String letter1= sc.next();
		int i;
		int count=0;
		int number=letter.length();
		for(i=0;i<=number-1;i++) {
			
			if(letter1.equals(letter.charAt(i))) {
				count++;
			}else {
				System.out.println("No values");
			}
			System.out.println("Values repeated"+count);
			
		}
		
		

	}

}
