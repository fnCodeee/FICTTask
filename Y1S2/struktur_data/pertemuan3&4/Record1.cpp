#include <iostream>
using namespace std;

struct siswa {
	int no_induk;
    string nama;
    float nilai;
};

int main() {
	siswa budi, tono, yanto;
    
    budi.no_induk = 1123;
    budi.nama = "Budi haryanto";
    budi.nilai = 75.5;
    
    tono.no_induk = 1124;
    tono.nama = "Tono haryanti";
    tono.nilai = 89.9;

    // initializer List struct declaration
    
    yanto = {1, "yanto hermawan", 80.2};
    
    cout << yanto.nama << " mendapatkan nilai: " << yanto.nilai<<endl;
    cout << budi.nama << " mendapatkan nilai: " << budi.nilai<<endl;
    cout << tono.nama << " mendapatkan nilai: " << tono.nilai<<endl;
    
  return 0;
}
