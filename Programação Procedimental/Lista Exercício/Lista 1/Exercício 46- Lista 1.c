/* 6) Ler dois vetores, x e y, de 5 números reais e calcule o produto escalar entre eles. O produto escalar é
dado por: x1 * y1 + x2 * y2 + ... + x5 * y5. No final, imprima o resultado.*/

#include<stdio.h>

int main(){
	float X[5], Y[5];
   
    printf("X- Digite 5 numeros reais: ");
      for(int i=0; i<5; i++){
        scanf("%f", &X[i]);
    }

    printf("Y= Digite 5 numeros reais: ");
    for(int i=0; i<5; i++){
        scanf("%f", &Y[i]);
    }
    float PE=0, MUL;
    for(int i=0; i<5; i++){
        MUL= X[i]* Y[i];
        PE+= MUL;

        }
    printf("Resultado do produto escalar dos 2 vetores: %f", PE);
    
    return 0;

}

