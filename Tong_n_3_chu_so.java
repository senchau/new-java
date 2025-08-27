import java.util.Scanner;
public class Tong_n_3_chu_so {
	public static void main(String[] args) {  
        int n; //so nguyen co 3 chu so
        Scanner scan = new Scanner(System.in);
        System.out.println("Vui long input so tu nhien co 3 chu so");
        n = Integer.parseInt(scan.nextLine());
        int a = n/100;  // lay so hang tram
        // int b = (n/10) % 10;  //lay so hang chuc
         int b = (n%100)/ 10;  //lay so hang chuc
        int c = n % 10;  //lay hang don vi
        int tong = a + b + c;
    System.out.println("Tong cua so tu nhien ban da nhap la: " + tong);



    }}  