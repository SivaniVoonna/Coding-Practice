/******

Even index is the index where sum of both sides of the arrays is equal

***/
public class EvenIndex
{
	public static void main(String[] args) {
		int[] arr1 = {1, 2, 3, 4, 3, 2, 1};
		int[] arr2 = {1, 100, 50, -51, 1, 1};
		int[] arr3 = {20, 10, -80, 10, 10, 15, 35};
		int[] arr4 = {1, 2, 3, 4, 5};

		System.out.println(findEvenIndex(arr1)); // 3
		System.out.println(findEvenIndex(arr2)); // 1
		System.out.println(findEvenIndex(arr3)); // 0
		System.out.println(findEvenIndex(arr4)); // -1
	}

	public static int findEvenIndex(int[] arr)
	{
		int total_sum=0;
		for(int num:arr)
		{
			total_sum+=num;
		}
		int left_sum=0,right_sum;

		for(int i=0; i<arr.length; i++)
		{
			right_sum=total_sum-left_sum-arr[i];
			if (left_sum==right_sum)
			{
				return i;
			}
			left_sum+=arr[i];
		}
		return -1;
	}
}
