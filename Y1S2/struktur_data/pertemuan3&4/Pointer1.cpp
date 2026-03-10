#include <iostream>
using namespace std;

int main() {
  int x = 25;
  int* ptr1 = &x; //Pointer pertama menunjuk ke x
  int** ptr2 = &ptr1; //Pointer kedua menunjuk ke ptr1
  //Menampilkan nilai x menggunakan pointer ke pointer
  cout << "Nilai x menggunakan pointer ke pointer: " << **ptr2;
  return 0;
}
