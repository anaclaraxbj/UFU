

/* 55) Leia uma matriz 4x4, conte e escreva quantos valores maiores que 5 ela possui.

*/
#include<stdio.h>

int main(){
int mat[4][4];
printf("Digite 16 valores para uma matriz 4*4: ");
for(int i=0; i<4; i++){
    for(int j=0; j<4; j++){
        scanf("%d", &mat[i][j]);

    }
}
int cont=0;
printf("Os valores maiores que 5 sao os: ");
for(int i=0; i<4; i++){
    for(int j=0; j<4; j++){
       if(mat[i][j]>5){
           printf("%d ", mat[i][j]);
        cont++;
       }
    }
}

printf("Tem %d valores maiores que 5", cont);

return 0;
}
