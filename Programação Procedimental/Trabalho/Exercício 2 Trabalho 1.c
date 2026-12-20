/******************************************************************************
 Faça um programa para ler as dimensões de um terreno (comprimento C e largura L), bem como o preço do
metro do arame, P. Calcule e imprima o custo para cercar o terreno com uma cerca de 5 fios.

*******************************************************************************/
#include <stdio.h>

int main()
{
    float c, l, p;
    scanf("%f %f %f", &c, &l, &p);
    float custo;
    custo= ((c+c+l+l)*5) * p;
    printf("%.2f", custo);

    return 0;
}