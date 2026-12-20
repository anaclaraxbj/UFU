/******************************************************************************
 Uma empresa contrata um encanador a R$ 30,00 por dia. Crie um programa que solicite o número de dias
trabalhados pelo encanador e imprima a quantia líquida (com 2 casas decimais) que deverá ser paga,
sabendo-se que são descontados 7.5% para imposto de renda.

*******************************************************************************/
#include <stdio.h>

int main()
{
    int d;
    scanf("%d", &d);
    float imp, tot;
    imp= (30.00 * d) * 0.075;
    tot= (30.00 * d) - imp;
    printf("%.2f", tot);

    return 0;
}