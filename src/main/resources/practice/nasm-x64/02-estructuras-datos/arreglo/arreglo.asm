; CodeTrace | Referencia: NASM x86-64, ABI System V (Linux)
; Compilar: nasm -f elf64 arreglo.asm -o arreglo.o
; Sin punto de entrada: se ensambla como objeto para enlazarlo con un cliente.
; rdi = puntero de qwords; rsi = longitud; salida rax = suma
bits 64
section .text
global sumar_arreglo

; Reduce un arreglo de enteros de 64 bits a una suma acumulada en RAX, módulo 2^64.
sumar_arreglo:
    xor rax, rax
    xor rcx, rcx
; RCX identifica el siguiente elemento y RAX contiene la suma de los ya examinados.
.bucle:
    cmp rcx, rsi
    jge .fin
    ; Cada elemento ocupa ocho bytes; la dirección se obtiene a partir de la base y el índice.
    add rax, [rdi + rcx * 8]
    inc rcx
    jmp .bucle
; Devuelve la suma por el registro de retorno de la ABI System V.
.fin:
    ret

; Salida esperada:
;   (sin salida de consola; la comprobación termina correctamente)
