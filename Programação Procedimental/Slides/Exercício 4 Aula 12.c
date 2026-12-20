/*Escreva um programa que receba o valor de três lados de um
triângulo e verifique se os lados formam um triângulo
equilátero, escaleno, isósceles ou se não formam um triângulo
 Dicas
 O comprimento de cada lado de um triângulo deve ser menor do
que a soma dos comprimentos dos outros dois lados
 Chama-se triângulo eqüilátero ao triângulo que tem os
comprimentos dos três lados iguais
 Chama-se triângulo isósceles ao triângulo que tem os
comprimentos de dois lados iguais
 Chama-se triângulo escaleno ao triângulo que tem os
comprimentos de seus três lados diferentes */


#include<stdio.h>
#include<math.h>

int main(){

    int l1, l2, l3;
    printf("Digite os tres lados de um triangulo: ");
    scanf("%d %d %d", &l1, &l2, &l3);

    if((l1 + l2) > l3 && (l3 +l1) > l2 && (l2 + l3) > l1 && l1<=0 && l2<=0 && l3<=0){
        if(l1==l3 && l3== l2){
              printf("Eh um triangulo equilatero");
        }
        else if(l1==l3 || l2==l3 || l2==l1){
              printf("Eh um triangulo isosceles");
        }
        else if(l1 != l2 && l2 != l3 && l3 != l1){
              printf("Eh um triangulo escaleno");
        }
    }
    else {
          printf("Nao eh um triangulo");
    }
    return 0;
}