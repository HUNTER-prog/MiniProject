public class MiniProject {
	public static void main(String[] args) {

	}

	public static int[][] squareArray(int size) {
		int[][] array = new int[size][size];

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				array[i][j] = (int)(Math.random() * 10 + 1);
			}
		}

		return array;
	}

	public static int firstEven2DArray(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				if (array[i][j] % 2 == 0) return array[i][j];
			}
		}

		return -1;
	}

	public static int firstEvenNeighborsGreaterThan17(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				int value = array[i][j];

				if (value % 2 != 0) continue;
				if (j - 1 < 0 && j >= array[i].length) continue;
				if (array[i][j - 1] + array[i][j + 1] <= 17) continue;

				return value;
			}
		}

		return -1;
	}

	public static int firstOddNeighborsAllDirectionsGreaterThan33(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				int value = array[i][j];

				if (value % 2 != 0) continue;
				if (j - 1 < 0 && j >= array[i].length) continue;
				if (i - 1 < 0 && i >= array.length) continue;
				if (array[i][j - 1] + array[i][j + 1] + array[i + 1][j] + array[i - 1][j] <= 33) continue;

				return value;
			}
		}

		return -1;
	}
}