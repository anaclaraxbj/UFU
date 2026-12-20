/*

Faça um programa que receba dois números A e B e calcule a soma dos números pares desse
intervalo de números, incluindo os números digitados.

*/

#include<stdio.h>

int main(){
	int a,b , cont=0, soma=0;
	printf("Digite 2 valores inteiros: ");
	scanf("%d %d", &a, &b);
	
	for(int i=a; i<=b; i++){
		soma+= i;
		cont ++;
	}
	
	printf("A soma dos %d inteiros eh %d\n", cont, soma);
    return 0;

}
