package stringmethods;

public class mutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//string buffer vs string builder
		/*
		 * String s="welcome"; s.concat("java"); System.out.println(s);
		 */
		//
		
		StringBuffer s =new StringBuffer("welcome"); 
		s.append(" home");
		System.out.println(s);

	}

}
