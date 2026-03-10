import java.util.Scanner;
public class main {
  public static void mahasiskuy() {
    String name = "Rakuy";
    int usia = 18;
    System.out.println(name + ": " + usia + " th");
  }

  public static String mahasiskiw() {
    String name = "Mpruy_wik";
    int usia = 100;
    return name + ": " + usia + " th";

  }
  // Param
  public static String siswaw(String nama, int usia) {
    return "\n=== KTP ===\nnama: " + nama + "\nusia: " + usia + "th\n============";
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    
    System.out.print("name: ");
    String newName = input.nextLine();
    System.out.print("age: ");
    int newAge = input.nextInt();
    

    // mahasiskuy();
    // System.out.println(mahasiskiw());
    System.out.println(siswaw(newName, newAge));
  }
}