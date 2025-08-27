import java.util.Scanner;
public class Case1_Cinema{
	public static void main(String[] args) {  
String tenPhim = "Zero To Hero at Cybersoft";
System.out.println("Ten Phim:....." + tenPhim);

int priceLon = 150000;
System.out.println("Gia ve nguoi lon la:...." + priceLon);

int priceBe = 75000;
System.out.println("Gia ve tre em la:..." + priceBe);

int quantityLon = 10;
System.out.println("So luong ve nguoi lon da ban la:..." + quantityLon);

int quantityBe = 20;
System.out.println("So luong ve tre em da ban la:..." + quantityBe);

double donation = 0.15;
System.out.println("So phan tram quyen gop tu thien la:..." + (donation *100)+"%");

int revenue = (priceLon * quantityLon) + (priceBe * quantityBe);
System.out.println("Tong doanh thu la:..." + revenue);


double totalDonation = donation * revenue;
System.out.println("Tong tien tu thien la:..." + totalDonation);

double totalRevenue = revenue - totalDonation;
System.out.println("Tong doanh thu con lai la:..." + totalRevenue);






    }}