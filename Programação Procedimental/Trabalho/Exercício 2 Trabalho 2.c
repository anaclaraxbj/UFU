#include<stdio.h>
#include<math.h>

/*Escreva um programa em Linguagem C que:

• Defina uma estrutura (struct) Ponto3D no espaço tridimensional, com coordenadas do tipo double para os eixos x, y e z;

• Instancie 2 variáveis do tipo estrutura criado para representar 2 pontos, A e B, e leia suas coordenadas sequencialmente (xA, yA, zA, xB, yB, zB) a partir de um arquivo texto, de nome arq.txt, que contenha os 6 valores das coordenadas, todos numa mesma linha, separados por espaço em branco;

• Calcule e imprima, com 2 casas decimais, a distância no espaço entre os 2 pontos A e B.

Observação: para a submissão no Moodle, basta fazer upload do programa .c, pois o arquivo de texto arq.txt já estará na raiz dos testes.*/
    
// Definindo a estrutura Ponto3D

int main() {
    struct Ponto3D {
    double x, y, z;
};

struct Ponto3D a;
struct Ponto3D b;

FILE* fp;
fp= fonpen("arq.txt", "r");

if(fp==NULL){
    printf("Erro na abertura do arquivo.");
    exit(1);
}

    fscanf(fp, "%lf %lf %lf %lf %lf %lf", &a.x, &a.y, &a.z, &b.x, &b.y, &b.z);

    double distancia;
    distancia= sqrt((b.x-a.x)*(b.x-a.x) + (b.y-a.y)* (b.y-a.y) + (b.z - a.z)*(b.z - a.z));
    printf("%lf", distancia);
    return 0;
}