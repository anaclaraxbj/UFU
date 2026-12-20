/* 33) Faça um programa que leia 10 inteiros e imprima sua média */

#include <stdio.h>

int main()
{
 printf ("Digite 10 numeros inteiros:\n");
 int a, media=0;
 for(int i=0;i<10; i++){
         scanf("%d", &a);
         media= a+ media;
 }
 media= media/10;
 printf("A media dos 10 int eh: %d", media);
    return 0;
}

