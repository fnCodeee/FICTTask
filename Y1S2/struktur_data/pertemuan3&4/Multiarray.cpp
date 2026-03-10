#include <iostream>
#define COUNT 2
using namespace std;

int main()
{
  char confirTimpa;
  // matrix array:
  int C[2][2];
  int A[2][2] = {
      {23, 21},
      {12, 33}};

  int B[2][2] = {
      {2, 0},
      {7, 3}};

  printf("=== MATRIX UNITE ===\n\n");

  for (int i = 0; i < COUNT; i++)
  {
    for (int j = 0; j < COUNT; j++)
    {
      printf("A[%d][%d] = ", i, j);
      cout << A[i][j] << endl;
    }
  }
  cout << endl;
  for (int i = 0; i < COUNT; i++)
  {
    for (int j = 0; j < COUNT; j++)
    {
      printf("B[%d][%d] = ", i, j);
      cout << B[i][j] << endl;
    }
  }
  
  cout << endl;
  cout << "apakah ingin timpa nilai ? (y/n):";
  cin >> confirTimpa;
  // timpa nilai matrix
  if (confirTimpa == 'y')
  {
    for (int i = 0; i < COUNT; i++)
    {
      for (int j = 0; j < COUNT; j++)
      {
        printf("masukan nilai: A[%d][%d] :", i, j);
        cin >> A[i][j];
      }
    }

    for (int i = 0; i < COUNT; i++)
    {
      for (int j = 0; j < COUNT; j++)
      {
        printf("masukan nilai: B[%d][%d] :", i, j);
        cin >> B[i][j];
      }
    }

    for (int i = 0; i < COUNT; i++)
    {
      for (int j = 0; j < COUNT; j++)
      {
        cout << "A = " << "[" << A[i][j] << "]" << endl;
      }
    }

    for (int i = 0; i < COUNT; i++)
    {
      for (int j = 0; j < COUNT; j++)
      {
        cout << "B = " << "[" << B[i][j] << "]" << endl;
      }
    }
  }

  // luat
  cout << "\nhasil: " << endl;
  for (int i = 0; i < COUNT; i++)
  {
    for (int j = 0; j < COUNT; j++)
    {
      printf("nilai dari C[%d][%d] = ", i, j);
      cout << A[i][j] * B[i][j] << endl;
    }
  }
  return 0;
}
