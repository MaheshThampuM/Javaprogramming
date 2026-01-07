package day2;

public class sumofanumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int no=1234;
		int sum=0 ;
		
		while(no!=0) {
			int dno=no%10;
			sum=sum+dno;
			no=no/10;
			
		}
		System.out.println(sum);

	}

}
