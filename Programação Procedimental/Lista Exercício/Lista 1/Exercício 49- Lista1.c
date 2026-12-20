
/*49) Crie um vetor com 5 números de ponto flutuante, ordene os elementos deste vetor em ordem
crescente e, no final, imprima o vetor ordenado.
 */
#include<stdio.h>

int main(){
float vet[5];
printf("Digite os 5 numeros do vetor: ");
for(int i=0; i<5; i++){
    scanf("%f", &vet[i]);
}
printf("O vetor ordenado em ordem crescente: ");
float temp;
for(int i=0; i<4; i++){
    for(int j=0; j<4; j++){
        if(vet[j]> vet[j+1]){
            temp= vet[j+1];
            vet[j+1]= vet[j];
            vet[j]= temp;
        }
    }
}
for(int i=0; i<5; i++){
    printf("%f ", vet[i]);
}
return 0;
}
