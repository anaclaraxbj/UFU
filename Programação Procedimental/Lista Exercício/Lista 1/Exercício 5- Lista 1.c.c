
#include <stdio.h>

int main()
{
    float a,b, soma;
    printf("Digite a velocidade em m/s: ");
    scanf("%f", &a);
    soma= a*3.6;
     printf("A velocidade em km/h eh: %.1f \n", soma);
    
    return 0;
}