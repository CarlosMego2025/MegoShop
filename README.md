# MegoShop - Sistema de Ventas Modular

## Descripción
Sistema de ventas en línea desarrollado en Java con Swing, aplicando principios SOLID, patrones GoF y GRASP.

## Características
- ✅ Gestión completa de productos, categorías y clientes
- ✅ Sistema de pedidos con carrito de compras
- ✅ Múltiples estrategias de cálculo de precios
- ✅ Generación de reportes (PDF/Excel)
- ✅ Persistencia en memoria con patrones Repository
- ✅ Interfaz gráfica completa con Swing

## Patrones Implementados

### SOLID (Todos aplicados)
1. **SRP**: Cada clase tiene una única responsabilidad
2. **OCP**: Sistema extensible sin modificar código existente
3. **LSP**: Subtipos sustituibles por sus supertipos
4. **ISP**: Interfaces específicas por cliente
5. **DIP**: Dependencia de abstracciones, no implementaciones

### Patrones GoF
#### Creacionales (2+)
1. **Factory Method**: `PedidoFactory` para crear pedidos
2. **Builder**: `ReporteVentasBuilder` para construir reportes complejos

#### Estructurales (2+)
3. **Facade**: `ReporteFacade` para simplificar la generación de reportes
4. **Adapter**: `ProductoTableAdapter` para adaptar productos a JTable

#### Comportamiento (2+)
5. **Strategy**: `CalculoPrecioStrategy` para diferentes estrategias de precio
6. **Observer**: `CarritoSubject/Observer` para actualización de UI en tiempo real

### GRASP (3+)
1. **Controller**: `PedidoService` coordina el flujo de pedidos
2. **Information Expert**: `Pedido` calcula sus propios totales
3. **Low Coupling**: Arquitectura por capas con dependencias mínimas
4. **High Cohesion**: Cada módulo tiene responsabilidades relacionadas

## Instalación y Ejecución

### Requisitos
- Java 17 o superior
- Apache Maven 3.6+
- IDE recomendado: Apache NetBeans

### Ejecutar en NetBeans
1. Clonar o descargar el proyecto
2. Abrir en NetBeans como proyecto Maven
3. Ejecutar `Main.java`

### Ejecutar desde línea de comandos
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.megoshop.Main"
