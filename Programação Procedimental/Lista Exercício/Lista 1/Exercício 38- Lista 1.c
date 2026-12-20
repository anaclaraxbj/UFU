
/* Faça um programa que leia 10 inteiros positivos, ignorando não positivos, e imprima sua média.

*/

#include<stdio.h>

int main(){
	int n, cont=0, media=0;
	printf("Digite 10 valores inteiros positivos: ");
	while(1){
	
		scanf("%d ", &n);
		if(n>0){
			media+= n;
			cont++;
		}
		else{
			printf("Nao eh um inteiro positivo, digite novamente: ");
		}
		if (cont==10){
			break;
		}
	}
	
	media= media/10;
	printf("A media dos 10 inteiros positivos eh %d\n", media);
    return 0;

}
