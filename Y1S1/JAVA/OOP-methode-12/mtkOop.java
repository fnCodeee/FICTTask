import java.util.Scanner;

class persegiPanjang {
  int panjang, lebar;

  int luas() {
    return panjang * lebar;
  }

  int keliling() {
    return 2 * (panjang + lebar);
  }

}

// Cara kedua juga bisa 
class persegiPanjang2 {

  public static int luas(int p, int l) {
    return p * l;
  }

  public static int keliling(int p, int l) {
    return 2 * (p + l);
  }

}

public class mtkOop {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    persegiPanjang data1 = new persegiPanjang();
    System.out.println("\n=== LUAS PERSEGI PANJANG ===\n");
    
    System.out.print("Masukan Panjang: ");
    data1.panjang = input.nextInt();
    
    System.out.print("Masukan Lebar: ");
    data1.lebar = input.nextInt();

    System.out.printf("Luas: %d\nKeliling: %d\n\n", data1.luas(), data1.keliling());
  }
}
