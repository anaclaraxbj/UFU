/*Construa um programa que calcule o determinante de uma matriz 3 x 3. */

#include<stdio.h>

int main(){
    int mat[3][3];
    printf("Digite 9 valores inteiros para uma matriz 3*3: ");
    for(int i=0; i<3; i++){
        for(int j=0; j<3; j++){
            scanf("%d", &mat[i][j]);
        }
    }
    int det=0;
    det= mat[0][0]* (mat[1][1]* mat[2][2] - mat[1][2]* mat[2][1]) - mat[0][1] * (mat[1][0]* mat[2][2] - mat[1][2]* mat[2][0])+ mat[0][2]* (mat[1][0]* mat[2][1] - mat[1][1]* mat[2][0]);
     printf("O determinante da matriz 3*3 eh: %d ", det);
    
    return 0;
}
