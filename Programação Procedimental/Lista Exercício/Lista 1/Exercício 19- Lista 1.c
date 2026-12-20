


/* Faça um programa para ler as dimensões de um terreno (comprimento C e largura L), bem como o
preço do metro do arame, P. Calcule e imprima o custo para cercar o terreno com uma cerca de 5 fios.
*/
#include <stdio.h>
#include <math.h>

int main()
{
    int a,b,c, d;
    
    printf("Digite o valor do comprimento e largura de um terreno, alem do preco do metro do arame: ");
    scanf("%d %d %d", &a, &b, &c);
    d= (2*a + 2*b) * (c*5);
     printf("O custo para cercar o terreno com uma cerca de 5 fios: %d \n", d);
    
    return 0;
}