package app;

import app.controller.InvestmentCalculator;
import app.utils.*;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    // variable
    int risk_profile;
    double modal_awal;
    double pendapatan_bulanan;
    double pengeluaran_bulanan;
    int jangkaWaktu;
    char reset_program = 'y';

    // judul & deskripsi
    System.out.println("\n=== RENCANA INVESTASI ===\n");
    System.out.println(color.YELLOW
        + "Aplikasi ini membantu kamu merancang rencana investasi berdasarkan modal awal,\nkontribusi bulanan, dan profil risiko.");

    // Loop Program
    while (reset_program == 'y') {
      System.out.println();

      // Input Dana (Pendapatan, Pengeluaran, Modal)
      pendapatan_bulanan = InputUtils.inputDouble(input,
          color.RESET + "Masukan pendapatan bulanan: " + color.GREEN + "Rp ");
      pengeluaran_bulanan = InputUtils.inputDouble(input,
          color.RESET + "Masukan pengeluaran per bulan: " + color.GREEN + "Rp ");
      modal_awal = InputUtils.inputDouble(input, color.RESET + "Masukan modal awal: " + color.GREEN + "Rp ");

      // Profil resiko + Input Resiko
      System.out
          .println(color.RESET + "\nProfil Resiko\n" + color.GREEN + "1. Rendah" + color.YELLOW + "\n2. Menengah"
              + color.RED + "\n3. Tinggi\n");
      risk_profile = InputUtils.inputInt_risk(input, color.RESET + "Pilih (1-3): " + color.GREEN);

      System.out
          .println(color.RESET + "\nTujuan / Jangka waktu investasi: \n" + color.YELLOW + "1. Jangka Pendek"
              + color.YELLOW + "\n2. Jangka Menengah"
              + color.YELLOW + "\n3. Jangka Panjang\n");
      jangkaWaktu = InputUtils.inputInt_risk(input, color.RESET + "Pilih (1-3): ");

      InvestmentCalculator calc = new InvestmentCalculator(modal_awal, pendapatan_bulanan,
          pengeluaran_bulanan, risk_profile, jangkaWaktu);

      System.out.print(color.BLUE + "\n\nAnalisis");
      for (int i = 0; i < 3; i++) {
        System.out.print(".");
        calc.delay(400);
      }

      System.out.println(color.RESET);  

      // Ouput analisis
      // Catatan & Motivasi:
      System.out.println("\n\n === HASIL AKHIR ===");
      System.out.println(calc.template());

      System.out.print("\nApakah anda ingin mengulangi perhitungan? (y/n): ");
      reset_program = input.next().charAt(0);
    }
  }

}
