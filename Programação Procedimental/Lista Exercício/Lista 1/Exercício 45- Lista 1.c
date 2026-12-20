/* Faça um programa que receba do usuário dois vetores, A e B, com 10 números reais cada. Crie um
novo vetor denominado C calculando C = A - B. Mostre na tela os dados do vetor C. */

#include<stdio.h>

int main(){
	float vet[10], vet1[10];
   
    printf("A- Digite 10 numeros reais: ");
      for(int i=0; i<10; i++){
        scanf("%f", &vet[i]);
    }

    printf("B= Digite 10 numeros reais: ");
    for(int i=0; i<10; i++){
        scanf("%f", &vet1[i]);
    }
    float vetc[10];
    for(int i=0; i<10; i++){
       vetc[i]= vet[i]- vet1[i];
    }
    printf("C- Os novos 10 numeros A subtraídos de B: ");
      for(int i=0; i<10; i++){ 
       printf("%f ",vetc[i]);
    }

    
    return 0;

}

