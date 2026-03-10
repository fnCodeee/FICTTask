#include <iostream>
#include "model/Barang.h"
#include "service/Gudang.h"

using namespace std;

int main()
{
  /* code */
  Barang gudang[100];
  int jumlah = 0;
  int pilihan;

  do
  {
    

    cout << "1. Tambah Barang\n";
    cout << "2. Tampilkan Barang\n";
    cout << "3. Urutkan Harga\n";
    cout << "4. Cari Barang\n";
    cout << "0. Keluar\n";
    cout << "Pilih: ";
    cin >> pilihan;

    if (pilihan == 1)
    {
      string nama;
      int stok, harga;

      cout << "Nama Barang: ";
      cin >> nama;

      cout << "Stok: ";
      cin >> stok;

      cout << "Harga: ";
      cin >> harga;

      gudang[jumlah] = createBarang(nama, stok, harga);
      jumlah++;
    } else if (pilihan == 2) {
      tampilkanBarang(gudang, jumlah);
    } else if (pilihan == 3) {
      urutkanByHarga(gudang, jumlah);
    } else if (pilihan == 4) {
      string cari; 
      cout << "Nama Barang: ";
      cin >> cari;

      int index = cariBarangByNama(gudang, jumlah, cari);
    }
    

  } while (pilihan != 0);
  return 0;
}
