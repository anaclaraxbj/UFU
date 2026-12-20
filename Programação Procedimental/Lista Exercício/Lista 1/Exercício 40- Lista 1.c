

/*

Adapte o programa do exercício 30 para aceitar múltiplos pedidos de uma vez e calcular o valor total.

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
