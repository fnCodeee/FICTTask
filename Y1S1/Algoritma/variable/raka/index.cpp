#include <iostream> 
   #include <string>
   using namespace std;
   
   int main(){
   	int usia;
   	string nama;
   	
   	cout << "Masukan Nama Anda: " ;
   	getline(cin, nama);
   	
   	cout<<"Masukan Usia Anda: " ;
   	if(!( cin >> usia)){
   		cerr << "Input Usia Tidak Valid" << endl;
   		return 1;
	}
	cout << "\n---------------------------" << endl;
	cout << "Halo! " << nama << "!" << endl;
	cout << "Ternyata Kamu Berumur " << usia << "thn" << endl;
	cout << "\n---------------------------" << endl;
	
	return 0;
   }