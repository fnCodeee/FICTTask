#ifndef GUDANG_H
#define GUDANG_H
#include "../model/Barang.h"

void tampilkanBarang(Barang data[], int jumlah);
void urutkanByHarga(Barang data[], int jumlah);
int cariBarangByNama(Barang data[], int jumlah, string nama);

#endif //GUDANG_H
