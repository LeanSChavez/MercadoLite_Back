# MercadoLite — Backend (Kotlin + Spring Boot)

> **Nota sobre este repositorio:** Este proyecto es una copia pública del desarrollo realizado en equipo dentro de un repositorio privado universitario para la materia **Algoritmos 3** en la **Universidad Nacional de San Martín (UNSAM)**. Se publica con fines de portfolio para mostrar la arquitectura, el modelado de dominio y las buenas prácticas aplicadas.
>
> 🔗 **Repositorio Frontend:** [MercadoLite_Front](https://github.com/LeanSChavez/MercadoLite_Front)

---

## ¿Qué es MercadoLite Backend?

**MercadoLite Backend** es la API REST encargada de gestionar la lógica de negocio, validaciones y persistencia en memoria de pedidos, envíos y transportistas. Expone endpoints consumidos por la aplicación cliente (SPA en React) siguiendo los estándares HTTP (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`) y manejando respuestas estructuradas con sus respectivos códigos de estado (`200`, `201`, `400`, `404`, `500`).

### Funcionalidades principales
* **Gestión integral de envíos:** Alta de envíos asociados a pedidos y transportistas, consulta paginada, filtrado por estado operativo y transiciones de estado (`Pendiente`, `En camino`, `Demorado`, `Entregado`).
* **Administración de pedidos y transportistas:** Consulta de pedidos pendientes o listos para envío, y gestión completa de la flota de transportistas.
* **Dashboard de métricas:** Endpoint dedicado (`DashboardController`) para consolidar indicadores y resúmenes operativos en tiempo real.
* **Carga inicial de datos (Bootstrap):** Inicialización automática de datos de prueba (`EnvioBootstrap`, `PedidosBootstrap`, `TransportistaBootstrap`) al levantar el servidor para facilitar el desarrollo y las pruebas manuales.

---

## Stack Tecnológico

* **Lenguaje:** Kotlin
* **Framework:** Spring Boot (Spring Web / REST)
* **Build Tool:** Gradle
* **Testing:** Kotest, Mocks & Stubs
* **Calidad y Automatización:** Git, GitHub Actions (CI/CD)

---

## Arquitectura del Proyecto

El proyecto implementa una **arquitectura en capas** bien delimitada (`Controller` $\rightarrow$ `Service` $\rightarrow$ `Repository`), desacoplando los modelos de dominio internos de los objetos de transferencia expuestos en la API:

```text
src/main/kotlin/ar/edu/unsam/algo3/
├── bootstrap/                  # Carga inicial de datos al iniciar la aplicación
│   ├── EnvioBootstrap.kt
│   ├── PedidosBootstrap.kt
│   └── TransportistaBootstrap.kt
├── controller/                 # Controladores REST (endpoints, parámetros y status HTTP)
│   ├── DashboardController.kt
│   ├── EnvioController.kt
│   ├── PedidoController.kt
│   ├── PedidoParaEnvioController.kt
│   └── TransportistaController.kt
├── domain/                     # Entidades y reglas de negocio puras
│   ├── Envio.kt
│   ├── Pedido.kt
│   └── Transportista.kt
├── dtos/                       # Data Transfer Objects (contratos de entrada/salida y paginación)
│   ├── DashboardObject.kt
│   ├── EnvioPageObject.kt
│   ├── PageDTO.kt
│   ├── PedidoParaEnvioDTO.kt
│   ├── PedidoPendienteDTO.kt
│   └── TransportistaDTO.kt
├── repository/                 # Capa de persistencia genérica y repositorios específicos
│   ├── Entidad.kt
│   ├── GenericRepository.kt
│   ├── EnvioRepository.kt
│   ├── PedidoRepository.kt
│   └── RepositoryConstants.kt
├── service/                    # Lógica de aplicación, validaciones y orquestación
└── ProyectoApplication.kt      # Punto de entrada de Spring Boot
```

---

## Aprendizajes y Decisiones Técnicas Clave

* **Repositorios Genéricos con Kotlin Generics (`GenericRepository<T : Entidad>`):** Diseño de una abstracción base reutilizable mediante tipos genéricos acotados (`Entidad`), centralizando operaciones CRUD, generación de IDs, búsquedas y control de consistencia sin duplicar código entre entidades.
* **Paginación y DTOs especializados (`PageDTO`):** Implementación de respuestas paginadas estructuradas para evitar sobrecargar la red en listados extensos, separando las entidades de dominio (`Envio`, `Pedido`) de las vistas de transferencia (`EnvioPageObject`, `PedidoPendienteDTO`).
* **Programación Orientada a Objetos y Patrones de Diseño:** Encapsulamiento de las reglas de negocio y validaciones de transición de estados dentro de las propias entidades del dominio, evitando modelos anémicos.
* **Testing Unitario e Integración Continua (CI/CD):** Cobertura de reglas de negocio y servicios mediante pruebas unitarias automatizadas con **Kotest**, ejecutadas automáticamente en **GitHub Actions** como barrera de calidad ante cada Pull Request.

---

## Instalación y Ejecución Local

1. **Clonar el repositorio:**
   ```bash
   git clone git@github.com:LeanSChavez/MercadoLite_Back.git
   cd MercadoLite_Back
   ```

2. **Compilar y ejecutar el servidor:**
   ```bash
   ./gradlew bootRun
   ```
   *(Por defecto la API queda disponible en `http://localhost:9000`).*
