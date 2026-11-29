; CodeTrace | Referencia: NASM x86-64 / Linux ELF64 (WSL)
; Compilar: nasm -f elf64 busqueda_binaria.asm -o app.o
; Enlazar: ld app.o -o app
; Ejecutar: ./app
; En Linux/WSL, desde la carpeta del ejercicio.

; Cliente de búsqueda binaria sobre una región contigua de memoria.
;
; RDI representa el límite inferior y RSI el superior (semiabierto).
; Cada salto descarta la mitad de los candidatos, por lo que hay
; O(log n) comparaciones y O(1) registros auxiliares.
; Código de salida Linux: 0 si encuentra 12, 1 si no encuentra.
global _start
section .data
    datos dq 2, 5, 8, 12, 21, 34, 55
    cantidad equ 7
section .text
_start:
    xor rdi, rdi           ; lo = 0
    mov rsi, cantidad      ; hi = 7
; El intervalo [RDI, RSI) contiene todos los candidatos todavía posibles.
ciclo:
    ; Si los límites coinciden o se cruzan, la búsqueda ha agotado sus candidatos.
    cmp rdi, rsi
    jae no_encontrado
    mov r8, rsi
    sub r8, rdi
    shr r8, 1
    add r8, rdi           ; mid = lo + (hi-lo)/2
    ; Accede al elemento central: cada entero de la tabla ocupa ocho bytes.
    mov rax, [datos + r8*8]
    cmp rax, 12
    je encontrado
    jb mayor
    mov rsi, r8           ; el objetivo es menor
    jmp ciclo
; Descarta el centro y la mitad inferior; el objetivo solo puede estar más arriba.
mayor:
    lea rdi, [r8 + 1]     ; el objetivo es mayor
    jmp ciclo
encontrado:
    xor edi, edi
    jmp salir
no_encontrado:
    mov edi, 1
; Comunica el resultado al sistema operativo mediante el código de salida, sin imprimir texto.
salir:
    mov eax, 60           ; sys_exit
    syscall

; Salida esperada: sin texto; código de salida 0 (objetivo encontrado).
