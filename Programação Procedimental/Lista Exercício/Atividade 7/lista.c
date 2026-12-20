#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "lista.h"

No* criar_lista() {
    return NULL;
}


No* inserir_final(No* lista, char* codigo, char* nome) {
    No *novo = (No*) malloc(sizeof(No));
    if (novo == NULL) {
        printf("Erro de alocacao de memoria!\n");
        exit(1);
    }

    strcpy(novo->dado.codigo, codigo);
    strcpy(novo->dado.nome, nome);

    if (lista == NULL) {
        novo->prox = novo;
        return novo;
    }
    else {

        No *aux = lista;
        while (aux->prox != lista) {
            aux = aux->prox;
        }


        aux->prox = novo;
        novo->prox = lista;

        return lista;
    }
}


void liberar_lista(No* lista) {
    if (lista == NULL) return;

    No *aux = lista;
    No *prox_no;


    do {
        prox_no = aux->prox;
        free(aux);
        aux = prox_no;
    } while (aux != lista);
}
