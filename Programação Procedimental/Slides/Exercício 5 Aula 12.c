/*Faça um programa que receba a altura e o
peso de uma pessoa. De acordo com a
tabela a seguir, verifique e mostre qual a
classificação dessa pessoa */


#include<stdio.h>

int main(){
    double a, p;
    printf("Digite a sua altura e o seu peso: ");
    scanf("%lf %lf", &a, &p);

    if(a < 1.20){
        if(p <= 60){
              printf("A sua classificacao eh A ");
        }
        else if(p <= 90){
              printf("A sua classificacao eh B ");
        }
        else if(p> 90){
              printf("A sua classificacao eh C ");
        }
    }
    else if(a <= 1.70){
        if(p <= 60){
              printf("A sua classificaçao eh D ");
        }
        else if(p <= 90){
              printf("A sua classificacao eh E ");
        }
        else if(p> 90){
              printf("A sua classificacao eh F ");
        }
    }
    else if(a> 1.70){
        if(p <= 60){
              printf("A sua classificacao eh G ");
        }
        else if(p <= 90){
              printf("A sua classificacao eh H ");
        }
        else if(p> 90){
              printf("A sua classificacao eh I ");
        }
    }
    return 0;
}