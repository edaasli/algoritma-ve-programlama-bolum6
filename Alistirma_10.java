// Alıştırma-10: Girilen N (N > 20) değerine göre 10-N toplamını, 5-N tek sayıların çarpımını ve 14-N çift sayıların toplamını hesaplayan program.
import java.util.Scanner;

public class Alistirma_10 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("20'den buyuk bir N tamsayisi giriniz: ");
		int n = input.nextInt();

		while (n <= 20) {
			System.out.print("Hatali giris! N degeri 20'den buyuk olmalidir: ");
			n = input.nextInt();
		}

		int toplam10N = 0;
		double carpim5NTek = 1.0;
		int toplam14NCift = 0;

		for (int i = 1; i <= n; i++) {
			if (i >= 10 && i <= n) {
				toplam10N = toplam10N + i;
			}

			if (i >= 5 && i <= n && i % 2 != 0) {
				carpim5NTek = carpim5NTek * i;
			}

			if (i >= 14 && i <= n && i % 2 == 0) {
				toplam14NCift = toplam14NCift + i;
			}
		}

		System.out.println("10-" + n + " arasi sayilarin toplami: " + toplam10N);
		System.out.println("5-" + n + " arasi tek sayilarin carpimi: " + carpim5NTek);
		System.out.println("14-" + n + " arasi cift sayilarin toplami: " + toplam14NCift);
	}
}
/*
20'den buyuk bir N tamsayisi giriniz: 58
10-58 arasi sayilarin toplami: 1666
5-58 arasi tek sayilarin carpimi: 1.6505992300267321E38
14-58 arasi cift sayilarin toplami: 828
*/
