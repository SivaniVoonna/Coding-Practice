/***
 * Anagram

Two strings are anagrams if they contain the same characters with 
the same frequencies, but possibly in a different order.

**/

public class Anagram {

	public static boolean isAnagram(String s1, String s2) {

      String str1= s1.toLowerCase();
      String str2 =s2.toLowerCase();
      
      int[] frequency = new int[26];
      
      if(str1.length() != str2.length())
      {
          return false;
      }
      
      for(int i=0;i<str1.length();i++)
      {
          frequency[str1.charAt(i)-'a']++;
          frequency[str2.charAt(i)-'a']--;
      }
      
      for(int count: frequency)
      {
          if(count!=0)
          {
              return false;
          }
      }
      
      return true;
      
      
	}

	public static void main(String[] args) {

		System.out.println(isAnagram("listen", "silent"));       // true
		System.out.println(isAnagram("DebitCard", "BadCredit")); // true
		System.out.println(isAnagram("hello", "world"));         // false
		System.out.println(isAnagram("anagram", "nagaram"));     // true
	}
}