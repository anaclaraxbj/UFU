

/*Três amigos jogaram na loteria. O valor da aposta foi de R$40,00, sendo que o primeiro amigo
contribuiu com R$20,00 reais, o segundo com R$15,00 e o terceiro com R$5,00. Caso eles ganhem o
prêmio de R$27.000.000,00, concordaram em repartí-lo proporcionalmente ao valor da aposta pago
por cada um. Faça uma programa que calcule e imprima a parte do prêmio a que cada amigo tem
direito.
*/
#include <stdio.h>
#include <math.h>

int main()
{
    float a,b,c;
    a= 27000000*0.500;
    b= 27000000*0.375;
    c= 27000000*0.125;
   
     printf("Primeiro amigo: %f, Segundo amigo: %f, Terceiro amigo: %f \n",a, b, c);
    
    return 0;
}