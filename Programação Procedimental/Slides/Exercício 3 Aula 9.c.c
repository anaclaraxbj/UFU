
#include <stdio.h>

int main()
{
    float n1, p1, n2, p2, n3, p3, soma;
    printf("Digite a nota 1 e seu respectivo peso: \n");
    scanf("%f %f", &n1, &p1);
     printf("Digite a nota 2 e seu respectivo peso: \n");
    scanf("%f %f", &n2, &p2);
     printf("Digite a nota 3 e seu respectivo peso: \n");
    scanf("%f %f", &n3, &p3);
    soma= (n1*p1+ n2*p2 + n3*p3)/ (p1+p2+p3);
    printf("A média final é %.2f \n", soma);

    return 0;
}
