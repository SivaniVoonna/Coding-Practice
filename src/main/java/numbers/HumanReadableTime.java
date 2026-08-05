/**
 * 
 * 
 * Given time in seconds, Print the time in format HH:MM:SS
 * 
 * 
 * 
 **/

public class HumanReadableTime {

	public static void main(String args[])
	{
		System.out.println(makeReadable(0));      // 00:00:00
		System.out.println(makeReadable(5));      // 00:00:05
		System.out.println(makeReadable(60));     // 00:01:00
		System.out.println(makeReadable(86399));  // 23:59:59
		System.out.println(makeReadable(359999)); // 99:59:59
	}
	public static String makeReadable(int seconds) {
		int minutes = seconds/60;
		int seconds_final = seconds % 60;
		int hours_final = minutes/60;
		int minutes_final = minutes%60;

		return String.format("%02d:%02d:%02d", hours_final, minutes_final, seconds_final);
	}
}