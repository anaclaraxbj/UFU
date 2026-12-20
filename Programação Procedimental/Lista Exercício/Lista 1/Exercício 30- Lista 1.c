/*) Escreva um programa que leia o código do produto escolhido no cardápio de uma lanchonete e sua
quantidade. Assim, o programa deve calcular o valor a ser pago por aquele lanche. Considere que a
cada execução somente será calculado um pedido. O cardápio da lanchonete segue a tabela a seguir:*/

#include <stdio.h>

int main(){
    while(1){
        int l, b;
        printf("Digite o codigo do produto e a quantidade escolhida: \n");
        scanf("%d %d", &l, &b);
        float res;
        if(l==100 || l==103){
            res= 1.20*b;
        }
        else if(l==101){
            res= 1.30*b;
        }
        else if(l==102){
            res= 1.50*b;
        }
        else if(l==104){
            res= 1.70*b;
        }
        else if(l==105){
            res= 2.20*b;
        }
        else if(l==106){
            res= 1.00*b;
        }
        else{
            printf ("Codigo invalido! Tente novamente: \n");
            continue;
        }
        printf ("O valor total eh: %f", res);
        break;
    }
    return 0;
}