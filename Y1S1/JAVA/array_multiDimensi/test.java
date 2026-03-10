public class test {
    public static void main(String[] args) {
        // Nama siswa
        String[] namaSiswa = { "Raka", "Faiz", "Raisa", "Sukidi" };

        // Nilai siswa (masing-masing 3 nilai)
        int[][] nilai = {
                { 80, 90, 70 }, // Raka
                { 85, 88, 92 }, // Faiz
                { 75, 95, 85 }  // Raisa
        };

        // Tentukan batas aman loop
        int jumlahSiswaYangAda = Math.min(namaSiswa.length, nilai.length);

        // Loop setiap siswa yang punya data nilai
        for (int i = 0; i < jumlahSiswaYangAda; i++) {
            int total = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                total += nilai[i][j];
            }

            double rataRata = (double) total / nilai[i].length;

            System.out.println("Nama Siswa : " + namaSiswa[i]);
            System.out.println("  Total Nilai : " + total);
            System.out.println("  Rata-rata   : " + rataRata);
            System.out.println();
        }

        // Cek kalau ada siswa tanpa nilai
        if (namaSiswa.length > nilai.length) {
            System.out.println("⚠️ Siswa tanpa data nilai:");
            for (int i = nilai.length; i < namaSiswa.length; i++) {
                System.out.println("  - " + namaSiswa[i]);
            }
        }
    }
}
