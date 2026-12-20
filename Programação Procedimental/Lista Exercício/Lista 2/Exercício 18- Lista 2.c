#include <stdio.h>

int soma(int a){
    int f=0;
for(int i=0; i<=a; i++){
    f+=i;
}
return f;
}
int main()
{
    int c;
    printf("Digite um numero para: ")
    scanf("%d", &c);
    int s= soma(c);
    printf("%d", s);
    return 0;
}
