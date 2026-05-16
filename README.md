# F1 Manager — Simulador de gestión de equipos y carreras

Aplicación de escritorio en Java que permite registrar equipos de Fórmula 1, corredores, asignar un piloto titular por equipo y simular carreras generando reportes en formato CSV.

## Arquitectura del sistema

El proyecto sigue un modelo por capas **sencillo** (orientado a un curso de POO), organizado en el paquete `io.github.fabriqa27.f1manager`:

| Componente | Responsabilidad |
|------------|-----------------|
| **`F1ManagerApplication`** | Punto de entrada y capa de presentación: menú con `JOptionPane`, validación de entradas y orquestación de casos de uso. |
| **`Equipo`** | Agregado de dominio: identidad, presupuesto, performance, lista de corredores y corredor principal. |
| **`Corredor`** | Entidad: atributos del piloto y cálculo de velocidad para la simulación. |
| **`Carrera`** | Caso de uso de simulación: recibe equipos, calcula tiempos por vuelta y ordena el podio. |
| **`GestorReportes`** | Persistencia ligera: exportación de datos a archivos CSV en el directorio de salida configurado. |

```mermaid
flowchart LR
    subgraph ui [Presentación]
        App[F1ManagerApplication]
    end
    subgraph dom [Dominio]
        Equipo[Equipo]
        Corredor[Corredor]
        Carrera[Carrera]
    end
    subgraph infra [Infraestructura]
        CSV[GestorReportes]
    end
    App --> Equipo
    App --> Corredor
    App --> Carrera
    App --> CSV
    Carrera --> Equipo
    Carrera --> Corredor
    Equipo --> Corredor
```

## Requisitos

- **JDK 21** o compatible.
- **Apache Maven 3.9+** (recomendado).

## Compilación con Maven

Desde la raíz del repositorio:

```bash
mvn clean compile
```

Empaquetado con **JAR ejecutable** (plugin Shade, incluye manifiesto con clase principal):

```bash
mvn clean package
```

Tras `package`, el JAR listo para distribuir suele llamarse `f1-manager-1.0-SNAPSHOT.jar` dentro de `target/` (el artefacto sombreado reemplaza al JAR original del módulo).

## Ejecución

Con Maven (usa `exec.mainClass` del `pom.xml`):

```bash
mvn exec:java
```

O directamente con el JAR generado por Shade (ajusta la versión si cambia el `pom.xml`):

```bash
java -jar target/f1-manager-1.0-SNAPSHOT.jar
```

**Nota:** Los archivos `equipos.csv`, `corredores.csv` y `carreras.csv` se crean o actualizan en el **directorio de trabajo actual** del proceso (desde donde ejecutas el comando), salvo que en código se use `GestorReportes.setDirectorioSalida(Path)`.

## Pruebas automatizadas

```bash
mvn test
```

Las pruebas usan **JUnit 5** y cubren lógica de dominio y generación de CSV en un directorio temporal.

## Estructura de carpetas (Maven estándar)

```
src/main/java/io/github/fabriqa27/f1manager/   # Código fuente
src/test/java/io/github/fabriqa27/f1manager/   # Pruebas unitarias
pom.xml
```

El `groupId` Maven es `io.github.fabriqa27`, alineado con el usuario de GitHub **Fabriqa27** (el identificador en paquetes Java va en minúsculas: `fabriqa27`). Convención recomendada: [About supported package ecosystems](https://docs.github.com/en/packages/learn-github-packages/about-github-packages-supported-clients-and-formats).

## Datos de ejemplo

En el repositorio pueden existir CSV de ejemplo (`equipos.csv`, `corredores.csv`, `carreras.csv`). La aplicación **no los importa** en la versión actual; solo los **exporta** al usar el programa.

## Licencia y autor

Indique aquí la licencia del proyecto y sus datos de contacto o enlaces a su portafolio profesional.
