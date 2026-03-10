#include <iostream>
#define ARRAY_SIZE 5
using namespace std;

struct NILAI_MAHASISWA
{
  float tugas;
  float quis;
  float uts;
  float uas;
  float nilaiAkhir;
};

int main(int argc, char const *argv[])
{
  NILAI_MAHASISWA mahasiswa;
  string arr[ARRAY_SIZE] = {"tugas", "quis", "uts", "uas", "nilai akhir"};

  cout << "Masukan nilai tugas: "<< "(0-100): ";
  cin >> mahasiswa.tugas;
  
  cout << "Masukan nilai quis: "<< "(0-100): ";
  cin >> mahasiswa.quis;

  cout << "Masukan nilai uts: "<< "(0-100): ";
  cin >> mahasiswa.uts;

  cout << "Masukan nilai uas: "<< "(0-100): ";
  cin >> mahasiswa.uas;
  
  cout << "Masukan nilai nilai akhir: "<< "(0-100): ";
  cin >> mahasiswa.nilaiAkhir;

  // Lanjutann...
  return 0;
}
