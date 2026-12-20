/* 56) Leia duas matrizes, M1 e M2, de dimensões 3 x 3. Crie uma nova matriz M3, também de dimensão 3x3
e a preencha com os maiores elementos de M1 e M2 na posição correspondente.


*/
#include<stdio.h>

int main(){
int mat1[3][3], mat2[3][3];
printf("Digite 9 valores para uma matriz 3*3: ");
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
        scanf("%d", &mat1[i][j]);
    }
}
printf("Digite 9 valores para uma matriz 3*3: ");
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
        scanf("%d", &mat2[i][j]);

    }
}

int mat3[3][3];
printf("Os maiores elementos de M1 e M2 na posicao correspondente: \n");

for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){
            if(mat2[i][j]> mat1[i][j]){
                mat3[i][j]= mat2[i][j];
            }
            else{
                mat3[i][j]= mat1[i][j];
            }

    }
}
for(int i=0; i<3; i++){
    for(int j=0; j<3; j++){

printf("%d ", mat3[i][j]);
    }
printf("\n");
}


return 0;
}
