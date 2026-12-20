/* ) Declare um vetor de 100 posições. Aos elementos de índice par, atribua o valor 0. Aos elementos de
índice ímpar, atribua o valor 1. Imprima o vetor resultante. */

#include<stdio.h>

int main(){
	int vet[100];
   
      for(int i=0; i<100; i++){
        if(i%2==0){
            vet[i]=0;
        }
        else{
            vet[i]=1;
        }
    }
  printf("O vetor resultante eh: ");
    
      for(int i=0; i<100; i++){
       printf("%d ",vet[i]);
    }

    
    return 0;

}

