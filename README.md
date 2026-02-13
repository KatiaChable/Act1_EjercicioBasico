### Sistema de Urna Electoral en Java
## Descripción

Este proyecto implementa un sistema básico de simulación de una urna electoral utilizando programación orientada a objetos en Java.

El programa permite:
- Definir la cantidad de candidatos desde teclado.
- Registrar votos ingresando el número del candidato.
- Finalizar la votación ingresando 0.
- Calcular y mostrar el porcentaje de votos obtenidos por cada candidato.
- El desarrollo se realizó utilizando estructuras dinámicas (ArrayList) y separación de responsabilidades en clases.

## Clases del proyecto
El repositorio contiene las siguientes clases:

# Urna.java
- Clase que contiene la lógica del sistema:
- Almacena los votos en un ArrayList<Integer>.
- Registra los votos de cada candidato.
- Calcula el total de votos.
- Muestra los resultados y porcentajes.

# App.java
Clase principal que:
- Solicita al usuario la cantidad de candidatos.
- Captura los votos desde teclado
- Finaliza la votación al ingresar 0
- Muestra los resultados llamando a los métodos de la clase Urna