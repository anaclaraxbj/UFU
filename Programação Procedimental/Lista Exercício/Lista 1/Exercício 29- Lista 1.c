/*) Uma empresa vende o mesmo produto para quatro diferentes estados. Cada estado possui uma taxa
diferente de imposto sobre o produto (MG 7%; SP 12%; RJ 15%; MS 8%). Faça um programa em que
o usuário entre com o valor e o estado destino do produto e o programa retorne o preço final do
produto acrescido do imposto do estado em que ele será vendido. Se o estado digitado não for válido,
mostrar uma mensagem de erro.*/

#include <stdio.h>

int main(){
    while(1){

        float a;
        char l;
        printf("Digite o valor do produto e a sigla do estado de destino do produto em minusculo (MG= m, SP= s, RJ= r, MS= t): \n");
        scanf("%f %c", &a, &l);
        float imp, res;
        if(l=='m'){
            imp= a*0.07;
            res= imp + a;
        }
        else if(l=='s'){
            imp= a*0.12;
            res= imp + a;
        }
         else if(l=='r'){
            imp= a*0.15;
            res= imp + a;
        }
         else if(l=='t'){
            imp= a*0.08;
            res= imp + a;
        }
        else{
            printf ("Estado invalido! Tente novamente: \n");
            continue;
        }
        printf ("O valor total eh: %f", res);
        break;
    }
    return 0;
}