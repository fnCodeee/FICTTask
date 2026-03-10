#include <iostream>
#include <thread>
#include <chrono>
#include <string>
using namespace std;

int main() {
  string username, password;

  string correctUser = "faizatha";
  string correctPass = "123456789";

  cout << "\n-----------------------------------\n" << endl;
  cout << "=== PLEASE AUTH BENTAR ===" << endl;
  
  cout << "username: ";
  cin >> username;

  cout << "password: ";
  cin >> password;

  if (username == correctUser && password == correctPass) {
    cout << "Login Successfuly!" << endl;
    std::this_thread::sleep_for(0.3s);
    cout << "Generate token . . . " << endl;
    std::this_thread::sleep_for(1s);
    cout << "Token session: 3f2a9c0b7d4e1f8a0c5b2d4e" << endl;
    
  } else {
    cout << "Incorect username or password" << endl;
  }
  cout << "\n-----------------------------------\n" << endl;
}