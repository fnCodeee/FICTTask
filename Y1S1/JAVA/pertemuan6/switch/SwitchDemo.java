import java.util.Scanner;

public class SwitchDemo{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int check;

       int day = 1;
       System.out.println("\n");
       switch(day) {
        case 1 :
            System.out.println("Ahad");
            // break;
        case 2 :
            System.out.println("Senin");
            // break;
        case 3 :
            System.out.println("Selasa");
            // break;
        case 4 :
            System.out.println("Rabu");
            // break;
        case 5 :
            System.out.println("Kamis");
            // break;
        case 6 :
            System.out.println("Jumat");
            // break;
        case 7 :
            System.out.println("Sabtu");
            // break;
        default:
            System.out.println("Nothing be to JET 2 Holly DAYYYYYYYY!");
       }
       System.out.println("\n");
    }
}

