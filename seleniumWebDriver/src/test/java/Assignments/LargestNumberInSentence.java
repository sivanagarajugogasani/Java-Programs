package Assignments;

public class LargestNumberInSentence
{

	public static void main(String[] args)
	{
		String str = "I have 25 apples, 100 mangoes and 45 bananas";
		String str1 = str.replaceAll("[^0-9]", " ");
		System.out.println(str1);
		
		System.out.println(str1.trim());
		
		String [] arr = str1.split("\\s+");
		System.out.println(arr);
		
		
		
		


	}

}
