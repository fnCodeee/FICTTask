#include <iostream>
#include <vector>
#include <string>
using namespace std;

int main()
{
  vector<string> bahanBangunan; // Array

  // variable
  string bahan;
  char ulang = 'y';
  float harga;

  do
  {
    // input user:
    cout << "input bahan bangunan: ";
    cin >> bahan;

    bahanBangunan.push_back(bahan);

    cout << "daftar bahan bangunan: " << endl;
    for (int i = 0; i < bahanBangunan.size(); i++)
    {
      cout << bahanBangunan[i] << endl;
    }

    // mau input lagi atau ga ?
    cout << "mau input lagi ga? (y/n): ";
    cin >> ulang;
    
  } while (ulang == 'y');
  
  cout << "hasil bahan bangunan : \n";
  for (int i = 0; i < bahanBangunan.size(); i++){
    cout  << i+1 <<"."<< bahanBangunan[i] << endl;
  }
  return 0;
}