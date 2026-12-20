/* Escreva um programa que leia um inteiro positivo N e, em seguida, duas matrizes quadradas, M1 e M2, de
dimensões N x N, do tipo inteiro. Crie uma nova matriz M3, também de dimensão NxN, do tipo inteiro e a
preencha com os maiores elementos de M1 e M2 em cada posição correspondente.
Exemplo 1:
3 N
3 6 2
7 4 5 M1
9 0 -1
5 1 2
3 9 -1 M2
7 8 0
5 6 2
7 9 5 M3
9 8 0
Exemplo 2:
1 N
5 M1
9 M2
9 M3
*/

#include<stdio.h>

int main(){
	int n;
	scanf("%d", &n);

	int m1[n][n], m2[n][n];
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
			scanf("%d ", &m1[i][j]);

	}
	}
	for(int i=0; i<n; i++){
		for(int j=0; j<n; j++){
	scanf("%d ", &m2[i][j]);
	}
	}
	int m3[n][n];
	for(int i=0; i<n; i++){
		for (int j=0; j<n; j++){
			if(m1[i][j]>m2[i][j]){
				
				m3[i][j]=m1[i][j];
				
			}
			
			else{
				
			
				m3[i][j]=m2[i][j];
			}
		}
	}
	for(int i=0; i<n; i++){
		for (int j=0; j<n; j++){
			printf("%d ", m3[i][j]);
		
			}
			printf("\n");
	}
    return 0;

}
