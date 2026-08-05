/* Implement a method which performs basic string compression
by counting sequences of repeating characters.
Given "AABBBCCCD" it should return "A2B3C3D1".


Sample Input:

AABBBCCCD
KKKKK
AABCA

Sample Output:

A2B3C3D1
K5
A2B1C1A1
*/


import java.io.*;
import java.util.*;

public class StringCompression {

	static String compress(String str) {
		// Your code here
		String result="";
		int count=1;

		for(int i=1; i<=str.length(); i++)
		{
			if(i<str.length()&& (str.charAt(i)==str.charAt(i-1)))
			{
				count++;
			}
			else
			{
				result+=str.charAt(i-1)+""+count;
				count=1;
			}
		}
		return result;
	}

	public static void main(String[] args) {
		String input = "AABBBCCCD";
		String result = compress(input);
		System.out.println("result -->"+ result);
		
		//input 2 
	    input = "ABCDE";
		result = compress(input);
		System.out.println("result -->"+ result);
		
		//input 3
	    input = "KKKKK";
		result = compress(input);
		System.out.println("result -->"+ result);
		
	    //input 4
	    input = "Abcda";
		result = compress(input);
		System.out.println("result -->"+ result);
	}
}