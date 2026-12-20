/* Escreva um programa que leia 5 números inteiros e os armazene em um vetor. Imprima o vetor, o
maior elemento e a posição que ele se encontra. */

#include<stdio.h>

int main(){
	int vet[5];
    printf("Digite 5 numeros inteiros: ");
    for(int i=0; i<5; i++){
        scanf("%d", &vet[i]);
    }
    printf("\n");
    printf("Os 5 numeros digitados: ");
      for(int i=0; i<5; i++){
        printf("%d ", vet[i]);
    }
    printf("\n");
    int pos;
    int temp= vet[0];
      for(int i=0; i<5; i++){
        if(vet[i]> temp){
            temp= vet[i];
            pos= i;
        }
    }
           printf("O maior numero eh o: %d e a posicao eh a: %d\n", temp, pos+1);
    return 0;

}

