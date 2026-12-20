/******************************************************************************

Receba o valor do salário de um trabalhador e o valor da prestação de um empréstimo. Se a prestação
for maior que 30% do salário, imprima “Emprestimo nao concedido”. Caso contrário, imprima
“Emprestimo concedido”.

*******************************************************************************/
#include <stdio.h>

int main()
{
    float s, p, i;
    printf("Digite o valor do salario de um trabalhador e o valor da prestacao de um emprestimo: ");
    scanf ("%f %f", &s, &p );
    i= s*0.3;
    if(p>i){
        printf("Emprestimo nao concedido");
    }
    else{
        printf (" Emprestimo concedido");
    }
    return 0;
}
