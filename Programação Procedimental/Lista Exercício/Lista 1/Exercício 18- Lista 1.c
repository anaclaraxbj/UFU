

/* Leia o valor de um ângulo em graus e apresente-o convertido em radianos. A fórmula de conversão é:
R = G * π/180, sendo G o ângulo em graus, R o valor em radianos e π = 3.14.
*/
#include <stdio.h>
#include <math.h>

int main()
{
    float a,b;
    const float pi=3.14;
    printf("De um angulo em graus: ");
    scanf("%f", &a);
    b= a* pi/180;
   
     printf("O valor em radianos eh: %.2f \n", b);
    
    return 0;
}