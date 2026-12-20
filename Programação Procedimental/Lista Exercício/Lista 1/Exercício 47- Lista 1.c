/* Escreva um programa que calcule o desvio padrão de um vetor v contendo n = 10 números reais.
Sendo m a media do vetor, a fórmula do desvio padrão é:*/

#include<stdio.h>
#include<math.h>
int main(){
	float V[10], media=0;
   
    printf("V- Digite 10 numeros reais: ");
      for(int i=0; i<10; i++){
        scanf("%f", &V[i]);
        media+=V[i];
    }
    media= media/10;
    
    float DP, soma=0;
    for(int i=0; i<10; i++){
        soma+= (V[i]- media)* (V[i]- media);
        }
         DP= sqrt(1/10.0*soma);
    printf("Resultado do desvio padrao desse vetor: %f", DP);
    
    return 0;

}

