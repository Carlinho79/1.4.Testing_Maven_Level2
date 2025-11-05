# 🧪 Nivel 1 — Testing con JUnit 5 y Maven
### 📚 Descripción general

En este nivel se implementan tres ejercicios de testing unitario utilizando JUnit 5, con el objetivo de practicar pruebas automatizadas sobre clases Java que modelan funcionalidades básicas (gestión de biblioteca y cálculo de DNI).

El proyecto está configurado con Maven como gestor de dependencias y estructura estándar src/main/java y src/test/java.

### ⚙️ Dependencias principales
```xml
<dependencies>
    <!-- JUnit 5 -->
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.10.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
````
## 🧠 Ejercicio 1 — Gestión de una biblioteca

### 📄 Clase: Library.java
Implementa una clase que gestiona una colección de libros (List<String>) con las siguientes operaciones:
* Añadir libros sin duplicados y ordenados alfabéticamente.
* Obtener la lista completa o un libro específico por posición.
* Añadir un libro en una posición concreta.
* Eliminar un libro por título.

### 🧪 Test: LibraryTest.java
Se verifican los siguientes aspectos:
* La lista no es nula tras crear la biblioteca.
* El tamaño es correcto tras añadir o eliminar libros.
* No se permiten duplicados.
* El orden alfabético se mantiene.
* Se puede recuperar un libro por índice.

### 📸 Ejemplo de aserción:
```java
assertEquals(4, library.size());
assertEquals("El Aleph", library.getBook(1));
````


## 🧮 Ejercicio 2 — Cálculo de letra del DNI

### 📄 Clase: DNI.java
Implementa el algoritmo estándar:
```ìni
letra = "TRWAGMYFPDXBNJZSQVHLCKE".charAt(numeroDni % 23)
````
Lanza una excepción si el número no está entre 0 y 99.999.999.

### 🧪 Test: DNITest.java
Se utiliza un test parametrizado (@ParameterizedTest) para validar 10 casos predefinidos de número → letra.
#### 📸 Ejemplo de parámetro:
```java
@CsvSource({
  "12345678, Z",
  "00000000, T",
  "99999999, R"
})
````
También se prueba la excepción IllegalArgumentException para valores fuera de rango.


## 🖥️ Ejercicio 3 — Aplicación principal (opcional)

### 📄 Clase: Main.java
Permite al usuario introducir un número de DNI por consola y calcula su letra.
#### ▶️ Ejecución
Para ejecutar los tests con Maven:
```bash
mvn test
````
Para ejecutar el programa principal:
```bash
mvn compile exec:java -Dexec.mainClass="level1.exercise2.app.Main"
````

## ✅ Conclusión
Este nivel demuestra:
* Dominio del framework JUnit 5.
* Uso de tests parametrizados.
* Validación de excepciones y listas.
* Aplicación del principio TDD (Test Driven Development) en proyectos Java con Maven.

## 📁 Estructura de carpetas
```bash
nivel1_junit_maven/
 ├── pom.xml
 ├── src/
 │   ├── main/java/level1/exercise1/... (Library, DNI, Main)
 │   └── test/java/level1/exercise1/... (LibraryTest, DNITest)
 └── README.md
````

## 👩‍💻 Autor
**Nom:** *Carlos Alberto Garzón Bedoya*  
**Curs:** Java Backend - IT Academy  
**Sprint:** 1. Tasca 4 — Testing

