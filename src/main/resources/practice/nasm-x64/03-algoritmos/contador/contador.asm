; CodeTrace | Referencia: NASM x86-64, contador hasta n (System V Linux)
; Compilar: nasm -f elf64 contador.asm -o contador.o
; Sin punto de entrada: se ensambla como objeto para enlazarlo con un cliente.
; rdi = n; devuelve 0 si n=0, o la suma de impares < n
bits 64
section .text
global sumar_impares

; Acumula los enteros impares positivos estrictamente menores que n.
sumar_impares:
    xor rax, rax
    mov rcx, 1
; RCX conserva el siguiente impar candidato y RAX la suma parcial.
.bucle:
    cmp rcx, rdi
    jge .fin
    add rax, rcx
    ; Avanza al siguiente impar sin comprobar divisibilidad en cada iteración.
    add rcx, 2
    jmp .bucle
; Retorna la suma al llamador según la convención System V.
.fin:
    ret

; Salida esperada:
;   (sin salida de consola; la comprobación termina correctamente)
