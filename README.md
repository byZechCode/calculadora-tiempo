# Calculadora de Tiempo

Aplicación por consola en Java que permite realizar conversiones y operaciones básicas con unidades de tiempo.
Proyecto de la actividad práctica colaborativa sobre Git y GitHub (Ejercicio 8).

## Integrantes y roles

| Integrante | Rol | Rama | Funcionalidad |
|---|---|---|---|
| Carlos Guerra | Integrador / Dev 1 | feature/horas-a-minutos | Horas a minutos |
| Brayan Ibañez | Dev 2 | feature/minutos-a-segundos | Minutos a segundos |
| Isacc Jaraba | Dev 3 | feature/dias-a-horas | Días a horas |
| Sayi Perez | Dev 4 | feature/sumar-minutos | Sumar minutos a una hora |

El Integrador creó el repositorio público, agregó a los colaboradores, subió el proyecto base y protegió la rama `main`
(sin commits directos, Pull Request obligatorio y mínimo 1 aprobación).

## Funcionalidades

1. Convertir horas a minutos
2. Convertir minutos a segundos
3. Convertir días a horas
4. Sumar minutos a una hora (formato HH:mm)

## Estructura del proyecto

```
calculadora-tiempo/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── CalculadoraTiempo.java
    └── CalculadoraTiempoCli.java
```

## Instrucciones de ejecución

Requisitos: JDK 17 o superior.

    git clone https://github.com/byZechCode/calculadora-tiempo.git
    cd calculadora-tiempo
    javac -d out src/Main.java src/CalculadoraTiempo.java src/CalculadoraTiempoCli.java
    java -cp out Main

## Evidencias del flujo colaborativo

Cada funcionalidad se desarrolló en una rama propia, pasó por Pull Request con revisión y aprobación de otro
compañero, se mezcló en `main` y su rama remota fue eliminada.

- Repositorio: https://github.com/byZechCode/calculadora-tiempo
- PR #1 (horas a minutos): https://github.com/byZechCode/calculadora-tiempo/pull/1
- PR #2 (minutos a segundos): https://github.com/byZechCode/calculadora-tiempo/pull/2
- PR #3 (días a horas): https://github.com/byZechCode/calculadora-tiempo/pull/4
- PR #4 (sumar minutos): https://github.com/byZechCode/calculadora-tiempo/pull/6
