/* ) Crie um programa que leia 5 valores inteiros e, em seguida, mostre na tela os valores lidos na ordem
inversa.
 */

#include<stdio.h>

int main(){
	int vet[5];
    printf("Digite 5 numeros inteiros: ");
    for(int i=0; i<5; i++){
        scanf("%d", &vet[i]);
    }
    printf("\n");
    printf("Os 5 numeros digitados invertidos: ");
      for(int i=4; i!=-1; i--){
        printf("%d ", vet[i]);
    }
    printf("\n");
   
    return 0;

}

