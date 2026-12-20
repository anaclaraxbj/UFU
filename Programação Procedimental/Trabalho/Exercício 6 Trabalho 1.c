/******************************************************************************
Faça um programa que leia um vetor de 10 elementos e verifique se existem valores iguais e os escreva na
tela. Caso não haja números iguais no vetor, imprima a mensagem “Sem iguais\n”.


*******************************************************************************/
#include <stdio.h>

int main()
{
   int vet[10], temp, falso=0;
   for(int i=0; i<10; i++){
       scanf("%d", &vet[i]);
   }
    for(int i=0; i<9; i++){
        for(int j=0; j<9; j++){
            if(vet[j]> vet[j+1]){
                temp= vet[j+1];
                vet[j+1]= vet[j];
                vet[j]= temp;
            }
        }
   }
   for (int i=0; i< 10; i++){
       if(vet[i]== vet[i+1]){
           if(i== 0 || vet[i-1]!= vet[i]){
               printf ("%d ", vet[i]);
           }
       }
       else{
            falso=1;
       }
   }
   if(falso==1){
       printf ("Sem iguais\n");
   }
    return 0;
}