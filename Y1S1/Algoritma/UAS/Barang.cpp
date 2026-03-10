#include "model/Barang.h"

Barang createBarang(string nama, int stok, int harga) {
  Barang b;
  b.nama = nama;
  b.stok = stok;
  b.harga = harga;
  return b;
};