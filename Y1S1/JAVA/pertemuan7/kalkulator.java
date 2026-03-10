import java.util.Scanner;
public class kalkulator {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("=== SELAMAT DATANG ===\n");
    System.out.println("Pilih Operator: \n1. Perkalian\n2. Pembagian\n3. Penjumlahan\n4. Pengurangan\n5. Modulus");


    System.out.print("\nInput Operator Menu di daftar: ");
    int operator_selected = input.nextInt();

    if (operator_selected < 1 || operator_selected >= 6) {
        System.out.println("Nothing Operator!");
      } else {

        System.out.println("\nInput angka pertama: ");
        int angka1 = input.nextInt();

        System.out.println("\nInput angka Kedua: ");
        int angka2 = input.nextInt();
        double hasil = 0;
    
        switch (operator_selected) {
          case 1: 
            hasil = angka1 * angka2;
            break;
          case 2: 
            if (angka2 != 0) {
              hasil = angka1 / angka2;
            } else {
              System.out.println("Tidak Terdefinisi");
              // return
            }
            break; 
          case 3: 
            hasil = angka1 + angka2;
            break;
          case 4: 
            hasil = angka1 - angka2;
            break;
          default:
            if (angka2 != 0) {
              hasil = angka1 % angka2;
            } else {
              System.out.println("Tidak Terdefinisi");
              // return
            }
            break; 
        }

        System.out.println("\nHasil: " + hasil);
      }
    }
}