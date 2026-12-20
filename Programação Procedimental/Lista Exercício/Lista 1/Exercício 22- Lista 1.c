/******************************************************************************

Determine se um determinado ano lido é bissexto. Um ano é bissexto se for divisível por 400, ou se for
divisível por 4 e não for divisível por 100. Por exemplo: 1988, 1992, 1996.

*******************************************************************************/
#include <stdio.h>

int main()
{
    printf("Digite um ano: ");
    int a;
    scanf("%d", &a);
    if(a%400==0 || a%4==0 && a%100!=0){
        printf("Eh um ano bissexto");
        
    }
    else{
        printf ("Nao eh um ano bissexto!");
    }

    return 0;
}
