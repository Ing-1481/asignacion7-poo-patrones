Informe Técnico – Asignación No. 7
Materia: Programación Orientada a Objetos
Título: Implementación de Patrones de Diseño Singleton, Factory y Observer
Estudiante: Carlos Barrueta

1. Introducción
El presente informe describe de manera técnica la implementación de tres patrones de diseño fundamentales en un sistema de e-Commerce: Singleton, Factory y Observer. Se detallan las clases desarrolladas, su relación en el sistema, diagramas UML, fragmentos de código y resultados de la ejecución en NetBeans.

2. Arquitectura General del Proyecto
El proyecto sigue una estructura de paquetes en Java, organizada de la siguiente manera:


src/
 └── com.ecommerce
      ├── singleton
      │    └── ConfiguracionSistema.java
      ├── factory
      │    ├── FabricaEntidades.java
      │    ├── Producto.java
      │    ├── ProductoDigital.java
      │    ├── ProductoFisico.java
      │    ├── Usuario.java
      │    ├── Cliente.java
      │    └── Administrador.java
      └── observer
           ├── Observador.java
           ├── Sujeto.java
           ├── NotificacionInventario.java
           └── NotificacionPedido.java
3.Diagramas UML
3.1. Diagrama de Clases – Singleton
+----------------------+
| ConfiguracionSistema |
+----------------------+
| - instancia: Config. |
| - parametros: Map    |
+----------------------+
| + getInstancia()     |
| + getParametro()     |
| + setParametro()     |
+----------------------+


3.2. Diagrama de Clases – Factory

+------------------+            +------------------+
| FabricaEntidades | ---------> |   Producto       |
+------------------+            +------------------+
| + crearEntidad() |            | + nombre         |
+------------------+            | + precio         |
                                +------------------+
                                   ^           ^
                                   |           |
                    +------------------+   +------------------+
                    | ProductoDigital  |   | ProductoFisico   |
                    +------------------+   +------------------+

                    +------------------+   +------------------+
                    |   Usuario        |   | Cliente          |
                    +------------------+   +------------------+
                                           | Administrador    |
                                           +------------------+


3.3. Diagrama de Clases – Observer

+------------+         +-------------+
|   Sujeto   |<>------>|  Observador |
+------------+         +-------------+
| +agregar() |         | +actualizar()|
| +remover() |         +-------------+
| +notificar()|
+------------+
     ^
     |
+----------------------+
| NotificacionPedido   |
+----------------------+
| estadoPedido: String |
+----------------------+

+----------------------+
| NotificacionInventario|
+----------------------+
| stock: int           |
+----------------------+

4. Implementación en Código
4.1. Singleton – Configuración del Sistema
package com.ecommerce.singleton;

import java.util.HashMap;
import java.util.Map;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    private Map<String, String> parametros;

    private ConfiguracionSistema() {
        parametros = new HashMap<>();
    }

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public void setParametro(String clave, String valor) {
        parametros.put(clave, valor);
    }

    public String getParametro(String clave) {
        return parametros.get(clave);
    }
}

4.2. Factory – Creación de Entidades
package com.ecommerce.factory;

public class FabricaEntidades {
    public static Object crearEntidad(String tipo, String nombre, double precio) {
        switch (tipo.toLowerCase()) {
            case "digital":
                return new ProductoDigital(nombre, precio);
            case "fisico":
                return new ProductoFisico(nombre, precio);
            case "cliente":
                return new Cliente(nombre);
            case "administrador":
                return new Administrador(nombre);
            default:
                throw new IllegalArgumentException("Tipo no válido: " + tipo);
        }
    }
}

Ejemplo de Productos y Usuarios:

Producto p1 = (Producto) FabricaEntidades.crearEntidad("digital", "E-Book", 10.0);
Producto p2 = (Producto) FabricaEntidades.crearEntidad("fisico", "Laptop", 1500.0);
Usuario u1 = (Usuario) FabricaEntidades.crearEntidad("cliente", "Carlos", 0);
Usuario u2 = (Usuario) FabricaEntidades.crearEntidad("administrador", "Irma", 0);

4.3. Observer – Sistema de Notificaciones
package com.ecommerce.observer;

import java.util.ArrayList;
import java.util.List;

public class Sujeto {
    private List<Observador> observadores = new ArrayList<>();

    public void agregar(Observador o) {
        observadores.add(o);
    }

    public void remover(Observador o) {
        observadores.remove(o);
    }

    public void notificar(String mensaje) {
        for (Observador o : observadores) {
            o.actualizar(mensaje);
        }
    }
}

public interface Observador {
    void actualizar(String mensaje);
}

public class NotificacionPedido extends Sujeto {
    private String estadoPedido;

    public void setEstadoPedido(String estado) {
        this.estadoPedido = estado;
        notificar("El estado del pedido cambió a: " + estado);
    }
}

public class NotificacionInventario extends Sujeto {
    private int stock;

    public void setStock(int stock) {
        this.stock = stock;
        notificar("Stock actualizado: " + stock);
    }
}

Ejemplo de uso:

NotificacionPedido pedido = new NotificacionPedido();
pedido.agregar(mensaje -> System.out.println("UI: " + mensaje));
pedido.setEstadoPedido("Enviado");

NotificacionInventario inventario = new NotificacionInventario();
inventario.agregar(mensaje -> System.out.println("Inventario: " + mensaje));
inventario.setStock(20);


5. Resultados de la Ejecución
- La clase Singleton asegura que la configuración del sistema sea única en todo el ciclo de vida.
- Con Factory, la creación de objetos es más simple y centralizada.
- El patrón Observer permitió simular un sistema de notificaciones en tiempo real.
- El sistema se compiló correctamente en NetBeans 8.2 con JDK 11 y Apache Tomcat.
Error 404 en Servlets (rutas no encontradas)
- Síntoma: Al hacer clic en “Gestión de pedidos” el navegador devolvía HTTP 404 – Recurso no disponible.
- Causa raíz: Desajuste entre la URL del enlace (href="pedido") y el mapeo real del servlet (anotación @WebServlet("/pedido") o web.xml).
* Solución aplicada:
- Verificar/ajustar el @WebServlet("/pedido") o la entrada en web.xml.
- Usar rutas coherentes en los enlaces (sin omitir el context path).
- Limpiar y redeplegar el proyecto en NetBeans/Tomcat.
Resultado: Navegación correcta hacia “Gestión de pedidos” y “Gestión de productos”.
Estructura de paquetes y nombres de clase
- Síntoma: Compilaciones exitosas parciales, pero referencias rotas o imports confusos.
- Causa raíz: Inconsistencias entre el nombre del paquete declarado (package com.ecommerce...) y la ubicación real de los archivos.
- Solución aplicada: Unificar la estructura de paquetes bajo com.ecommerce y subpaquetes (singleton, factory, observer), mover clases a carpetas correctas y corregir imports.
Resultado: Compilación limpia y código más mantenible.
Constructores incompatibles en clases de dominio
- Síntoma: Error de compilación “no suitable constructor found for Producto(String,double)”.
- Causa raíz: Falta de constructor con la firma usada en el código cliente.
- Solución aplicada: Agregar constructores sobrecargados y/o ajustar las instancias para coincidir con las firmas; documentar claramente qué constructor usar en cada caso.
- Resultado: Instanciación coherente de Producto, ProductoDigital y ProductoFisico.
Factory con retornos genéricos y casts
- Síntoma: Necesidad de casting frecuente al usar FabricaEntidades.crearEntidad(...).
- Causa raíz: Método único que devuelve Object.
- Solución aplicada: Mantener un único método por simplicidad en esta entrega, pero documentar el casting y proponer mejora: separar fábricas (FabricaProducto, FabricaUsuario) o usar genéricos/overloads para retornar tipos fuertes.
- Resultado: Código funcionando; hoja de ruta clara para tipado más seguro.

Observer que no notificaba
- Síntoma: No se imprimían/recibían mensajes de notificación.
- Causa raíz: Observadores no registrados antes de disparar el evento (agregar() faltante) o se notificaba con el subject sin suscriptores.
- Solución aplicada: Asegurar el registro de observadores antes de setEstadoPedido(...)/setStock(...) y verificar el recorrido de la lista al notificar.
- Resultado: Notificaciones visibles y flujo de eventos correcto.
Singleton múltiple en pruebas aisladas
- Síntoma: Configuraciones duplicadas en instancias distintas durante pruebas.
- Causa raíz: Se instanciaba la clase sin usar getInstancia() en algunos lugares.
- Solución aplicada: Constructor privado, acceso exclusivo vía getInstancia() y revisión de llamadas.
- Mejora futura: Si se evoluciona a contexto multihilo, considerar synchronized/doble check o enum Singleton.
- Resultado: Única instancia operativa durante la ejecución.
 Ubicación de index.jsp y recursos estáticos
- Síntoma: Página principal cargaba sin estilos/imágenes o enlaces rotos.
- Causa raíz: index.jsp fuera de Web Pages, rutas relativas incorrectas para recursos.
- Solución aplicada: Colocar index.jsp en Web Pages, organizar /css, /js, /img y usar rutas relativas correctas (respetando el context path).
- Resultado: UI consistente y navegación estable.
Organización y publicación en GitHub
- Síntoma: Repositorio poco claro al revisarlo en línea.
- Causa raíz: Falta de README, .gitignore y capturas.
Solución aplicada:
* Añadir README.md con: objetivo, patrones aplicados, cómo correr el proyecto, capturas y “lecciones aprendidas”.
* Incluir .gitignore para NetBeans/Tomcat (/build/, /dist/, cachés).
* Estructurar carpetas y mensajes de commit descriptivos.

Resultado: Repositorio legible y listo para evaluación.
- Se logró una correcta aplicación de los tres patrones de diseño dentro del sistema.
- La implementación permitió mayor organización, escalabilidad y mantenibilidad del código.
- El sistema responde automáticamente a eventos, crea instancias controladas y simplifica la gestión de entidades.



6. Evidencias (para el documento)
Capturas de pantalla del código ejecutándose en NetBeans.
 Ejemplo de salida en consola mostrando creación de productos, usuarios y notificaciones.


Referencias
* Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). Design Patterns: Elements of Reusable Object-Oriented Software. Addison-Wesley.
* Freeman, E., & Freeman, E. (2004). Head First Design Patterns. O’Reilly Media.
* Sommerville, I. (2011). Ingeniería del Software. Pearson Educación.


7. Conclusiones
El uso de patrones de diseño refuerza la calidad del software, logrando una arquitectura más modular, flexible y fácil de mantener. Su implementación en este proyecto de e-Commerce demuestra que son herramientas prácticas y efectivas para resolver problemas comunes en el desarrollo de sistemas orientados a objetos.

