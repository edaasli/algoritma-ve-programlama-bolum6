//Ornek-6.3. Klavyeden iki kenarı ve derece cinsinden aradaki açısı girilen üçgenin alanını hesaplayan program.
import java.util.Scanner;
public class Ornek_6_3 {

	public static void main(String[] args) {
	Scanner input= new Scanner(System.in);
	System.out.println("Lütfen birinci kenarı giriniz: ");
	double a=input.nextDouble();
	System.out.println("Lütfen ikinci kenarı giriniz: "); 
	double b=input.nextDouble();
	System.out.println("Lütfen aradaki açıyı giriniz: ");
	double aci=input.nextDouble();
	double alan=a*b*Math.sin(aci*Math.PI/180)/2;
	System.out.println("Üçgenin alanı= "+alan);
	

	}

}
/*örnek çıktı
Lütfen birinci kenarı giriniz: 
3
Lütfen ikinci kenarı giriniz: 
4
Lütfen aradaki açıyı giriniz: 
90
Üçgenin alanı= 6.0
*/
