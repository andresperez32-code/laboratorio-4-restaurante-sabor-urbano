# Restaurante Sabor Urbano

Aplicación web de gestión de menú, clientes y pedidos para el Laboratorio 4 de Técnicas de Programación. Permite mantener categorías y productos, registrar clientes, crear pedidos con varios productos y cantidades, calcular subtotales y total en el navegador y validar de nuevo los datos en el servidor. El estado de cada pedido se puede actualizar durante su atención.

## Integrantes

- Jeifher Fuentes
- Andrés Pérez

## Documentación

- [Diagrama de clases](docs/diagrama-clases.png)
- [Modelo de base de datos](docs/modelo-base-datos.png)
- [Historias de usuario adicionales](docs/historias-usuario-adicionales.md)

## Tecnologías

- Java 17 y Spring Boot 3.4.2
- Spring MVC, Spring Data JPA y Jakarta Validation
- Thymeleaf, HTML5, CSS3, JavaScript y Bootstrap 5
- MySQL 8.4
- Maven

## Requisitos

- JDK 17 o superior
- Maven 3.9 o superior
- Docker Desktop con Docker Compose (o una instancia local de MySQL 8)

## Ejecución local

1. Inicia la base de datos:

   ```bash
   docker compose up -d
   ```

2. Inicia la aplicación desde la carpeta del proyecto:

   ```bash
   mvn spring-boot:run
   ```

3. Abre <http://localhost:8080>.

La aplicación usa por defecto `jdbc:mysql://localhost:3306/sabor_urbano`, usuario `root` y contraseña `root`, que coinciden con el servicio de desarrollo de Docker Compose. Para otra configuración, define `DB_URL`, `DB_USER` y `DB_PASSWORD` antes de iniciar Spring Boot. Hibernate crea y actualiza las tablas con `ddl-auto=update`; para producción se debe reemplazar por migraciones versionadas.

En el primer inicio se cargan cuatro categorías, tres productos de ejemplo y un cliente de demostración. Cambia la contraseña de MySQL antes de exponer el servicio fuera de tu computador.

### Abrir desde IntelliJ IDEA

1. Selecciona **File → Open** y elige la carpeta del proyecto que contiene `pom.xml`.
2. Configura un SDK de proyecto Java 17 o superior y acepta la importación de Maven.
3. Inicia MySQL con `docker compose up -d` desde la terminal integrada.
4. Ejecuta `RestauranteApplication` con el botón Run, o lanza `spring-boot:run` desde la ventana Maven.
5. Abre <http://localhost:8080> en el navegador.

## Funciones

- **Categorías:** crear, consultar, editar y desactivar. Incluye las categorías Entradas, Platos fuertes, Bebidas y Postres.
- **Productos:** crear, consultar, editar y marcar como no disponibles. Cada producto tiene una categoría y un precio mayor que cero.
- **Clientes:** crear, consultar, editar y eliminar cuando no tienen pedidos asociados.
- **Pedidos:** seleccionar un cliente, añadir uno o más productos, ingresar cantidades positivas y consultar detalle, fecha, valor y estado.
- **Estados:** Pendiente, En preparación, Listo, Entregado y Cancelado.
- **Validación:** campos obligatorios, correo, cantidades, disponibilidad y precios se validan en servidor; la interfaz también presenta validaciones y cálculo instantáneo.

## Estructura MVC

```text
src/main/java/co/saborurbano/restaurante/
  config/       conversor de categoría y datos de demostración
  controller/   rutas y coordinación de vistas
  model/        entidades JPA y estados
  repository/   persistencia Spring Data
  service/      reglas transaccionales de pedidos
src/main/resources/
  templates/    vistas Thymeleaf
  static/       CSS y JavaScript
```

## Modelo de base de datos

```mermaid
erDiagram
  CATEGORIAS ||--o{ PRODUCTOS : clasifica
  CLIENTES ||--o{ PEDIDOS : realiza
  PEDIDOS ||--|{ DETALLE_PEDIDO : contiene
  PRODUCTOS ||--o{ DETALLE_PEDIDO : aparece_en
  CATEGORIAS { bigint id PK string codigo UK string nombre string descripcion boolean estado }
  PRODUCTOS { bigint id PK string codigo UK string nombre string descripcion bigint categoria_id FK decimal precio boolean disponible }
  CLIENTES { bigint id PK string identificacion UK string nombre string telefono string correo }
  PEDIDOS { bigint id PK string numero UK bigint cliente_id FK datetime fecha string estado decimal total }
  DETALLE_PEDIDO { bigint id PK bigint pedido_id FK bigint producto_id FK int cantidad decimal precio_unitario decimal subtotal }
```

## Diagrama de clases

```mermaid
classDiagram
  class Category {+Long id +String code +String name +String description +boolean active}
  class Product {+Long id +String code +String name +String description +BigDecimal price +boolean available}
  class Customer {+Long id +String identification +String name +String phone +String email}
  class RestaurantOrder {+Long id +String number +LocalDateTime createdAt +OrderStatus status +BigDecimal total}
  class OrderItem {+Long id +int quantity +BigDecimal unitPrice +BigDecimal subtotal}
  class OrderStatus {<<enumeration>> PENDIENTE EN_PREPARACION LISTO ENTREGADO CANCELADO}
  Category "1" --> "0..*" Product
  Customer "1" --> "0..*" RestaurantOrder
  RestaurantOrder "1" *-- "1..*" OrderItem
  Product "1" --> "0..*" OrderItem
  RestaurantOrder --> OrderStatus
```

## Historias de usuario adicionales

**HU06 — Consultar pedidos por estado**  
Como empleado del restaurante, quiero reconocer el estado actual de cada pedido en el listado, para priorizar la preparación y entrega de las órdenes.

**HU07 — Proteger el historial de pedidos**  
Como administrador, quiero que el sistema conserve el detalle y el precio aplicado a cada pedido aunque el producto deje de estar disponible, para consultar correctamente las ventas anteriores.

## Notas para la demostración

1. Registra un pedido de demostración usando el cliente inicial y los productos de ejemplo.
2. Explica que el subtotal se calcula como cantidad por precio unitario y el total como suma de líneas.
3. Cambia el estado del pedido y muestra el detalle persistido.
4. Para las restricciones de negocio, intenta guardar un pedido vacío o con cantidad cero y desactiva un producto antes de registrar otro pedido.

## Repositorio GitHub

Una vez creado el repositorio remoto del equipo, conecta la URL con `git remote add origin <URL>` y publica la rama principal con `git push -u origin main`.
