// Alıştırma-18: Klavyeden girilen bir tamsayının haneleri toplamını veren program.
import java.util.Scanner;

public class Alistirma_18 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Bir tamsayi giriniz: ");
		int sayi = input.nextInt();

		int gecici = Math.abs(sayi);
		int toplam = 0;

		while (gecici > 0) {
			toplam = toplam + (gecici % 10);
			gecici = gecici / 10;
		}

		System.out.println(sayi + " sayisinin haneleri toplami: " + toplam);
	}
}
/* örnek çıktı
Bir tamsayi giriniz: 258
258 sayisinin haneleri toplami: 15
*/
