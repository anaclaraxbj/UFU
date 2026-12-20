
/*Uma empresa contrata um encanador a R$ 30,00 por dia. Crie um programa que solicite o número de
dias trabalhados pelo encanador e imprima a quantia líquida que deverá ser paga, sabendo-se que são
descontados 7.5% para imposto de renda*/
#include <stdio.h>
#include <math.h>

int main()
{
    float a,b,c;
    printf("Dias trabalhados pelo encanador: ");
    scanf("%f", &a);
   b= (a*30);
   c= b * 0.075;
     printf("A quantia liq. paga eh: %f \n", b-c);
    
    return 0;
}