
/* ) Faça um programa que crie e imprima uma matriz identidade 4x4.*/

#include<stdio.h>
#include<math.h>
int main(){
	int MI[4][4];
    for(int i=0; i<4; i++){
        for(int j=0; j<4; j++){
            if(i==j){
                MI[i][j]=1;
            }
            else{
                MI[i][j]=0;
            }
        }
    }
     for(int i=0; i<4; i++){
        for(int j=0; j<4; j++){
            printf("%d", MI[i][j]);
        }
        printf("\n");
    }
    return 0;

}

