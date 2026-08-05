// Find frequency of each character in a string 
import java.util.HashMap;
import java.util.Map;

public class CharacterFrequency {

	public static void characterFrequency(String str) {

		Map<Character,Integer> frequencies = new HashMap<>();
		for(char c: str.toCharArray())
		{
			frequencies.put(c,frequencies.getOrDefault(c,0)+1);
		}

		for(Map.Entry<Character,Integer> entry : frequencies.entrySet())
		{
			System.out.println(entry.getKey()+"--->"+entry.getValue());
		}
	}

	public static void main(String[] args) {

		characterFrequency("programming");
	}
}