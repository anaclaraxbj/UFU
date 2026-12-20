
//Leia um número inteiro e imprima a soma do sucessor de seu triplo com o antecessor de seu dobro.
#include <stdio.h>

int main()
{
    int a, b,c;
    printf("Digite um numero: ");
    scanf("%d", &a);
    b= (a*3)+1;
    c=(a*2)-1;
     printf("Sua soma do sucessor de seu triplo com o antecessor de seu dobr0 eh: %d \n", b + c);
    
    return 0;
}