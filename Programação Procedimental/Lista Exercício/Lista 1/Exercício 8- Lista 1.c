//Leia um número inteiro e imprima o seu antecessor e o seu sucessor
#include <stdio.h>

int main()
{
    int a, b,c;
    printf("Digite um numero: ");
    scanf("%d", &a);
    b= a-1;
    c=a+1;
     printf("Seu antecessor eh: %d e seu sucessor eh: %d \n", b, c);
    
    return 0;
}