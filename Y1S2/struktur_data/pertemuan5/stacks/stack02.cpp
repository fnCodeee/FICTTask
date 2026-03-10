#include <iostream>
#include <stdio.h>
#include <stdlib.h> // Untuk system("clear")
using namespace std;

#define size 50

struct stack
{
  int elemen[size];
  int top;
};

typedef struct stack STACK;

// Operasi Push
void push(STACK *p, int value)
{
  if (p->top == size - 1)
  {
    cout << "STACK penuh ";
  }
  else
  {
    p->elemen[++p->top] = value;
  }
}

// Operasi Pop
int pop(STACK *p)
{
  if (p->top == -1)
  {
    cout << "STACK kosong";
    return -1;
  }
  else
  {
    return p->elemen[p->top--];
  }
}

// Menampilkan Stack
void display(STACK *p)
{
  int i;
  if (p->top == -1)
  {
    cout << "\n STACK kosong\n";
  }
  else
  {
    cout << "\n Isi STACK adalah : \n";
    for (i = p->top; i >= 0; --i)
    {
      cout << p->elemen[i] << "\n";
    }
  }
}

int main()
{
  STACK s;
  int x, c, i;
  s.top = -1;

  do
  {
    cout << "MENU PILIHAN";
    cout << "\n1: Operasi PUSH\n";
    cout << "2: Operasi POP\n";
    cout << "3: Tampilkan Stack\n";
    cout << "4: Hapus Stack\n";
    cout << "5: Keluar\n";
    cout << "\n\nPilihan anda : ";
    cin >> c;

    switch (c)
    {
    case 1:
      cout << "\nMasukkan Elemen Stack: ";
      cin >> x;
      push(&s, x);
      display(&s);
      break;
    case 2:
      x = pop(&s);
      if (x != -1)
      {
        cout << "\nMenghapus Element = " << x << endl;
      }
      break;
    case 3:
      display(&s);
      break;
    case 4:
      if (s.top == -1)
      {
        cout << "\nSTACK kosong\n";
      }
      else
      {
        cout << "\nSTACK d  ihapus\n";
        // Menghapus Stack dengan mengosongkan elemen
        for (i = s.top; i >= 0; --i)
        {
          cout << "Elemen yang dihapus adalah : " << pop(&s) << endl;
        }
        s.top = -1;
      }
      break;
    }
    getchar(); // Menahan tampilan
  } while (c != 5);

  return 0;
}