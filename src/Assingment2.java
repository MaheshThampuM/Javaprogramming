import java.util.Scanner;

public class Assingment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the Data");
		String nw=input.next();		
		String rev="";
		
		int m =nw.length();
		for (int i=m-1;i>=0;i--) {
			rev=rev+ nw.charAt(i);
		}
		if(nw.equals(rev)) {
			System.out.println("Palindormic");
		}else {
			System.out.println("Not palin");
		}
		System.out.println("reverse=" + rev);
		
		
		

	}

}
