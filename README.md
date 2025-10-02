# Proyecto de Refactorización con SOLID en Java

**Java Developer 22 - Kodigo**

**Autores:**
- **Hugo Jovel**
- **Andrea Álvarez**

Este proyecto incluye dos versiones del código:
1. **Legacy**: Código original con violaciones a los principios SOLID.
2. **Refactorizado**: Código corregido aplicando los 5 principios SOLID.

---

## 📌 Principios SOLID aplicados y justificación de cambios

### 1. SRP (Single Responsibility Principle)
**Problema en Legacy:**
- La clase `InvoiceServiceLegacy` hacía demasiadas cosas: cálculo de impuestos, persistencia en base de datos, generación de PDF y notificaciones.

**Refactor:**
- Se creó la clase `Invoice` únicamente para representar la factura y sus ítems.
- La lógica de impuestos se movió a `TaxPolicy` y sus implementaciones (`IVATax`, `ISRTax`).
- La persistencia se maneja en `InvoiceRepository` (ejemplo: `InMemoryInvoiceRepository`).
- La generación de PDF se hace con `PdfGenerator` (`SimplePdfGenerator`).
- Las notificaciones se manejan con `EmailNotifier`.

👉 Con esto cada clase tiene **una sola responsabilidad**.

---

### 2. OCP (Open/Closed Principle)
**Problema en Legacy:**
- Para agregar un nuevo tipo de impuesto había que modificar `calculateTotal` en `InvoiceServiceLegacy`.

**Refactor:**
- Se introdujo la interfaz `TaxPolicy` y sus implementaciones (`IVATax`, `ISRTax`).
- Si se necesita un nuevo impuesto, se crea una nueva clase que implemente `TaxPolicy` sin modificar el código existente.

👉 El sistema está **abierto a extensión pero cerrado a modificación**.

---

### 3. LSP (Liskov Substitution Principle)
**Problema en Legacy:**
- `PinguinoLegacy` extendía de `AveLegacy` pero sobrescribía `volar()` lanzando una excepción.
- Esto rompía la sustitución de tipos, ya que no se podía tratar un `PinguinoLegacy` como un `AveLegacy`.

**Refactor:**
- Se definió `Bird` como interfaz general.
- Se creó `Flyable` para aves que vuelan (ej: `Eagle`).
- `Penguin` implementa `Bird` pero no `Flyable`.

👉 Ahora los subtipos **pueden sustituir a sus supertipos sin problemas**.

---

### 4. ISP (Interface Segregation Principle)
**Problema en Legacy:**
- La interfaz `NotifierFat` obligaba a implementar métodos de SMS y Push aunque no se usaran.

**Refactor:**
- Se dividió en interfaces más pequeñas: `EmailNotifier` y `SmsNotifier`.
- La implementación `SimpleEmailNotifier` solo se encarga de enviar emails.

👉 Ninguna clase se ve obligada a implementar métodos que no necesita.

---

### 5. DIP (Dependency Inversion Principle)
**Problema en Legacy:**
- `InvoiceServiceLegacy` dependía de implementaciones concretas (`MySQLRepository`, `EmailAndSmsNotifier`).

**Refactor:**
- `InvoiceService` depende de abstracciones (`TaxPolicy`, `InvoiceRepository`, `EmailNotifier`, `PdfGenerator`).
- Las dependencias se inyectan desde afuera (ej: en `DemoApp`).

👉 El código depende de **abstracciones y no de implementaciones concretas**.

---

## 📂 Estructura del proyecto

```
src/main/java/com/example/
 ├── legacy/        # Código original con problemas
 └── solid/         # Código refactorizado con SOLID
src/test/java/com/example/solid/
 └── InvoiceServiceTest.java   # Pruebas unitarias
```

---

## 🚀 Ejecución

1. Importar el proyecto como Maven en tu IDE.
2. Ejecutar pruebas con:
   ```bash
   mvn test
   ```
3. Ejecutar la demo:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.solid.DemoApp"
   ```

---

## ✅ Beneficios obtenidos
- Código modular y mantenible.
- Facilidad para agregar nuevos impuestos, repositorios o tipos de notificación.
- Mejor separación de responsabilidades.
- Cumplimiento completo de SOLID.
