; CodeTrace | Referencia: NASM x86-64, algoritmo de Euclides, System V (Linux)
; Compilar: nasm -f elf64 euclides.asm -o euclides.o
; Función reutilizable System V: rdi=a, rsi=b, rax=mcd (enteros sin signo).
; Sin punto de entrada; se enlaza con un cliente. 
bits 64
section .text
global mcd

; Calcula el máximo común divisor aplicando mcd(a,b)=mcd(b,a mod b).
mcd:
    mov rax, rdi
    mov rcx, rsi
; RAX y RCX representan el par de valores de la iteración actual.
.bucle:
    test rcx, rcx
    jz .fin
    ; Prepara el dividendo sin signo RDX:RAX; la división deja el resto en RDX.
    xor rdx, rdx
    div rcx
    mov rax, rcx
    mov rcx, rdx
    jmp .bucle
; Cuando el divisor es cero, el dividendo contiene el máximo común divisor.
.fin:
    ret

; Salida esperada:
;   (sin salida de consola; la comprobación termina correctamente)
