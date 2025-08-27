// import java.util.Scanner;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Loop {

	public static void main(String[] args) {
		// final int TOTAL_COL = 18;

		// final int TOTAL_ROW = (TOTAL_COL + 1) / 2;
		// final int CENTER_POINT = TOTAL_ROW - 1;

		// for (int row = 0; row < TOTAL_ROW; row++) {

		// for (int col = 0; col < TOTAL_COL; col++) {

		// if (col == CENTER_POINT
		// || (col >= CENTER_POINT - row && col < CENTER_POINT)
		// || (col <= CENTER_POINT + row && col > CENTER_POINT)) {
		// System.out.print("*");
		// } else {
		// System.out.print(".");
		// }
		// }

		// System.out.println("");
		// }

		// int n = 5;
		// for (int row = 0; row < n; row++) {
		// for (int col = 0; col < n; col++) {
		// if (row == 0 || row == n - 1
		// )
		// System.out.print("*");
		// else {
		// Sys tem.out.print(" ");
		// }

		// }
		// System.out.println();
		// }
		// final int n = 30;
		// int sum = 0;
		// for (int i = 0; i <= n; i += 3) {
		// if (i % 3 == 0 && i % 5 != 0) {
		// sum += i;
		// System.out.println(sum);
		// }

		// }
		// System.out.println(sum);

		String[] names = { "John", "Thomas", "Tim", "Tom" };

		ArrayList<ArrayList<String>> result = new ArrayList<>();

		for (int i = 0; i < 10; i++) {
			result.add(new ArrayList<>()); // mỗi hàng là 1 ArrayList rỗng
		}

		for (int i = 0; i < names.length; i++) {

			for (int j = 0; j < result.size(); j++) {
				ArrayList<String> elem = result.get(j);

				if (elem.get(0) == names[i]) {

					System.out.println(names[i]);
					elem.add(names[i]);
				} else {
					ArrayList<String> newElem = new ArrayList();
					newElem.add(names[i]);

					result.add(newElem);
				}

			}

		}
		// System.out.println(result);
	}
}

// ...*...
// ..***..
// .*****.
// *******