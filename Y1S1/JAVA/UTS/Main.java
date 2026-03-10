import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Hello World");

    // navbar Intro
    System.out.println("=== Basic Kalkulator ===\n");

    // List Operator
    System.out.println("Pilih Operator:\n1. Perkalian\n2. Pembagian\n3. Penjumlahan\n4. Pengurangan\n5. Modulus\n ");

    // Input methode: scanner
    System.out.print("input Operator: ");
    int operator_input = input.nextInt(); 
    // Input angka pertama
    

    // Switch methode Operation
    if (operator_input >= 1 && operator_input <= 5) {
      double hasil = 0; // inisialisasi!
      System.out.print("input angka ke-1: ");
      double angka1 = input.nextInt(); 
    
    // Input angka kedua
      System.out.print("input angka ke-2: ");
      double angka2 = input.nextInt(); 

      switch (operator_input) {
      case 1: 
        hasil = angka1 * angka2;
        break;
      case 2:
        if( angka2 == 0) {
          System.out.println("\nTidak terhitung!\n");
          return;
        } else {
          hasil = angka1 / angka2;
        }
        break;
      case 3:
        hasil = angka1 + angka2;
        break;
      case 4: 
        hasil = angka1 - angka2;
        break;
      case 5: // Bisa 'defailt:' || 'case 5:  '
         // KOndisi jika angka ke 2 0 maka return Tidak terdefinisi
        if( angka2 == 0) {
          System.out.println("\nTidak Terdefinisi\n");
          return;
        } else {
          hasil = angka1 % angka2;
        }
        break;
      }

      System.out.printf("\nhasil dari %.1f di kali %.1f adalah %.2f\n", angka1, angka2, hasil);
    } else {
      System.out.println("Nothing operation!");
    }
  }
}