/******************************************************************************

Dados três valores, A, B e C, verificar se eles podem ser valores dos lados de um triângulo e, se forem,
qual é o tipo do triângulo (equilátero, isósceles ou escaleno), considerando os seguintes conceitos:
 O comprimento de cada lado de um triângulo é menor do que a soma dos outros dois lados.
 Chama-se equilátero o triângulo que tem três lados iguais.
 Denominam-se isósceles o triângulo que tem o comprimento de dois lados iguais.
 Recebe o nome de escaleno o triângulo que tem os três lados diferentes


*******************************************************************************/
#include <stdio.h>

int main()
{
   printf ("Digite tres valores: ");
   int a, b, c;
   scanf ("%d %d %d", &a, &b, &c);
   if (a+b>c && c+a > b && b+c > a){
       if (a== b && b== c && c==a){
           printf ("Eh um triangulo equilatero! ");
       }
       else if (a== b || b== c || c==a){
           printf ("Eh um triangulo isosceles! ");
       }
       else if (a!= b && b!= c && c!=a){
           printf ("Eh um triangulo escaleno! ");
       }
    
   }
   else{
          printf ("Nao eh um triangulo! ");

   }
    return 0;
}
