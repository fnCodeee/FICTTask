  #include <iostream>
  #include <string>
  using namespace std;

  int main() {
      int umur;
      float tinggi;
      double berat;
      char grade;
      string nama;
      bool active;

      cout << "Masukkan Nama: ";
      getline(cin, nama); // pakai getline biar bisa baca spasi

      cout << "Masukkan Umur: ";
      cin >> umur;

      cout << "Masukkan Tinggi (cm): ";
      cin >> tinggi;

      cout << "Masukkan Berat (kg): ";
      cin >> berat;

      cout << "Masukkan Grade (A/B/C...): ";
      cin >> grade;

      cout << "Status Aktif? (1 = Ya, 0 = Tidak): ";
      cin >> active;

      cout << "\n------------------" << endl;
      cout << "Nama   : " << nama << endl;
      cout << "Umur   : " << umur << " tahun" << endl;
      cout << "Tinggi : " << tinggi << " cm" << endl;
      cout << "Berat  : " << berat << " kg" << endl;
      cout << "Grade  : " << grade << endl;
      cout << "Status : " << (active ? "Aktif" : "Nonaktif") << endl;
      cout << "------------------" << endl;

      return 0;
  }
