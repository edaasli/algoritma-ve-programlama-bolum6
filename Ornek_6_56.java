// Örnek-6.56: Klavyeden girilen iki pozitif tamsayının ortak katlarının en küçüğü (OKEK) ile ortak bölenlerinin en büyüğünü (OBEB) hesaplayan program.
import java.util.Scanner;

public class Ornek_6_56 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Birinci pozitif tamsayiyi giriniz: ");
		int a = input.nextInt();

		while (a <= 0) {
			System.out.print("Hatalı giriş! Pozitif bir tamsayi giriniz: ");
			a = input.nextInt();
		}

		System.out.print("Ikinci pozitif tamsayiyi giriniz: ");
		int b = input.nextInt();

		while (b <= 0) {
			System.out.print("Hatalı giriş! Pozitif bir tamsayi giriniz: ");
			b = input.nextInt();
		}

		int okek = a * b;
		for (int i = a * b; i >= 1; i--) {
			if (i % a == 0 && i % b == 0) {
				okek = i;
			}
		}

		int kucuk = a;
		if (b < a) {
			kucuk = b;
		}

		int obeb = 1;
		for (int i = 1; i <= kucuk; i++) {
			if (a % i == 0 && b % i == 0) {
				obeb = i;
			}
		}

		System.out.println("OKEK(" + a + ", " + b + ") = " + okek);
		System.out.println("OBEB(" + a + ", " + b + ") = " + obeb);
	}
}
/* örnek çıktı
Birinci pozitif tamsayiyi giriniz: 12
Ikinci pozitif tamsayiyi giriniz: 18
OKEK(12, 18) = 36
OBEB(12, 18) = 6
*/
  
