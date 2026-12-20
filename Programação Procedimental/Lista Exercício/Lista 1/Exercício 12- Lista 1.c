

//Faça um programa que leia o valor de um produto e imprima esse valor com um desconto de 15%
#include <stdio.h>
#include <math.h>

int main()
{
    float a, b;
    printf("O valor de um produto: ");
    scanf("%f", &a);
   b= a*0.15;
     printf("O desconto de 15 eh: %f \n", a-b);
    
    return 0;
}