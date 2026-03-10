#include <iostream>
using namespace std;

int main() {
    int total, potongan, bayar;
    char ulang;

    do {
        cout << "PEROGRAM MENGHITUNG PENJUALAN :" << endl;
        cout << endl;

        cout << "MASUKKAN TOTAL PEMBELIAN : Rp ";
        cin >> total;

        // Menentukan potongan
        if (total >= 1000 && total <= 5000) {
            potongan = 500;
        } else if (total >= 5001 && total <= 10000) {
            potongan = 1000;
        } else if (total >= 10001 && total <= 20000) {
            potongan = 2500;
        } else if (total >= 20001 && total <= 30000) {
            potongan = 5000;
        } else {
            potongan = 0;
        }

        bayar = total - potongan;

        cout << endl;
        cout << "TOTAL PEMBELIAN  : Rp " << total << endl;
        cout << "BESAR POTONGAN   : Rp " << potongan << ".00" << endl;
        cout << "-----------------------------" << endl;
        cout << "JUMLAH BAYAR     : Rp " << bayar << ".00" << endl;
        cout << endl;

        cout << "APAKAH ANDA AKAN MELAKUKAN TRANSAKSI KEMBALI [Y/T] ? : ";
        cin >> ulang;

    } while (ulang == 'Y' || ulang == 'y');

    return 0;
}

