//Ornek-6.20. Klavyeden girilen pozitif bir a tamsayısının tam bölenlerini hesaplayıp listeleyen program.
import java.util.Scanner;
public class Ornek_6_20 {

	public static void main(String[] args) {
	Scanner input= new Scanner(System.in);
	System.out.println("Lütfen pozitif bir sayı giriniz: ");
	int a=input.nextInt();
	while (a<=0) {
		System.out.println("Hatalı giriş ! Lütfen 0'dan büyük bir tam sayı giriniz:");
     a= input.nextInt();
	} 
	System.out.print(a+ " sayısının tam bölenleri: ");
	
		for (int i = 1; i <=a; i++) {
		 if(a % i == 0) {
			 if(i==1) {
			 System.out.print(i);
			 } else {
				 System.out.print(", "+i);
			 }
				
			}
			
		}
		System.out.println();

     input.close();
	}

}

/* örnek çıktı
Lütfen pozitif bir sayı giriniz: 
-45
Hatalı giriş ! Lütfen 0'dan büyük bir tam sayı giriniz:
58
58 sayısının tam bölenleri: 1, 2, 29, 58
*/
