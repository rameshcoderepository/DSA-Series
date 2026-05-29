package linearbinarysearch;

public class LinearSearch {

	public static void main(String abc[]) {

		int number[] = { 2, 3, 4, 7, 9, 12, 15, 20 };
		int target = 15;

		int res = linearSearch(number, target);

		if (res != -1) {
			System.out.println("Element Index Found" + " " + res);
		} else {
			System.out.println("Element Index Not Found");
		}

	}

	public static int linearSearch(int[] number, int target) {

		int stepsTaken = 0;

		for (int i = 0; i < number.length; i++) {

			stepsTaken++;

			if (number[i] == target) {

				System.out.println("Number of steps Taken:" + " " + stepsTaken);
				return i;

			}

		}

		System.out.println("Number of steps Taken:" + " " + stepsTaken);
		return -1;
	}

}
