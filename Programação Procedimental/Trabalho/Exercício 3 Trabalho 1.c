/******************************************************************************
Leia um valor inteiro em segundos e imprima-o em horas, minutos e segundos.
*******************************************************************************/
#include <stdio.h>

int main()
{
    int seg;
    scanf("%d", &seg);
    int h,rh, m, s;
    rh= seg/60;
    h= rh/60;
    m= rh%60;
    s= seg%60;
    printf("%d %d %d", h, m, s);

    return 0;
}