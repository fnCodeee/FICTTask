  import java.util.Scanner;

  public class Main {
    public static void main(String[] args) {
      // navbar 
      System.out.println("=== KALKULATOR SEDERHANA === \n");
      System.out.println("Operator Pilihan: \n1. Perkalian\n2. Pembagian\n3. Penjumlahan\n4. Pengurangan\n5. Modulus\n");
      
      // Input scanner 
      Scanner input = new Scanner(System.in);
      int operator_input;
      double angka1, angka2, result = 0;
      
      char restart_program = 'y';

        // restart_program :
        while(restart_program == 'y') {
        // Input operasi
        System.out.print("input Operator: ");
        operator_input = input.nextInt();

        // Input angka pertama
        

      if (operator_input >= 1 && operator_input <= 5) {
        System.out.print("input angka pertama: ");
        angka1 = input.nextInt();

        // input angka kedua
        System.out.print("input angka kedua: ");
        angka2 = input.nextInt();

      // Switch Logic
      switch(operator_input) {
        case 1:
            result = angka1 * angka2;
            break;
        case 2:
            if(angka2 == 0) {
              System.out.println("\nTidak Ter Definisi!\n");
              return;
            } else {
              result = angka1 / angka2;
            }
            break;
        case 3:
            result = angka1 + angka2;
            break;
        case 4:
            result = angka1 - angka2;
            break;
        case 5: // 'default :' OR 'case 5: ' 
            if(angka2 == 0) {
              System.out.println("\nTidak Ter Definisi!\n");
              return;
            } else {
              result = angka1 % angka2;
            }
            break;
      }
      System.out.printf("\nHasil : %.1f\n", result);
      } else {
        System.out.println("Tidak Ada operator!");
      }

      System.out.print("\napakah anda ingin mengulangi program? (y/n): ");
      restart_program = input.next().charAt(0);
      System.out.println();
    }
    }
  }