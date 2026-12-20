#include<stdio.h>
#include<math.h>
#include<stdlib.h>

/*Implemente uma função recursiva que, dados dois números inteiros positivos, x e n, calcule o valor de xn.
 Caso base: x0 = 1
 Fórmula geral: xn = x * xn-1
Imprima “Erro” se algum dos números for negativo.
Observação: como solicitado no enunciado, a função deve obrigatoriamente ser recursiva. Não serão
consideradas, portanto, soluções iterativas.
Exemplo:
2 3
8
Legenda: entrada saída
*/
int pot(int a, int b){
    if(b==0){
        return 1;
    }
    else{
        return a * pot(a, b-1);
    }
}
int main() {
    int x, n, potencia;
    scanf("%d %d", &x, &n);
    if(x<0 || n<0){
        printf("Erro");
        exit(1);
    }
    potencia= pot(x, n);
    printf("%d", potencia);
    return 0;
}