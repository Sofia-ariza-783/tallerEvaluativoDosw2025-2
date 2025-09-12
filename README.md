# 📝 Taller Evaluativo Dosw 2025-2 ̗̀➛
### ╰┈➤ Nombre: Sofia Nicolle Ariza Goenaga 。。。✏️

## Diagramas
- **Diagrama de contexto:**

![img.png](img.png)

- **Diagrama de casos de uso:**

![img_1.png](img_1.png)
- **Diagrama de Clases:**

![img_2.png](img_2.png)

## Patrones
- **Observer:** Se incluyo este patron para manejar las interacciones de los agentes,
pues ambos tenian que reaccionar a los mismos cambios del sistema y reaccionar en conse-
cuencia. Era el patron más acertado para captar las notificaciones del sistema y cumplir 
con los requisitos dados.

## Documento de requisitos
| Codigo              | TEVA-01                                                                                                                                                            |
  |---------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------|
  | Nombre              | Actualizar el stock de un producto.                                                                                                                                |
  | Descripcion         | A traves de la consola el ACTOR podra interactuar con el sistema para obtener la informacion de los productos y actualizar el stock de los mismos                  |
  | Como se ejecutara   | La funcionalidad es accesible a traves de la consola al interactuar con el Stock manager System                                                                    |
  | Actor Principal     | Administrador del sistema de stock                                                                                                                                 |
  | Precondiciones      | ninguna                                                                                                                                                            |
  
 | Codigo              | TEVA-02                                                                                                                                                            |
  | ------------------- | ----------------------------------------------------------------------------------------------------------------------------                                       |
  | Nombre              | Agregar nuevos productos                                                                                                                                           |
    | Descripcion         | A traves del sistema de stock el ACTOR podra agregar nuevos productos y llevar el registro de stock de cada uno                                                    |
    | Como se ejecutara   | La funcionalidad es accesible atraves de la consola al interactuar con el Stock manager System siguiendo el flujo adecuado                                         |
    | Actor Principal     | Administrador del sistema de stock                                                                                                                                 |
    | Precondiciones      | ninguna                                                                                                                                                            |
 
| Codigo              | TEVA-03                                                                                                                                                            |
    | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
    | Nombre              | Recibir el informe de stock del producto                                                                                                                           |
    | Descripcion         | Por medio de la consola el sistema le informara la cantidad actual de producto, despues de una actualizacion o una adicion a los producos que maneja el sistema.   |
    | Como se ejecutara   | Esta funcionalidad se ejecutara automaticamente despues de añadir o actualizar el stock de un producto.                                                            |
    | Actor Principal     | Administrador del sistema de stock                                                                                                                                 |
    | Precondiciones      | Ejecutar una actualizacion o añadir un nuevo producto en el sistema.                                                                                               |

| Codigo              | TEVA-04                                                                                                            |
     | ------------------- |--------------------------------------------------------------------------------------------------------------------|
     | Nombre              | Recibir una alerta por niveles bajos de stock                                                                      |
     | Descripcion         | Por medio de la consola el sistema informara de niveles bajos de stock despues de añadir o actualizar un producto. |
     | Como se ejecutara   | Esta funcionalidad se ejecutara automaticamente despues de añadir o actualizar el stock de un producto.            |
     | Actor Principal     | Administrador del sistema de stock                                                                                 |
     | Precondiciones      | Ejecutar una actualizacion o añadir un nuevo producto en el sistema.                                               |

## Division y estimacion de tareas

| Tarea                                                                                | Tipo    | Tiempo estimado |
|--------------------------------------------------------------------------------------|---------|-----------------|
| Desarrollar un sistema de manejo de stock de productos                               | EPICA   | 3               |
| Diseño del sistema y su estructura                                                   | FEATURE | 1               |
| Implementacion de un sistema para añadir productos                                   | FEATURE | 1               |
| Implementacion de un sistema para actualizar productos                               | FEATURE | 1               |
| Implementacion de los agentes observadores que respondan de acuerdo a su naturaleza. | FEATURE | 1               |

## Prueba de aceptacion
![img_3.png](img_3.png)

## Pruebas Unitarias
- Se hicieron pruebas unitarias para cada de una de las clases principales del sistema:
    - StockManagerSystem
    - StockAgent
    - LowStockAgent
    - Product
![img_4.png](img_4.png)

### Cobertura Jacoco
![img_5.png](img_5.png)
### Cobertura SonarQube
![img_6.png](img_6.png)

## Commandos necesarios
- main

      mvn clean install

      mvn clean spring-boot:run

- test

      mvn clean test