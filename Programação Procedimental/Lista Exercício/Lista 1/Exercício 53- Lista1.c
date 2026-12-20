
/* 53) Leia uma matriz 2x2. Multiplique cada elemento pelo índice da sua linha e pelo índice da sua coluna.
Imprima a matriz resultante.
*/
#include<stdio.h>

int main(){
int mat[2][2];
int soma=0;
printf("Digite 4 valores para uma matriz 2*2: ");
for(int i=0; i<2; i++){
    for(int j=0; j<2; j++){
        scanf("%d", &mat[i][j]);
        mat[i][j]*= i * j;
    }
}
printf("A matriz resultande da multiplicacao de cada elemento pelo respectivo indice: \n");
for(int i=0; i<2; i++){
    for(int j=0; j<2; j++){
        printf("%d ", mat[i][j]);
    }
    printf("\n");
}


return 0;
}
