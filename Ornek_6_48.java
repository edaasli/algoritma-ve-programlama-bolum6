// Örnek-6.48: Klavyeden girilen pozitif tamsayiyi tersten yazdiran program.
import java.util.Scanner;

public class Ornek_6_48 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Pozitif bir tamsayi giriniz: ");
		int sayi = input.nextInt();

		while (sayi <= 0) {
			System.out.print("Hatali giris! Pozitif bir tamsayi giriniz: ");
			sayi = input.nextInt();
		}

		int gecici = sayi;

		while (gecici > 0) {
			int basamak = gecici % 10;
			System.out.print(basamak);
			gecici = gecici / 10;
		}
	}
}
/* örnek çıktı
Pozitif bir tamsayi giriniz: 128
821
  */
