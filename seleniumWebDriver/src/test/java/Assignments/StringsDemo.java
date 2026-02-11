package Assignments;

public class StringsDemo {

	public static void main(String[] args) {
			
		String s ="Hello";
		System.out.println(s.concat("World"));
		System.out.println(s);
		
		System.out.println("*********************");
		
		StringBuilder sb = new StringBuilder("Hello");
		System.out.println(sb.append("World"));
		System.out.println(sb);

		System.out.println("*********************");
		
		StringBuffer su = new StringBuffer("java");
		System.out.println(su.append("script"));
		System.out.println(su);

	}

}
