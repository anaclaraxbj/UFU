/*Escreva uma função que calcule a
Sequência de Fibonacci, F, para um
parâmetro n fornecido pelo usuário: */
#include <stdio.h>
int fib(int a){
    if(a==0){
        return 0;
    }
    else if(a==1){
        return 1;
    }
    else if(a>1){
   return fib(a-1) + fib(a-2);
    }
}
int main()
{
    int n;
    printf("Digite um parametro n para calcular a Sequencia de Fibonacci: ");
    
        scanf("%d", &n);
    
    printf("A sequencia de Fibonacci: %d\n", fib(n));
   
    return 0;
}
