#include <iostream>
#define MAX 3
using namespace std;

int main()
{

  // Soal 1
  cout << "=== Soal 1 ===" << endl;
  int a = 10;
  int *ptr;
  ptr = &a;

  // Menampilkan
  // Nilai variable
  cout << "Nilai variable: " << a << endl;
  // Alamat variable
  cout << "Alamat Variable: " << &a << endl;

  // Nilai pointer : this_pointer
  cout << "Nilai Pointer: " <<  ptr << endl;

  // Nilai yang di tunjuk pointer : *a
  cout << "Nilai yang di tunjuk pointer: " << *ptr << endl;
}

int main() {
  // Soal Ke 2
  cout << "=== Soal 2 ===" << endl;
  int b;
  int *pointer;
  cout << "Masukan nilai: ";
  cin >> b;
  *pointer = b * 2;
  cout << "Hasil: " << *pointer << endl;

  return 0;
}
