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

		return 0;
	}

	public static int firstEvenNeighborsGreaterThan17(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				int value = array[i][j];

				if (value % 2 == 0) {
					if (j - 1 >= 0 && j + 1 < array[i].length) {
						if (array[i][j - 1] + array[i][j + 1] > 17) return value;
					}
				}
			}
		}

		return 0;
	}

	public static int firstOddNeighborsAllDirectionsGreaterThan33(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				int value = array[i][j];

				if (value % 2 == 0) {
					if (j - 1 >= 0 && j + 1 < array[i].length) {
						if (i - 1 >= 0 && i + 1 < array.length) {
							if (array[i][j - 1] + array[i][j + 1] + array[i + 1][j] + array[i - 1][j] > 3) return value;
						}
					}
				}
			}
		}

		return 0;
	}
}