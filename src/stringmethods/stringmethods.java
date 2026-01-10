package stringmethods;

public class stringmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="welcome";
		String d="home";
		//String m=new String("welcome");
		System.out.println(s);
		
		//length()---return string length
		System.out.println(s.length());
		
		//concat--to join string
		System.out.println(s.concat(d));
		
		//trim()
		String m="    mass   ";
		System.out.println(m.length());
		System.out.println((m.trim()).length());
		
		//charAt()---starts from 0
		s="welcome";
		System.out.println(s.charAt(5));
	
	
	}
	
	

}
