package linearbinarysearch;

public class BinarySearch {

	public static void main(String abc[]) {

		int number[] = { 2, 3, 4, 7, 9, 12, 15, 20 };
		int target = 15;

		int res = binarySearch(number, target);

		if (res != -1) {
			System.out.println("Element Index Found" + " " + res);
		} else {
			System.out.println("Element Index Not Found");
		}
	}

	public static int binarySearch(int[] number, int target) {

		int left = 0;

		int stepsTaken = 0;

		int right = number.length - 1;

		while (left <= right) {

			stepsTaken++;

			int mid = (left + right) / 2;

			if (number[mid] == target) {
				System.out.println("Number of steps Taken:" + " " + stepsTaken);
				return mid;
			} else if (number[mid] < target) {
				left = mid + 1; // right shift
			} else {
				right = mid - 1; // left shift
			}

		}
		System.out.println("Number of steps Taken:" + " " + stepsTaken);
		return -1;
	}

}
