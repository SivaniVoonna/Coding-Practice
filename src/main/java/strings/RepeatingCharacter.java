import java.util.HashSet;

public class RepeatingCharacter {

	public static char firstRepeatingChar(String str) {
		HashSet<Character> set = new HashSet<>();

		for (char ch : str.toCharArray()) {
			if (set.contains(ch)) {
				return ch;
			}
			set.add(ch);
		}

		return '\0';
	}

	public static void main(String[] args) {
		System.out.println(firstRepeatingChar("programming"));
	}
}