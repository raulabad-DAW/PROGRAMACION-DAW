#include <stdio.h>
#include <stdlib.h>

/* run this program using the console pauser or add your own getch, system("pause") or input loop */
#define PUNTOSxEURO 10   /* si ya lo tienes definido en tu código, no lo repitas; el 10 es solo un ejemplo */

int main(int argc, char *argv[]) {

    int producto, cantidad;
    float precio, importe, total;
    total = 0.0;

    scanf("%d", &producto);
    while (producto > 0) {
        scanf("%d", &cantidad);
        scanf("%f", &precio);
        importe = (float)cantidad * precio;
        total = total + importe;
        scanf("%d", &producto);
    }

    printf("%f", total);
    printf("%d", (int)(PUNTOSxEURO * total));

    return 0;
}
