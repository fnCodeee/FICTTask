public class main {
  public static void main(String[] args) {
    // array
    String[] matkul = {
        "calculus",
        "b indo",
        "gwep",
        "java",
        "algo",
        "basic progaming"
    };

    int[] nilai = {
        70,
        60,
        67,
        55,
        77,
        70
    };

    // Loop
    for (int i = 0; i < matkul.length; i++) {
      System.out.printf("mata kuliah %s mendapatkan nilai: %d \n", matkul[i], nilai[i]);
    }
  }
}