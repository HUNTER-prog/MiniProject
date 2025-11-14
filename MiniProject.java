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
}