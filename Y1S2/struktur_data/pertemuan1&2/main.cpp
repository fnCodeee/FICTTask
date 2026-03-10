#include <iostream>
using namespace std;
#define MAX 5

int main(int argc, char const *argv[])
{
  float Var1;
  double Var2;

  Var1 = 16.123456789123456789;
  Var2 = 16.123456789123456789;

  printf("Var1 : %19.16f\n", Var1);
  printf("Var2 : %19.16f\n", Var2);

  cout << "\nPOINTER MATERI\n\n";
  int a = 10;
  int *ptr = &a;
  cout << *ptr << endl;

  cout << "\n=== POINTER MATERI  | Contoh Pointer all: Deference & Reference ===\n"
       << endl;
  int x, y;
  int *px;
  x = 89;
  y = x;

  px = &x;
  cout << "Nilai x = " << x << endl;
  cout << "Nilai y = " << y << endl;
  cout << "Alamat x = " << &x << endl;
  cout << "Alamat px =" << px << endl;
  cout << "Nilai px = " << *px << endl;

  x = 108;
  cout << "\nNilai x = " << x << endl;
  cout << "Nilai y = " << y << endl;
  cout << "Alamat x = " << &x << endl;
  cout << "Alamat px =" << px << endl;
  cout << "Nilai px = " << *px << endl;

  *px = 123;
  cout << "\nNilai x = " << x << endl;
  cout << "Nilai y = " << y << endl;
  cout << "Alamat x = " << &x << endl;
  cout << "Alamat px =" << px << endl;
  cout << "Nilai px = " << *px << endl;

  cout << "\n=== POINTER MATERI  | Contoh Reference ===\n"
       << endl;

  int a_example = 5;
  int *b_example;
  b_example = &a_example;

  cout << "Nilai variable a_example adalah = " << a_example << endl;
  cout << "Alamat variable a_example adalah = " << &a_example << endl;
  cout << "isi dari variable b_example adalah = " << b_example << endl;
  cout << "Nilai yang tertampung dalam variable b_example adalah = " << *b_example << endl;

  cout << "\n=== POINTER MATERI  | Contoh Deference ===\n"
       << endl;

  int a_example_deference = 5;

  cout << "Alamat variable a_example_deference adalah = " << &a_example_deference << endl; // Deference (&var)
  cout << "Nilai variable a_example_deference adalah = " << a_example_deference << "\n"
       << endl;

  cout << "\n=== POINTER MATERI  | Contoh Pointer-to-pointer ===\n"
       << endl;

  int x_ptp;
  int *px_ptp;
  int **ppx_ptp;

  x_ptp = 175;
  px_ptp = &x_ptp;
  ppx_ptp = &px_ptp;

  cout << "Nilai x = " << x_ptp << endl;
  cout << "Nilai px = " << *px_ptp << endl;
  cout << "Nilai ppx = " << **ppx_ptp << endl;

  cout << "\n=== POINTER MATERI  | Contoh Pointer pada Array ===\n"
       << endl;

  int arr[MAX];
  int *pa;
  pa = arr; // atau pa = &arr[0];

  for (int i = 0; i < MAX; i++)
  {
    cout << "Masukan Nilai " << i + 1 << ". ";
    cin >> arr[i];
  }
  cout << endl;

  for (int i = 0; i < MAX; i++)
  {
    cout << "Nilai a[" << i << "] = " << *pa << endl;
    pa++;
  }

  cout << "\n=== POINTER MATERI  | Contoh Pointer pada String ===\n"
       << endl;
  char nama[] = "Wiwowo dodo";
  char *pNama = nama;
  cout << "Nama = " << nama << endl;
  cout << "pNama = " << pNama << endl;

  pNama += 2; // Index dari huruf
  cout << "\nSetelah pNama += : " << endl;
  cout << "Nama = " << nama << endl;
  cout << "pNama = " << pNama << endl;
  // Batas Suci
  return 0;
}
