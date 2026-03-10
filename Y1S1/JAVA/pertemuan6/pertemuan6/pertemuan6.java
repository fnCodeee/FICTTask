import java.util.Scanner;

public class pertemuan6 {
  public static void main(String[] args) {
    String[] menu = {"Nasi Goreng","Nasi Padang", "Nasi Uduk", "Nasi Bakar" };
    int[] harga = {500, 2000, 7000, 10000 };

    System.out.println("\n Selamat Datang di Rumah makan BAHARI!\n");
    System.out.println("Daftar Menu : \n");
    for(int i = 0; i < menu.length; i++) {
      System.out.printf("%d. %s: Rp %d\n",i+1, menu[i], harga[i]);
    }

  Scanner input = new Scanner(System.in);
  System.out.print("\nSilahkan masukan nomor menu:");
  int select = input.nextInt();
  int porsi = 0;
  
  String value;
  int hargamenu = 0;
  double total = 0;
  double potongan = 0;
  

    switch(select){
      case 1 :
        value = menu[0];
        hargamenu = harga[0];
        break;
      case 2 :
        value = menu[1];
        hargamenu = harga[1];
        break;
      case 3 :
        value = menu[2];
        hargamenu = harga[2];
        break;
      case 4 :
        value = menu[3];
        hargamenu = harga[3];
        break;
      default : 
        value = "\nTidak tersedia";
  }
  if(select < 5) {
    System.out.print("Silahkan masukan jumlah porsi:");
    porsi = input.nextInt();
      if(porsi >= 5) {
        potongan = 20 * (hargamenu * porsi)/100;
        total = hargamenu * porsi - potongan;
      } else {
        total = hargamenu * porsi;
      }
    System.out.printf("\nPesanan: %s %d/porsi\nTotal: %.0f\n", value, porsi, total);

    input.close();
  } else {
    System.out.println(value);
  }

    
  }
}