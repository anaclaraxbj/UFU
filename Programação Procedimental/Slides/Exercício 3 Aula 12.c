/*Escreva um programa que entre com o tipo do
veículo ( ‘c’ para carro, ‘o’ para ônibus e ‘t’ para
caminhão) e o número de horas que o veiculo
esteve estacionado, e informe o valor total a ser
pago de acordo com a tabela:
 carro R$ 2,00 a hora
 ônibus R$3,00 a hora
 caminhão R$4,00 a hora */


#include<stdio.h>
#include<math.h>

int main(){
    char x;
    int h, t;
    printf("Digite o tipo de veiculo e quantas horas ele ficou estacionado: ");
    scanf("%c %d", &x, &h);
    if(x== 'c'){
         t= 2* h;
    printf("Valor total a ser pago: %d \n", t);
    }

   else if(x== 'o'){
         t= 3* h;
    printf("Valor total a ser pago: %d \n", t);
    }
    if(x== 't'){
         t= 4* h;
    printf("Valor total a ser pago: %d \n", t);
    }
   
   
    return 0;
}