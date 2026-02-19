import java.util.Scanner;

public class Lingkaran {
	public static void main (String[] args){
		// Membuat Scannr untu input pengguna 
		Scanner input = new Scanner(System.in);
		
		//konstanta PI
		final double PI = 3.14159;
			
		//Meminta input jari-jari ligkaran
		System.out.print("Masukan jari-jari lingkaran: ");
		double jariJari = input.nextDouble();
		
		//Menghitung luas lingkaran (L = p * r^2)
		double luas = PI * Math.pow(jariJari, 2);
		
		//Menghitung kelling lingkaran (k = 2*p*r)
		double keliling = 2 * PI * jariJari;
		
		//Menampilkan hasil
		System.out.println("Luas lingkaran: "+ luas);
		System.out.println("Keliling lingkaran: "+ keliling);
		
		//menutup scanner
		input.close();
		
	}
}