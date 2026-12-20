

/*Leia um valor inteiro em segundos e imprima-o em horas, minutos e segundos..*/
#include <stdio.h>
#include <math.h>

int main()
{
    int a,b,c,d,e;
    printf("DIgite os segundos: ");
    scanf("%d", &a);
    b= a/3600;
    c= a%3600;
    d= c/60;
    e= c%60;
   
     printf("Horas: %d, Minutos: %d, Segundos %d \n",b, d, e);
    
    return 0;
}