
/* 52) Leia uma matriz 4x4, calcule e imprima a soma dos elementos da diagonal principal.*/
#include<stdio.h>

int main(){
int mat[4][4];
int soma=0;
printf("Digite 16 valores para uma matriz 4*4: ");
for(int i=0; i<4; i++){
    for(int j=0; j<4; j++){
        scanf("%d", &mat[i][j]);
    }
}
for(int i=0; i<4; i++){
    for(int j=0; j<54; j++){
       if(i==j){
        soma+= mat[i][j];
       }
    }
}
printf("A soma dos elementos da diagonal principal eh: %d ", soma);

return 0;
}
