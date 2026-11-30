; CodeTrace | Referencia: NASM x86-64, Fibonacci iterativo (Linux System V)
; Compilar: nasm -f elf64 fibonacci.asm -o fibonacci.o
; Sin punto de entrada: se ensambla como objeto para enlazarlo con un cliente.
; rdi = n; rax = F(n), resultado modulo 2^64
bits 64
section .text
global fibonacci

; Calcula F(n) iterativamente con un par de términos consecutivos, módulo 2^64.
fibonacci:
    xor rax, rax
    mov r8, 1
    xor rcx, rcx
; En cada iteración RAX contiene F(k), R8 contiene F(k+1) y RCX representa k.
.bucle:
    cmp rcx, rdi
    jge .fin
    ; Obtiene el término siguiente sumando los dos términos del estado actual.
    mov rdx, rax
    add rdx, r8
    ; Desplaza el par de términos para mantener la invariante de Fibonacci.
    mov rax, r8
    mov r8, rdx
    inc rcx
    jmp .bucle
; Retorna F(n) cuando se han completado n pasos.
.fin:
    ret

; Salida esperada:
;   (sin salida de consola; la comprobación termina correctamente)
