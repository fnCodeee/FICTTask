#include <iostream>
#include <stdio.h>
#include <stdlib.h>
#define MAX 5
using namespace std;

void push(int stack[], int *top, int value);
void pop(int stack[], int *top, int *value);

int main()
{
  int stack[MAX];
  int top = -1;
  int n, value;
  do
  {

    do
    {
      cout << "Nasukan nilai yang akan di push :" << endl;
      cin >> value;
      push(stack, &top, value);
      cout << "Tekan 1 untuk melanjutkan push, 2 untuk Pop" << endl;
      cin >> n;
    } while (n == 1);
    cout << "Tekan 2 untuk melakukan pop" << endl;
    cin >> n;
    while (n == 2)
    {
      pop(stack, &top, &value);
      cout << "Nilai yang di pop :" << value << endl;
      cout << "Tekan 2 untuk pop sebuah elemen, 1 untuk push" << endl;
      cin >> n;
    }
    cout << endl;
    cout << "Tekan 1 unutk melanjutkan: " << endl;
    cin >> n;
  } while (n == 1);
}

void push(int stack[], int *top, int value)
{
  if (*top < MAX)
  {
    *top = *top + 1;
    stack[*top] = value;
  }
  else
  {
    cout << "Stack penuh, push nilai tidak dapat dilakukan" << endl;
    exit(0);
  }
}

void pop(int stack[], int *top, int *value)
{
  if (*top >= 0)
  {
    *value = stack[*top];
    *top = *top - 1;
  }
  else
  {
    cout << "stack kosong, pop tidak dapat dilakukukan!" << endl;
    exit(0);
  }
}