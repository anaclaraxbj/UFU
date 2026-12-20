/* Escreva um programa C que crie um vetor
de 5 inteiros, uma função que calcule a
soma de seus elementos e outra função
que imprima o vetor. */
#include <stdio.h>

int soma(int *a[5]){
    int f=0;
for(int i=0; i<5; i++){
    f+=a[i];
}
return f;
}
int main()
{
    int c[5];
    int s;
    for(int i=0; i<5; i++){
            scanf("%d", &c[i]);
    }
     s= soma(c, 5);
    printf("%d", s);
    return 0;
}
