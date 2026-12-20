/*48) Leia um vetor de tamanho definido pelo usuário. Conte e imprima quantos valores pares ele possui. */
#include<stdio.h>

int main(){
int n;
printf("Digite o tamanho do vetor: ");
scanf("%d", &n);
int vet[n];
printf("Digite os numeros do vetor: ");
for(int i=0; i<n; i++){
    scanf("%d", &vet[i]);
}
int cont=0;
printf("Os numeros pares do vetor sao: ");
for(int i=0; i<n; i++){
    if(vet[i]%2==0){
      printf("%d ", vet[i]);
      cont ++;
    }
}
printf("Ha %d numeros pares. ", cont);
return 0;
}
