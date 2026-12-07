//Klavyeden 'Derece' cinsinden girilen açıyı 'Radyan' ve 'Grad' cinsine çeviren program.
import java.util.Scanner;
public class Ornek_6_2 {

	public static void main(String[] args) {
	Scanner input= new Scanner(System.in);
	System.out.println("Lütfen açıyı giriniz: ");
	double aci= input.nextDouble();
	double radyan=aci*Math.PI/180;
	double grad=aci*200/180;
	System.out.println(aci+" derece "+radyan+" radyandır. ");
	System.out.println(aci+" derece "+grad+" graddır.");
	
	
		
	}

}
