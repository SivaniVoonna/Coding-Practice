/**
 *
 * Find the count of duplicates in the string 
 * 
 * 
 **/
 

import java.util.Map;
import java.util.HashMap;

public class CountingDuplicates {

	public static void main(String args[])
	{
		System.out.println(duplicateCount(""));
		System.out.println(duplicateCount("abcde"));
		System.out.println(duplicateCount("abcdeaa"));
		System.out.println(duplicateCount("abcdeaB"));
		System.out.println(duplicateCount("Indivisibilities"));
		System.out.println(duplicateCount("abcdefghijklmnopqrstuvwxyz"));
		System.out.println(duplicateCount("abcdefghijklmnopqrstuvwxyzaaAb"));
		System.out.println(duplicateCount("abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz"));
		System.out.println(duplicateCount("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"));
	}
	public static int duplicateCount(String text) {
		text = text.toLowerCase();
		Map<Character,Integer> frequency = new HashMap<>();
		for(char c : text.toCharArray())
		{
			frequency.put(c, frequency.getOrDefault(c,0)+1);
		}

		int count =0;

		for (int value : frequency.values())
		{
			if(value>1)
			{
				count++;
			}
		}


		return count;
	}
}