/*Escreva uma função que receba 2
argumentos e troque seus valores. */
#include <stdio.h>

int troca(int *a, int t){
    int temp;
    temp= a[0];
    a[0]= a[1];
    a[1]= temp;
    for(int i=0; i<2; i++){
        printf("%d ", a[i]);
    }
}
int main()
{
    int c[2];
    printf("Digite 2 argumentos: ");
    for(int i=0; i<2; i++){
        scanf("%d", &c[i]);
    }
    printf("Seus valores trocados sao: ");
    troca(c,2);
    return 0;
}
