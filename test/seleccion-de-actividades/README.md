# Selección de Actividades (Activity Selection Problem)

## Descripción
Implementación del problema clásico de **Selección de Actividades** usando un **Algoritmo Greedy (Voraz)**. El objetivo es seleccionar el máximo número de actividades que no se solapen en el tiempo.

## Complejidad
- **Tiempo**: O(n log n) - principalmente por el ordenamiento
- **Espacio**: O(n)

## Algoritmo Greedy

### Estrategia
El algoritmo sigue la estrategia greedy de **seleccionar siempre la actividad que termina primero**. Esta estrategia garantiza la solución óptima.

### Pasos
1. **Ordenar** las actividades por tiempo de finalización (O(n log n))
2. **Seleccionar** la primera actividad (la que termina primero)
3. **Iterar** sobre las actividades restantes:
   - Si la actividad actual no se solapa con la última seleccionada, seleccionarla
   - Continuar hasta procesar todas las actividades

### ¿Por qué funciona?
La estrategia greedy funciona porque al seleccionar la actividad que termina primero, dejamos el máximo tiempo disponible para las siguientes actividades.

## Uso

```java
// Crear actividades
List<Actividad> actividades = new ArrayList<>();
actividades.add(new Actividad("Conferencia A", 1, 4));
actividades.add(new Actividad("Conferencia B", 3, 5));
actividades.add(new Actividad("Conferencia C", 0, 6));
actividades.add(new Actividad("Conferencia D", 5, 7));

// Seleccionar actividades
List<Actividad> seleccionadas = SeleccionActividades.seleccionarActividades(actividades);

// Imprimir resultado
System.out.println("Actividades seleccionadas: " + seleccionadas.size());
for (Actividad a : seleccionadas) {
    System.out.println(a);
}
```

## Compilar y Ejecutar

```bash
# Compilar
cd seleccion-de-actividades/src
javac *.java

# Ejecutar
java SeleccionActividades
```

## Aplicaciones
- Programación de aulas/salas de conferencias
- Planificación de horarios
- Asignación de recursos compartidos
- Optimización de uso de máquinas/servidores
- Gestión de proyectos

## Extensiones
- Actividades con pesos/beneficios (requiere programación dinámica)
- Múltiples salas/recursos disponibles
- Restricciones adicionales (prioridades, dependencias)

