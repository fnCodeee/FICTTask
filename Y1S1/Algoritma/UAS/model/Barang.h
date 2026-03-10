#ifndef BARANG_H
#define BARANG_H
#include <string>
using namespace std;

struct Barang {
   string nama;
   int stok;
   int harga;
};

Barang createBarang(string nama, int stok, int harga);

#endif 
