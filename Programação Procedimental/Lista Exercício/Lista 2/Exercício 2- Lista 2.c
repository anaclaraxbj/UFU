/* Abra e leia o arquivo criado no exercício
anterior, caractere por caractere, e
escreva na tela todos os caracteres. */

#include<stdio.h>
#include<stdlib.h>
int main(){
    FILE * fp;
fp= fopen("arq.txt", "r");
if(fp==NULL){
    printf("Erro na abertura do arquivo. \n");
    exit(1);
}
char s;
while((s= fgetc(fp)) != EOF){
    printf("%c", s);
}

fclose(fp);
    return 0;
}