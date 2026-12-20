/*Escreva o menu de opções, como no exemplo abaixo. Leia a opção do usuário, em seguida leia 2
números reais e execute a operação escolhida sobre eles. (Escreva uma mensagem de erro se a
opção for inválida.)
Escolha a opcao:
1- Soma de 2 numeros.
2- Diferenca entre 2 numeros.
3- Produto entre 2 numeros.
4- Divisao entre 2 numeros (detalhe: o denominador não pode ser zero).
Opcao: 2
Digite o primeiro número: 7
Digite o segundo número: 4
Resultado: 3*/

#include <stdio.h>

int main(){
    while(1){
        int a;
        printf("Escolha a opcao: \n 1- Soma de 2 numeros. \n 2- Diferenca entre 2 numeros. \n 3- Produto entre 2 numeros. \n 4- Divisao entre 2 numeros. \n");
        scanf("%d", &a);
        float b, c;
        float res;
        if(a==1){
             printf ("Digite dois numeros reais: ");
        scanf("%f %f", &b, &c);
            res= b+c;
        }
        else if(a==2){
             printf ("Digite dois numeros reais: ");
        scanf("%f %f", &b, &c);
            res= b-c;
        }
        else if(a==3){
             printf ("Digite dois numeros reais: ");
        scanf("%f %f", &b, &c);
            res= b*c;
        }
        else if(a==4){
             printf ("Digite dois numeros reais: ");
        scanf("%f %f", &b, &c);
            res= b/c;
        }
        else{
            printf(" Opcao invalida \n ");
            continue;
            
        }
        printf("O resultado eh: %.1f  \n", res);
        break;
    }
    return 0;
}