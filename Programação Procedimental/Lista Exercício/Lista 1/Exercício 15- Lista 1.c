

/*Receba a altura do degrau de uma escada e a altura que se deseja subir. Calcule e imprima quantos
degraus são necessários para subir a escada toda.*/
#include <stdio.h>
#include <math.h>

int main()
{
    int a,b,c;
    printf("Altura do degrau de uma escada e a altura que se deseja subir: ");
    scanf("%d %d", &a, &b);
    c= a/b;
     printf("Os degraus que serao necessarios para subir a escada: %d \n", c);
    
    return 0;
}