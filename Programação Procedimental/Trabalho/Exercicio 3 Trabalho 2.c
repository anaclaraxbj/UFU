#include<stdio.h>
#include<math.h>
#include<stdlib.h>

/*Fazendo uso da função malloc(), crie um programa em Linguagem C que implemente um vetor de tamanho dinâmico
N, dado pelo usuário, para receber as notas dos alunos de uma turma, todas lidas em sequência a partir do teclado.
Repasse esse vetor para uma função media(), conforme protótipo abaixo, que calcule o valor médio das notas e
retorne o resultado para o programa principal, que deve então imprimí-lo na tela com 1 casa decimal de precisão.
float media(float *notas, int tamanho);
Exemplo 1:
3 9.5 7.0 6.0
7.5
Legenda: entrada saída
Exemplo 2:
4 8.4 3.6 7.1 8.9
7.0
*/

float media(float *a, float b){
    float soma=0;
    for(int i=0; i<b; i++){
        soma+=a[i];
    }
    return soma/b;
}

int main() {
    int n;
    scanf("%d", &n);
    float *ptr;
    ptr=(float *) malloc(n*sizeof(float));

    if(ptr==NULL){
        printf("Erro: memoria insuficiente\n");
    }
    
    for(int i=0; i<n; i++){
        scanf("%f", &ptr[i]);
    }

    float resultado;
    resultado= media(ptr, n);
    printf("%.1f", resultado);
        free(ptr);
    return 0;
}