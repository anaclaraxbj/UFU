
#include <stdio.h>

int main()
{
    float c, f, soma;
    printf("Digite a temperatura em graus celsius: \n");
    scanf("%f", &c);
    soma= 1.8 *c + 32;
    printf("A temperatura em graus fahrenheit é %.2f \n", soma);

    return 0;
}
