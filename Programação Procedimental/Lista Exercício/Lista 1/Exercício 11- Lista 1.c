

//) Escreva um programa C que leia os catetos de um triângulo retângulo e calcule sua hipotenusa.
#include <stdio.h>
#include <math.h>

int main()
{
    float c1, c2, soma;
    printf("Digite os catetos de um triangulo retangulo: ");
    scanf("%f %f", &c1, &c2);
    soma= sqrt((c1 *c1) + (c2*c2));
     printf("A hipotenusa do triangulo: %f \n", soma);
    
    return 0;
}