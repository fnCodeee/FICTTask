#include <iostream>
using namespace std;

struct mahasiswa {
  char nim[10];
  char nama[50];
  char alamat[100];
  float ipk;
};

int main()
{
  mahasiswa mhs;
  cout << "NIM \t\t:";
  cin.getline(mhs.nim, 15);
  
  cout << "Nama \t\t:";
  cin.getline(mhs.nama, 50);
  
  cout << "Alamat \t\t:";
  cin.getline(mhs.alamat, 100);
  
  cout << "Nilai IPK \t\t:";
  cin>>mhs.ipk;
  cout<<endl;

  cout<<"NIM mhs \t\t"<<mhs.nim<<endl;
  cout<<"Nama mhs \t\t"<<mhs.nama<<endl;
  cout<<"Alamat mhs \t\t"<<mhs.alamat<<endl;
  cout<<"Nilai IPK mhs \t\t"<<mhs.ipk<<endl;

  return 0;
}
