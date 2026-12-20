/* 32) Escreva um programa que faça a leitura de vários números inteiros, até que se digite um número
negativo. O programa tem que retornar o maior e o menor número lido. */

#include <stdio.h>

int main()
{
 printf ("Digite varios numeros aleatorios:\n");
int maior=-1, menor=100000, a=0;
 while(1){
         scanf("%d", &a);
        if(a<0){
            break;
        }
        if(a> maior){
    maior= a;
 }
 if(a< menor){
    menor=a;
 }
 }
 printf("O maior numero lido eh %d, o menor numero lido eh %d", maior, menor);
    return 0;
}

