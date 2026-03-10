    public class cekangka {
        public static void main(String[] args) {
            int angka = 7;
            
            System.out.println("=== CEK ANGKA ===");
            System.out.println("Angka: " + angka);
            System.out.println();
            
            // Cek genap/ganjil
            if (angka % 2 == 0) {
                System.out.println("Jenis : GENAP");
            } else {
                System.out.println("Jenis : GANJIL");
            }
        }
    }