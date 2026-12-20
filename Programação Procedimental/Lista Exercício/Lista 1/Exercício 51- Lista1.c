
/* 51) Leia uma matriz 5x5. Multiplique cada elemento por 2. Imprima a soma dos elementos da matriz
resultante.*/
#include<stdio.h>

int main(){
int mat[5][5];
int soma=0;
printf("Digite 25 valores para uma matriz 5*5: ");
for(int i=0; i<5; i++){
    for(int j=0; j<5; j++){
        scanf("%d", &mat[i][j]);
        mat[i][j]*=2;
        soma+= mat[i][j];
    }
}
printf("A soma dos 25 valores multiplicados por 2 eh: %d ", soma);

return 0;
}
