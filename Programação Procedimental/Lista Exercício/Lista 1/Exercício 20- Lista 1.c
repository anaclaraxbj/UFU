


/*  Implemente um programa em C que calcule o ano de nascimento de uma pessoa a partir de sua idade
e do ano atual.
*/
#include <stdio.h>
#include <math.h>

int main()
{
    int a,b, c;
    
    printf("Digite sua idade e o ano atual: ");
    scanf("%d %d", &a, &b);
  c= b - a;
     printf("Seu ano de nascimento eh: %d \n", c);
    
    return 0;
}