#include <iostream>
#include <vector>
#include <string>
using namespace std;

int main()
{
  vector<string> keranjang;
  char reset = 'y';
  int counter = 0;
  int user_selected;
  string selected = "";

  do
  {
    cout << "\nMenu:\n1. Bakso: 10.000\n2. Mie Ayam: 8.000\n3. Seblak: 15.000\n4. Dimsum: 35.000\n";

    cout << "Pilih menu: ";
    cin >> user_selected;

    switch (user_selected)
    {
    case 1:
      selected = "Bakso: 10k";
      keranjang.push_back("Bakso");
      break;
    case 2:
      selected = "Mie ayam: 8k";
      keranjang.push_back("Mie ayam");
      break;
    case 3:
      selected = "Seblak: 15k";
      keranjang.push_back("Seblak");
      break;
    case 4:
      selected = "Dimsum: 35k";
      keranjang.push_back("Dimsum");
      break;
    }

    cout << "\n=== Keranjang: ===\n";
    for (int i = 0; i < keranjang.size(); i++)
    {
      cout << i + 1 << "." << keranjang[i] << endl;
    }

    cout << "\nApakah ulang? (y/n): ";
    cin >> reset;
  } while (reset == 'y');
  return 0;
}