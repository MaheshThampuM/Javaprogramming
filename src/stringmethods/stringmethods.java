package stringmethods;

import java.util.Arrays;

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
		String n="    Mass   ";
		System.out.println(m.length());
		System.out.println((m.trim()).length());
		
		//charAt()---starts from 0
		s="welcome";
		System.out.println(s.charAt(5));
		
		//contains()---returs true/false
		///check a string is part of the min string
		
		System.out.println(s.contains("welome"));

		//equals(), equalsIgnoreCase();--
		
		System.out.println(m.equals(n));

		//replace()
		s="welcome to mahesh test scenario";
		//System.out.println(s.replace('e', 'Y'));
		
		System.out.println(s.replace("mahesh","thampu"));
		
		//substring();
		s="weLCome";
		System.out.println(s.substring(1,5));
		//toUpperCase()  toLowerCase()---convert
		
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		s="abc@gmail.com";
		
		String data[]=s.split("@");
		System.out.println(data[0]);
		System.out.println(data[1]);
			
		String amount="$15,20,25";
		/*
		 * amount=amount.replace("$", ""); System.out.println(amount); String[]
		 * data1=amount.split(","); System.out.println(data1[0]);
		 * System.out.println(data1[1]); System.out.println(data1[2]);
		 */
		String s1="abc 123 xyz";
		String s11[]=s1.split(" ");
		System.out.println(Arrays.toString(s11));
		
		String name="John Kennedy";
		name=name.toLowerCase();
		System.out.println(name.contains("john"));
	}
	
	

}
