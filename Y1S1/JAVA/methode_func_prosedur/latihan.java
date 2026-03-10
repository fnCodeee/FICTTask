import java.util.Scanner;

public class latihan {
  public static String checkinGrade(String nama, int nilai) {
    if(nilai >= 75) {
      return "nama: " + nama + "\nnilai: " + nilai + "\nketerangan: " + "Selamat anda lulus!";
    } else {
      return "nama: " + nama + "\nnilai: " + nilai + "\nketerangan: " + "Maaf, coba lagi!";
    }    
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    String nama;
    int grade;
    
    System.out.println("\n=== Input Nama dan Nilai ===\n");
    System.out.print("nama: ");
    nama = input.nextLine();
    System.out.print("nilai: ");
    grade = input.nextInt();

    System.out.println("\n=== Nilai Akhir ===\n");
    System.out.println(checkinGrade(nama, grade));


  }
}