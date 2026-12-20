/*  Escreva um programa que gere um
arquivo de saída (saida.txt) com duas
colunas, a primeira coluna contendo os
valores inteiros de 0 a 127 e a segunda
coluna com os símbolos ASCII
correspondentes. */

#include<stdio.h>
#include<stdlib.h>
int main(){
    FILE * fp;
fp= fopen("saida.txt", "w");
if(fp==NULL){
    printf("Erro na abertura do arquivo. \n");
    exit(1);
}

for(int i=0; i<=127; i++){
    fprintf(fp, "%3d %c\n", i, i);
}
fclose(fp);
    return 0;
}