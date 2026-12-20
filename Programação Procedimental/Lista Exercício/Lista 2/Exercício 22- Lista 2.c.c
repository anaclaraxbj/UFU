#include <stdio.h>

int soma(int a){
    if(a==0){
        return 0;
    }
    else{
return a + soma(a-1);
}
}
int main()
{
    int c;
    printf("Digite um numero n para somar de 1 ate o n: \n");
    scanf("%d", &c);
    int s= soma(c);
    printf("%d", s);
    return 0;
}

