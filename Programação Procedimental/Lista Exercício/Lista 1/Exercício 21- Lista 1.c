/******************************************************************************

21) Leia um número real. Se o número lido for positivo, imprima a raiz quadrada; se for negativo, imprima o
número ao quadrado.
*******************************************************************************/
#include <stdio.h>
#include <math.h>

int main()
{
    int a, c;
    scanf ("%d", &a);
    if(a>=0){
        c= sqrt(a);
        printf("%d", c);
    }
    else{
        c= a*a;
        printf("%d", c);
    }

    return 0;
}
