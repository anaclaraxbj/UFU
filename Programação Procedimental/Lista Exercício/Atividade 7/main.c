
/* - Alunas: Ana Clara Barbaresco Junqueira e Júlia Marques Santos.
   - Atividade 7: Lista Encadeada Circular
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "lista.h"

int main() {

    No *lista = criar_lista();

    FILE *f = fopen("disciplinas.txt", "rt");
    if (f == NULL) {
        printf("Nao foi possivel abrir disciplinas.txt. Sinto muito!\n\n");
        return 0;
    }

    char linha[200], *codigo, *disciplina;
    while(1) {

        fgets(linha, 200, f);


        if (feof(f))
            break;


        codigo = strtok(linha, "\t");
        disciplina = strtok(NULL, "\n");

        if (codigo != NULL && disciplina != NULL) {
            lista = inserir_final(lista, codigo, disciplina);
        }
    }


    fclose(f);

    if (lista != NULL) {
        No *atual = lista;
        int avaliador = 1;
        int semestres = 3;

        printf("\n--- INICIO DA ATRIBUICAO ---\n");

        for (int s = 1; s <= semestres; s++) {
            printf("\n>>> SEMESTRE %d <<<\n", s);

            No *inicio_semestre = lista;

            do {

                printf("Avaliador %d: [%s] %s\n", avaliador, atual->dado.codigo, atual->dado.nome);


                avaliador++;
                if (avaliador > 5) {
                    avaliador = 1;
                }


                atual = atual->prox;

            } while (atual != inicio_semestre);

            printf("novo semestre\n");
        }
    } else {
        printf("A lista de disciplinas esta vazia.\n");
    }

    liberar_lista(lista);

    printf("\nIsso eh tudo, pessoal!\n\n");

    return 0;
}
