#ifndef LISTA_H
#define LISTA_H

typedef struct {
    char codigo[15];
    char nome[100];
} Disciplina;

typedef struct no {
    Disciplina dado;
    struct no *prox;
} No;

No* criar_lista();
No* inserir_final(No* lista, char* codigo, char* nome);
void liberar_lista(No* lista);

#endif // LISTA_H
