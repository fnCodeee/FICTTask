public class latihan {
  public static void main(String[] args) {
    char[][] kursi = {
      //  0    1    2    3    4 //
      {  'o', 'o', 'x', 'o', 'x' },   // 0
      {  'x', 'o', 'o', 'x', 'o' },   // 1
      {  'o', 'x', 'o', 'o', 'o' },   // 2
      {  'o', 'o', 'o', 'x', 'o' },   // 3
    };

    // array tugas:
    System.out.print(kursi[0][2]);
    System.out.print(kursi[0][4]);
    System.out.print(kursi[1][0]);
    System.out.print(kursi[1][3]);
    System.out.print(kursi[2][1]);
    System.out.print(kursi[3][3]+"\n");
  }
}
