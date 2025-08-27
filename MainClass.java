import java.util.Scanner;
public class MainClass {

	public static void main(String[] args) {

		// System.out.println("Hello World");
		// System.out.println(2020);
		// System.out.print(2020);
		final float PI =3.14f;
		Scanner scan = new Scanner(System.in);
		// System.out.println("Please input the first number");
		// String value1 = scan.nextLine();
		// System.out.println("lease input the Second number");
		// String value2 = scan.nextLine();

		// int num1 = Integer.parseInt(value1);
		// int num2 = Integer.parseInt(value2);
		// int total = num1 + num2;
		// System.out.println("Tổng là: " + total);
		float bankinh =3;
		float chuvi = bankinh *2*PI;
		float dientich = bankinh * bankinh * PI;
	    System.out.println("Chu vi: " + chuvi);
        System.out.println("Diện tích: " + dientich);	

	}
}
