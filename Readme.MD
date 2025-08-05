# Sistema de Registro Académico

### Realizado por: Brandon Collaguazo

---
### Definición

Este proyecto es un pequeño sistema de registro
académico destinado para instituciones educativas.

Permite el registro y gestionar diferentes asignaturas:
teóricas, prácticas y mixtas, donde cada tipo de asignatura
calcula su carga horaria semanal de forma diferente.
El sistema utiliza una interfaz gráfica de usuario simple
para interactuar con el usuario.

El proyecto fue desarrollado como una demostración de los
principios y patrones de POO:
- Encapsulamiento, herencia y polimorfismo.
- Patrón de diseño MVC.
- Patrón de diseño DAO en memoria.
- Interfaz gráfica con Swing (Java).
---
### 🏗️ Arquitectura del Proyecto

La estructura del proyecto sigue el patrón de diseño 
MVC (Modelo-Vista-Controlador), con una clara separación 
de responsabilidades:
- **models:** Contiene las clases del modelo de datos
  (Asignatura, AsignaturaTeorica, AsignaturaPractica, 
AsignaturaMixta).
Aquí reside la lógica del negocio y el polimorfismo para
el cálculo de la carga horaria.
- **dao:** Implementa el patrón DAO para gestionar el
acceso a los datos. AsignaturaDAOMemoria simula una base
de datos utilizando una lista de memoria.
- **views:** Contiene las clases que construyen la interfaz
gráfica. Se encarga de la presentación de los datos y la
captura de las interacciones.
- **controllers:** Actúa como el intermediario entre la vista
y el modelo. Contiene la lógica para manejar eventos de la GUI,
actualizar el modelo y mostrar los resultados en la vista.

![Arquitectura del Proyecto](Arquitectura.PNG)

---
### 🖼️ Diagrama UML

![Diagrama UML](Diagrama.png)

---
### 🚀 Resultados

![Ejecución](Ejecucion.PNG)