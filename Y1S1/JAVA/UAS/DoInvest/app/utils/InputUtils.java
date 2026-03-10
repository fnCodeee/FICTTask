package app.utils;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class InputUtils {

  public static double inputDouble(Scanner input, String pesan) {
    while (true) {
      try {
        System.out.print(pesan);

        return input.nextDouble();
      } catch (Exception e) {
        // TODO: handle exception
        System.out.println(color.RED + "Input harus berupa angka!" + color.RESET);
        input.nextLine();
      }
    }
  }

  public static int inputInt(Scanner input, String pesan) {
    while (true) {
      try {
        System.out.print(pesan);
        return input.nextInt();
      } catch (Exception e) {
        // TODO: handle exception
        System.out.println(color.RED + "Input harus berupa angka!" + color.RESET);
        input.nextLine();
      }
    }
  }

  public static int inputInt_risk(Scanner input, String pesan) {
    while (true) {
      try {
        System.out.print(pesan);
        int nilai = input.nextInt();
        if (nilai >= 1 && nilai <= 3) {
          return nilai;
        } else {
          System.out.println(
          color.YELLOW + "Input harus angka antara 1 sampai 3!" + color.RESET);
        }
      } catch (Exception e) {
        System.out.println(color.RED + "Input harus berupa angka!" + color.RESET);
        input.nextLine();
      }
    }
  }

  public static char inputChar(Scanner input, String pesan) {
    while (true) {
      System.out.print(pesan);
      String s = input.next();

      if (s.length() == 1) {
        return s.charAt(0);
      }
      // TODO: handle exception
      System.out.println(color.RED + "Input harus 1 karakter !" + color.RESET);
    }
  }

  public static String inpuString(Scanner input, String pesan) {
    while (true) {
      try {
        System.out.print(pesan);
        return input.nextLine();
      } catch (Exception e) {
        System.out.println(color.RED + "Input Harus Berupa String!" + color.RESET);
        input.nextInt();
      }
    }
  }
}
