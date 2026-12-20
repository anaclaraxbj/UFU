/* Escreva um programa C que:
a) Crie um arquivo texto de nome “arq.txt”.
b) Permita que o usuário entre com diversos
caracteres nesse arquivo, até que seja
digitado ENTER.
c) Feche o arquivo. */

#include<stdio.h>
#include<stdlib.h>
int main(){
    FILE * fp;
fp= fopen("arq.txt", "w");
if(fp==NULL){
    printf("Erro na abertura do arquivo. \n");
    exit(1);
}
char s;
while((s= getchar()) != '\n'){
    fputc(s, fp);
}
fclose(fp);
    return 0;
}