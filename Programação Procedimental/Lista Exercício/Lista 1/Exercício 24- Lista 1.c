/******************************************************************************

Faça um programa que receba um número inteiro e verifique se este número é par ou ímpar.


*******************************************************************************/
#include <stdio.h>

int main()
{
   printf ("Digite um numero inteiro: ");
   int a;
   scanf ("%d", &a);
   if (a%2==0){
          printf ("Eh um numero par! ");

   }
   else{
          printf ("Eh um numero impar");

   }
    return 0;
}
