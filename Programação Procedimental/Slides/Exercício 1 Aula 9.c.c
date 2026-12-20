
#include <stdio.h>

int main()
{
    float v0, tq, cal;
    printf("Digite a velocidade inicial e o tempo de queda:\n");
    scanf("%f %f", &v0, &tq);
    const float g=9.81;
    cal= v0*tq+ g*tq*tq/2;
    printf("O deslocamento vertical é %.2f \n", cal);

    return 0;
}
