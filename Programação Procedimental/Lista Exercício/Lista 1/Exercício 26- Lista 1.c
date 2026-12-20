/* Usando switch, escreva um programa que leia um inteiro entre 1 e 7 e imprima o dia da semana
correspondente a este numero. Isto é: domingo, se 1; segunda-feira, se 2; e assim por diante.
 */
#include <stdio.h>

int main()
{
  printf ("Digite um valor inteiro entre 1 e 7: ");
  int a;
  scanf("%d", &a);
  if(a==1){
      printf("Eh Domingo!");
  }
   else if(a==2){
      printf("Eh Segunda!");
  }
   else if(a==3){
      printf("Eh Terça!");
  }
   else if(a==4){
      printf("Eh Quarta!");
  }
   else if(a==5){
      printf("Eh Quinta!");
  }
   else if(a==6){
      printf("Eh Sexta!");
  }
    return 0;
}
