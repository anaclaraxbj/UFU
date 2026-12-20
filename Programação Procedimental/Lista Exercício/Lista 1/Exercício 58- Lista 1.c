#include<stdio.h>

/* Leia uma matriz 10 x 3 com as notas de 10 alunos em 3 provas. Crie um vetor que armazene a nota
final de cada aluno, calculada a partir da média aritmética das notas das 3 provas. Imprima o vetor
resultante.*/
int main(){
int notas[10][3];
int final[10];
for(int i=0; i<10;i++){
	for(int j=0; j<3;j++){
final[i]=0;
printf ("Digite a nota do aluno %d na prova %d", i+1, j+1);

printf ("\n");

scanf("%d", &notas[i][j]);
final[i]+= notas[i][j];


}

printf ("\n");

    }
	for(int i=0; i<10;i++){
final[i]= final[i]/3;
printf ("A nota do aluno %d, eh: %d", i+1, final[i]);

printf ("\n");

}
	
    return 0;

}
