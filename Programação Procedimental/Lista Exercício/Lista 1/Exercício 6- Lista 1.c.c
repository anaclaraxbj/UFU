
#include <stdio.h>

int main()
{
    int a, b,c, d, media;
    printf("Digite as suas 4 notas: ");
    scanf("%d %d %d %d", &a, &b, &c, &d);
    media= (a+b+c+d)/4;
     printf("Sua media eh: %d  \n", media);
    
    return 0;
}