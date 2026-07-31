public class BinarySearch {
	public static int binarySearch(int[] arr, int target) {
		int left=0,right =arr.length-1,mid;

		while(left<=right)
		{
			mid=(left+right)/2;
			if(arr[mid]==target)
			{
				return mid;
			}
			else if(arr[mid]>target)
			{
				right=mid-1;
			}
			else
			{
				left=mid+1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = {2, 4, 6, 8, 10, 12, 14};
		int target = 10;

		int result = binarySearch(arr, target);

		if (result != -1) {
			System.out.println("Element found at index: " + result);
		} else {
			System.out.println("Element not found.");
		}
	}
}