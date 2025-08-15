# Voto Electrónico

Este proyecto es un ejemplo sencillo de un sistema de conteo de votos electrónicos en Java.

## ¿Cómo funciona el código?

El código principal se encuentra en [src/Main.java](src/Main.java). A continuación se explica paso a paso:

### 1. Estructura de datos

- Se utiliza un `HashMap` para almacenar la cantidad de votos de cada candidato.  
  Ejemplo:  
  ```java
  Map<String, Integer> votes = new HashMap<>();
  ```

### 2. Simulación de votos

- Los votos se simulan con un arreglo de cadenas (`String[] inputVotes`).  
  Cada elemento representa un voto con el formato:  
  ```
  "Candidato X 1"
  ```
  Donde `X` puede ser A, B o C, y el `1` indica que es un voto válido.

### 3. Procesamiento de votos

- El programa recorre cada voto del arreglo.
- Divide la cadena en partes usando `split(" ")`.
- Verifica que el formato sea correcto (3 partes y que la última sea "1").
- Si es válido:
  - Suma 1 al contador del candidato correspondiente en el `HashMap`.
  - Muestra un mensaje indicando que el voto fue registrado.
- Si no es válido:
  - Muestra un mensaje de rechazo.

### 4. Escrutinio (Conteo final)

- Al terminar de procesar los votos, imprime el resultado final.
- Los candidatos se muestran en orden alfabético.
- El formato de salida es:
  ```
  Candidato A,5
  Candidato B,3
  Candidato C,2
  ```
  Donde el número indica la cantidad de votos recibidos.

### 5. Ejecución

- El código está listo para ejecutarse tal como está, ya que los votos están simulados en el arreglo.
- No es necesario ingresar datos manualmente.

## ¿Cómo se procesan los inputs en el código?

El procesamiento de los inputs (votos) en el código sigue estos pasos:

1. **Lectura de votos:**  
   Los votos están almacenados en el arreglo `inputVotes`, donde cada elemento es una cadena con el formato `"Candidato X 1"`.

2. **Filtrado y validación:**  
   El programa recorre cada voto y lo divide en partes usando `split(" ")`.  
   - Si la cadena tiene exactamente 3 partes y la última parte es `"1"`, el voto se considera válido.
   - Si no cumple estas condiciones, el voto es rechazado y se muestra un mensaje indicando el motivo.

3. **Uso de los votos válidos:**  
   Para cada voto válido:
   - Se obtiene el nombre del candidato concatenando las dos primeras partes.
   - Se actualiza el conteo de votos en el `HashMap` llamado `votes`, sumando 1 al candidato correspondiente.
   - Se imprime un mensaje confirmando el registro del voto.
