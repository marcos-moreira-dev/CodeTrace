; CodeTrace | Referencia: NASM x86-64 / Linux ELF64 (WSL)
; Compilar: nasm -f elf64 busqueda_lineal.asm -o app.o
; Enlazar: ld app.o -o app
; Ejecutar: ./app
; Consultar código de salida: echo $?
; Desde la carpeta del ejercicio, en Linux/WSL.

; Cliente de búsqueda lineal sobre enteros de 64 bits.
;
; Se recorren posiciones contiguas de memoria con índices explícitos.
; En el peor caso se comprueban n valores: O(n) tiempo y O(1) memoria.
; RCX conserva el índice examinado; el resultado observable es
; el código de salida Linux: cero si se encontró, uno si no.
global _start
section .data
    numeros dq 2, 5, 8, 12, 21
    longitud equ 5
    objetivo dq 12
section .text
; Inicializa el recorrido en el primer elemento de la región de datos.
_start:
    xor rcx, rcx
; Mantiene RCX como índice del candidato aún no examinado.
buscar:
    cmp rcx, longitud
    ; Termina al agotar el arreglo, antes de leer fuera de sus límites.
    jae no_encontrado
    mov rax, [numeros + rcx * 8]
    cmp rax, [objetivo]
    je encontrado
    inc rcx
    jmp buscar
; Comunica una búsqueda exitosa al sistema operativo mediante el código de salida cero.
encontrado:
    mov eax, 60
    xor edi, edi
    syscall
; Comunica ausencia mediante un código de salida distinto de cero.
no_encontrado:
    mov eax, 60
    mov edi, 1
    syscall

; Salida esperada: sin texto; código de salida 0.
