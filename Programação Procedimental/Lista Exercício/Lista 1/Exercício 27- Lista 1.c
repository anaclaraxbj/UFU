/* Faça um programa para verificar se um determinado número inteiro é divisível por 3 ou 5, mas não
simultaneamente pelos dois. */

#include <stdio.h>

int main()
{
 int a;
 printf ("Digite um numero inteiro: ");
 scanf("%d", &a);
 if(a%3==0 && a%5!=0){
     printf ("Eh um numero divisivel por 3 mas nao por 5");
 }
 else if(a%5==0  && a%3 !=0){
     printf ("Eh um numero divisivel por 5 mas nao por 3");
 }
 else{
     printf ("Nao eh um numero divisivel por 3 mas nao por 5 ou divisivel por 5 mas nao por 3");
 }

    return 0;
}
