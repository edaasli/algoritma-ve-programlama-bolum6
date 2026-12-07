// Alıştırma-17: z = a + jb karmaşık sayısını trigonometrik ve üstel biçimde yazdıran program.
import java.util.Scanner;

public class Alistirma_17 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Gercek kisim (a) degerini giriniz: ");
		double a = input.nextDouble();

		System.out.print("Sanal kisim (b) degerini giriniz: ");
		double b = input.nextDouble();

		double r = Math.sqrt(a * a + b * b);
		double tetaRadyan = Math.atan(b / a);
		double tetaDerece = tetaRadyan * 180.0 / Math.PI;

		System.out.println("Modul (r): " + r);
		System.out.println("Aci (teta): " + tetaRadyan + " radyan (" + tetaDerece + " derece)");
		System.out.println("Trigonometrik bicim: z = " + r + " * (Cos(" + tetaDerece + "°) + j*Sin(" + tetaDerece + "°))");
		System.out.println("Ustel bicim: z = " + r + " * e^(j*" + tetaRadyan + ")");
	}
}
/* örnek çıktı
Gercek kisim (a) degerini giriniz: 3
Sanal kisim (b) degerini giriniz: 4
Modul (r): 5.0
Aci (teta): 0.9272952180016122 radyan (53.13010235415598 derece)
Trigonometrik bicim: z = 5.0 * (Cos(53.13010235415598°) + j*Sin(53.13010235415598°))
Ustel bicim: z = 5.0 * e^(j*0.9272952180016122)
*/
