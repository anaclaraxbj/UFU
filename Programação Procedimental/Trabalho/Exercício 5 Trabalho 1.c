/******************************************************************************
Escreva um programa que leia o tamanho de um vetor e, em seguida, seus elementos, um de cada vez.
Usando um laço, imprima o vetor ao contrário, com um espaço após cada elemento.

*******************************************************************************/
#include <stdio.h>

int main()
{
   int i;
   scanf("%d", &i);
   int vetor[i];
   for(int j=0; j<i; j++){
       scanf("%d", &vetor[j]);
   }
   int cont= i;
   for(int j=0; j<i; j++){
       cont--;
       printf("%d ", vetor[cont]);
   }
    return 0;
}