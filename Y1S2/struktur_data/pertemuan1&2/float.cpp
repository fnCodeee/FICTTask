#include <iostream>
using namespace std;

int main()
{
  int i, n;
  float total_nilai;
  float rata_rata;
  float nilai_test[100];
  char ulang = 'y';
  while (ulang == 'y' | ulang == 'Y')
  {
    puts("PROGRAM HITUNG NILAI RATA RATA");
    puts("==============================");
    total_nilai = 0;
    printf("Masukan banyaknya data: ");
    scanf("%d", &n);
    for (i = 0; i < n; i++)
    {
      printf("NILAI TEST KE-%d: ", i + 1);
      scanf("%f", &nilai_test[i]);
      total_nilai = total_nilai + nilai_test[i];
    }
    rata_rata = total_nilai / n;
    printf("\n\n===OUTPUT===\n\n");
    for (int u = 0; u < n; u++)
    {
      printf("nilai ke %d = %.2f\n", u + 1, nilai_test[u]);
    }
    printf("TOTAL NILAI = %.2f\n", total_nilai);
    printf("RATA RATA = %.2f\n", rata_rata);

    printf("ulangi? (y/n): ");
    scanf("%s", &ulang);
  }

  return 0;
}
