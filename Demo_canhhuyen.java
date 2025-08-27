import java.util.Scanner;
public class Demo_canhhuyen {
	public static void main(String[] args) {  
        int edge1; //canh goc vuong 1
        int edge2; //canh goc vuong 2

        Scanner scan = new Scanner(System.in);
        System.out.println("Vui long Nhap canh 1: ");
        edge1 = Integer.parseInt(scan.nextLine()) ;
        System.out.println("Vui long Nhap canh 2: ");
        edge2 = Integer.parseInt(scan.nextLine()) ;
        double edge3 = Math.sqrt(edge1*edge1 + edge2*edge2);
        System.out.println("Canh huyen la: "+edge3);
        // String chuoi = scan.nextLine();
        // System.out.println("Chuoi ban vua nhap la \t" + chuoi);

}
}