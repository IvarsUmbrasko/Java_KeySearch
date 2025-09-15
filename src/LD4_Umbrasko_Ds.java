import java.util.*;
import java.io.*;

public class LD4_Umbrasko_Ds {

	static int[] readArray(String fileName) {
		try {
			Scanner file = new Scanner(new File(fileName));
			int[] array = new int[100000];
			int i = 0;
			while (file.hasNextInt()) {
				array[i++] = file.nextInt();
			}
			file.close();
			return Arrays.copyOf(array, i);
		} catch (FileNotFoundException e) {
			return null;
		}
	}

	static boolean writeArray(int[] array, String fileName) {
		try {
			PrintWriter file = new PrintWriter(new FileWriter(fileName));
			for (int i = 0; i < array.length; i++) {
				file.println(array[i]);
			}
			file.close();
			return true;

		} catch (IOException e) {
			return false;
		}
	}

	static int[] randomArray(int size, int min, int max) {
		Random rand = new Random();
		int[] array = new int[size];
		for (int i = 0; i < size; i++) {
			array[i] = rand.nextInt(max - min + 1) + min;
		}
		return array;
	}

	static void showArray(int[] array, int index) {
		for (int i = 0; i < array.length; i++) {
			if (index == i && index >= 0) {
				System.out.print(array[i] + "*" + "\t");
			} else {
				System.out.print(array[i] + "\t");
			}
			if (i % 10 == 9) {
				System.out.println();
			}
		}
		if (array.length % 10 != 0) {
			System.out.println();
		}
	}

	static boolean isAscending(int[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

	static void swap(int[] array, int pos1, int pos2) {
		int temp;
		temp = array[pos1];
		array[pos1] = array[pos2];
		array[pos2] = temp;
	}

	static void sortArray(int[] array, int L, int R) {
		if (L < R) {
			int p = array[(L + R) / 2];
			int li = L, ri = R;
			while (li <= ri) {
				while (array[li] < p) {
					li++;
				}
				while (array[ri] > p) {
					ri--;
				}
				if (li <= ri) {
					swap(array, li, ri);
					li++;
					ri--;
				} else {
					break;
				}
			}
			sortArray(array, L, ri);
			sortArray(array, li, R);
		}
	}

	static int searchSequential(int[] array, int key) {
		int n = array.length;
		for (int i = 0; i < n; i++) {
			if (array[i] == key) {
				return i;
			}
		}
		return -1;
	}

	static int searchBinary(int[] array, int key) {
		int l = 0, r = array.length - 1;
		while (l < r) {
			int x = (l + r) / 2;
			if (array[x] == key) {
				return x;
			} else if (key > array[x]) {
				l = x + 1;
			} else if (key < array[x]) {
				r = x - 1;
			}
		}
		return -1;
	}

	static int searchInterpolation(int[] array, int key) {
		int l = 0, r = array.length - 1;
		int x = 0;
		while (r - l >= 0) {
			x = l + (r - l) * (key - array[l]) / (array[r] - array[l]);
			if (array[x] == key) {
				return x;
			} else if (key > array[x]) {
				l = x + 1;
			} else {
				r = x - 1;
			}
		}
		return -1;
	}

	static void arraySearchInterface(int[] arrayA, int key) {
		int i = -1;
		long startTime = 0, endTime = 0;
		int choose;
		System.out.println("Unsorted Array");
		showArray(arrayA, i);
		System.out.println("Ascending: " + isAscending(arrayA));

		try (Scanner sc = new Scanner(System.in)) {
			do {
				System.out.println("Please select search option - ");
				System.out.println("Press 1 to choose sequential search");
				System.out.println("Press 2 to choose binary search");
				System.out.println("Press 3 to choose interpolation search");
				System.out.println("Press 4 to sort array");
				choose = sc.nextInt();

				if ((choose == 2 || choose == 3) && !isAscending(arrayA)) {
					System.out.println("you need to sort array first!");
					continue;
				}

				startTime = System.currentTimeMillis();
				switch (choose) {

				case 1:
					System.out.println("Your choise is Sequential search");
					i = searchSequential(arrayA, key);
					break;
				case 2:
					System.out.println("Your choise is Binary search");
					i = searchBinary(arrayA, key);
					break;
				case 3:
					System.out.println("Your choise is Interpolation search");
					i = searchInterpolation(arrayA, key);
					break;
				case 4:
					sortArray(arrayA, 0, arrayA.length - 1);
					System.out.println("Array sorted");
					System.out.println("Press 1 to choose sequential search");
					System.out.println("Press 2 to choose binary search");
					System.out.println("Press 3 to choose interpolation search");

					int chooseAfterSorting = sc.nextInt();
					startTime = System.currentTimeMillis();
					switch (chooseAfterSorting) {
					case 1:
						System.out.println("Your choice is Sequential search");
						i = searchSequential(arrayA, key);
						break;
					case 2:
						System.out.println("Your choice is Binary search");
						i = searchBinary(arrayA, key);
						break;
					case 3:
						System.out.println("Your choice is Interpolation search");
						i = searchInterpolation(arrayA, key);
						break;
					}
					endTime = System.currentTimeMillis();
					break;
				}
				endTime = System.currentTimeMillis();

			} while ((choose == 2 || choose == 3) && !isAscending(arrayA));

		}
		System.out.println("Search miliseconds: " + (endTime - startTime));
		showArray(arrayA, i);
		System.out.println("Ascending: " + isAscending(arrayA));
		writeArray(arrayA, "../LD4_Umbrasko_Ds/result.txt");
		if (i == -1) {
			System.out.println("Key " + key + " not found ");
		} else {
			System.out.println("Key " + key + " found on " + i + " index");
		}
	}

	public static void main(String[] args) {
		int[] arrayA = readArray("../LD4_Umbrasko_Ds/source.txt");
		Scanner sc = new Scanner(System.in);
		if (arrayA == null) {
			System.out.println("Fault to read file source.txt");
			System.out.println("Enter array size");
			int size = sc.nextInt();
			do {
				if (size > 100000) {
					System.out.println("Please enter value less than 10000");
					size = sc.nextInt();
				}
			} while (size > 100000);
			arrayA = randomArray(size, -10000, 10000);
			int i = -1;
			showArray(arrayA, i);
			System.out.println("Enter key to find");
			int key = sc.nextInt();
			arraySearchInterface(arrayA, key);

		} else {
			int key = sc.nextInt();
			arraySearchInterface(arrayA, key);
		}
		sc.close();
	}
}