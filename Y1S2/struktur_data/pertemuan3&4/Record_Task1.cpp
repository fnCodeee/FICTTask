#include <iostream>
using namespace std;

struct pegawai
{
  string nama;
  int nik;
  int gaji;
  int usia;
};

int main()
{
  pegawai peg1;
  peg1.nama = "Surya hermawan";
  peg1.gaji = 5000000;
  peg1.nik = 5004;
  peg1.usia = 23;

  cout << "Nama Pegawai: " << peg1.nama<< endl;
  cout << "Nomor Induk Pegawai: " << peg1.nik<< endl;
  cout << "Gaji pokok: " << peg1.gaji<< endl;
  cout << "Usia: " << peg1.usia<< endl;
  return 0;
}
