
#include <stdio.h>

int main()
{
    float a,b, soma;
    printf("Digite o valor em real e a cotaçao em dolar: ");
    scanf("%f %f", &a, &b);
    soma= a/b;
     printf("O valor do real em dolar eh: %.1f \n", soma);
    
    return 0;
}