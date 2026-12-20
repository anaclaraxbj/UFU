/******************************************************************************
Faça um programa para verificar se um determinado número inteiro, fornecido pelo usuário, é divisível por
3 ou 5, mas não simultaneamente pelos dois. Se a condição supracitada for atendida, imprima a mensagem
“VERDADEIRO\n”; caso contrário, imprima a mensagem “FALSO\n”.

*******************************************************************************/
#include <stdio.h>

int main()
{
    int a;
    scanf("%d", &a);
    if(a%3==0 &&  a%5!=0  || a%5==0 &&  a%3!=0){
          printf("VERDADEIRO\n");
    }
    else{
        printf("FALSO\n");
    }
    return 0;
}