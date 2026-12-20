

/* 54) Leia uma matriz 3x3, imprima-a matriz e retorne a localização (linha e a coluna) do menor valor.
*/
#include<stdio.h>

int main(){
int mat[3][3];
printf("Digite 9 valores para uma matriz 3*3: ");
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
        scanf("%d", &mat[i][j]);

    }
}
int menor=mat[0][0], lin=0, col=0;
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
       if(mat[i][j]<menor){
        menor= mat[i][j];
        lin=i;
        col=j;
       }
    }
}
printf("A matriz resultante: \n");
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
        printf("%d ", mat[i][j]);
    }
    printf("\n");
}
printf("A localização do menor valor eh a linha i= %d, e a coluna j= %d", lin, col);

return 0;
}
