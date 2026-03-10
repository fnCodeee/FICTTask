#include <iostream>
using namespace std;

int main() {
    int skor = 0;
    string jawaban;

    cout << "<== Mini Quiz by Devi Fajarena ==>\n";
    cout << "1. Bahasa pemograman C++ dikembangkan oleh siapa? (Bjarne Stroustrup / Dennis Ritchie): ";
    cin >> jawaban;
    
    if (jawaban == "Bjarne" || jawaban == "bjarne" || jawaban == "Bjarne Stroustrup" || jawaban == "bjarne stroustrup") {
        cout << "Benar!\n";
        skor++;
    } else {
        cout << "Salah!\n";
    }

    // Pertanyaan 2
    cout << "\n2. Operator penjumlahan di C++ adalah? (+ / -): ";
    cin >> jawaban;
    if (jawaban == "+") {
        cout << "Benar!\n";
        skor++;
    } else {
        cout << "Salah!\n";
    }

    // Pertanyaan 3
    cout << "\n3. Looping untuk jumlah iterasi pasti disebut? (for / while): ";
    cin >> jawaban;
    if (jawaban == "for") {
        cout << "Benar!\n";
        skor++;
    } else {
        cout << "Salah!\n";
    }

    cout << "\n4. Laravel biasa di gunakan untuk bagian apa? (frontend / backend): ";
    cin >> jawaban;
    if (jawaban == "backend" || jawaban == "Backend" || jawaban == "BACKEND") {
        cout << "Benar!\n";
        skor++;
    } else {
        cout << "Salah!\n";
    }

    cout << "\n5. ReactJS termasuk librari dari: ( js / php )";
    cin >> jawaban;
    if (jawaban == "js") {
        cout << "Benar!\n";
        skor++;
    } else {
        cout << "Salah!\n";
    }

    cout << "\nSkor kamu: " << skor << " dari 5" << endl;

    if (skor == 5) cout << "Perfect!! kamu pintar.\n";
    else if (skor >= 3) cout << "Lumayan, tapi bisa lebih baik!\n";
    else cout << "Belajar lagi ya :)\n";

    return 0;
}
