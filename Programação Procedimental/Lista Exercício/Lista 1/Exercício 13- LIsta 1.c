
//Leia o salário de um funcionário, calcule e imprima o valor do novo salário sabendo que ele recebeu
//um aumento de 25%.
#include <stdio.h>
#include <math.h>

int main()
{
    float a, b;
    printf("O salario de um funcionario: ");
    scanf("%f", &a);
   b= a*0.25;
     printf("O aumento de 25 eh: %f \n", a+b);
    
    return 0;
}