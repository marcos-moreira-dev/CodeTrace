; CodeTrace | Referencia: NASM x86-64 / Linux ELF64 (WSL)
; Compilar: nasm -f elf64 contador_binario.asm -o app.o
; Enlazar: ld app.o -o app
; Ejecutar: ./app
; Consultar código de salida: echo $?
; Desde la carpeta del ejercicio, en Linux/WSL.

; Cliente de un bucle y un contador en registros.
;
; La invariante mantiene RCX entre 0 y diez durante el recorrido.
; En la práctica del algoritmo se observa cómo CMP y JL controlan
; saltos según FLAGS. No hay salida de consola: el programa acaba
; mediante el syscall de salida Linux.
global _start
section .text
; Inicializa el contador de iteraciones en cero.
_start:
    xor rcx, rcx
; Actualiza el contador y compara su nuevo valor con el límite de diez.
ciclo:
    inc rcx
    cmp rcx, 10
    ; Repite solamente mientras el contador sea menor que el límite.
    jl ciclo
    mov eax, 60
    xor edi, edi
    syscall

; Salida esperada: sin texto; código de salida 0.
