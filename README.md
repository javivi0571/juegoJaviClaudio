# 🚀 Proyecto: NIGHT CLASS

**Miembros del Equipo:**
* [José Claudio Martín López]
* [Javi Rodríguez Camacho]

---

## 📖 Nuestra Historia (El "Skin")

**Temática del Juego:** Escape / Misterio en el Instituto.

**Premisa:**
> No sabes qué ha pasado. Justo cuando terminabas las clases te quedaste el último como siempre recogiendo tus cosas. Pero algo pasó. Lo último que recuerdas es que sentiste mucho frío y todo se volvió oscuro. Ahora estás en tu clase, pero es de noche y el instituto está cerrado. ¿Nadie te ha visto? ¿Por qué las limpiadoras no te han despertado?

**Objetivo:**
Descubrir qué ha pasado y encontrar una forma de salir del instituto.

---

## ⚙️ Estado del Proyecto (Fase 1: Motor Básico)

Esta primera versión del proyecto (Misión 1 / UD1-UD3) implementa el "núcleo" del motor de juego usando **programación procedural** (métodos estáticos) y **arrays**.

**Funcionalidad del Núcleo:**
* Bucle de juego principal (`while`).
* Mapa de habitaciones (Array `habitaciones[]`).
* Gestión de inventario (Array `inventario[]`).
* Gestión de objetos por sala (Matriz `objetosMapa[][]`).
* **Comandos implementados:** `ir derecha`, `ir izquierda`, `mirar`, `inventario`, `coger`, `ayuda` y `salir`.

**Tecnologías (Fase 1):**
* Java (JDK)
* Programación Procedural
* Arrays
* Git

## 🔜 Próximas Fases

* **Fase 2 (POO):** Refactorizar este código a Programación Orientada a Objetos (Clases `Habitacion`, `Jugador`, `Objeto`).
* **Fase 3 (Colecciones/Ficheros):** Cambiar los arrays del inventario por `ArrayLists` y añadir un sistema de **Guardar/Cargar Partida**.
* **Fase 4 (GUI/BBDD):** Crear una interfaz gráfica (GUI) y conectar a una base de datos para guardar progresos o logros.
