/* Escreva um programa para ler 5 valores, e, em seguida, mostrar todos os valores lidos juntamente com
o maior, o menor e a média dos valores.

 */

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
int maior= vet[0], menor= vet[0], soma=0;
      for(int i=0; i<5; i++){
       if(vet[i]> maior){
        maior= vet[i];
       }
       if(vet[i]< menor){
        menor= vet[i];
       }
       soma+= vet[i];
    }
    int media= soma/5;
    printf("O maior numero digitado: %d, o menor numero digitado: %d, a media dos valores: %d ", maior, menor, media);
    printf("\n");
    return 0;

}

