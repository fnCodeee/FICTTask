#include <iostream>
#include "model/Barang.h"

using namespace std;

void tampilkanBarang(Barang data[], int jumlah)
{
  cout << "No | Nama | Stok | Harga\n";
  for (int i = 0; i < jumlah; i++)
  {
    cout << i + 1 << " | ";
    cout << data[i].nama << " | "
         << data[i].stok << " | "
         << data[i].harga << endl;
  }
}

void urutkanByHarga(Barang data[], int jumlah)
{
  for (int i = 0; i < jumlah - 1; i++)
  {
    /* code */
    for (int j = 0; j < jumlah - i - 1; j++)
    {
      if (data[j].harga > data[j + 1].harga)
      {
        Barang temp = data[j];
        data[j] = data[j + 1];
        data[j + 1] = temp;
      }
    }
  }
}

int cariBarangByNama(Barang data[], int jumlah, string nama)
{
  for (int i = 0; i < jumlah; i++)
  {
    if (data[i].nama == nama)
    {
      return i;
    }
  }
  return -1;
}