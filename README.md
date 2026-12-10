# Contador de Consumo Eléctrico

Aplicación de escritorio desarrollada en **Java Swing** con interfaz **FlatLaf** y persistencia en **MySQL** para gestionar electrodomésticos del hogar, proyectar el consumo eléctrico mensual bajo facturación escalonada por tramos, simular el consumo en tiempo real y exportar reportes.

## Integrantes del Equipo

| Integrante             | Módulo / Responsabilidad                                                           |
| :--------------------- | :--------------------------------------------------------------------------------- |
| **Emilio García**      | Interfaz Gráfica Swing con FlatLaf (`vista`) y gestión del repositorio             |
| **Diego Suero**        | Base de datos MySQL, `ConexionDB` (Singleton) y modelos POO (`modelo`, `util`)     |
| **Matthews Batista**   | Capa de acceso a datos con `PreparedStatement` (`dao`)                             |
| **Miguel Ángel Merán** | Motor de cálculo escalonado, alertas y gestión de archivos CSV/TXT (`servicio`)    |
| **Sebastián Estévez**  | Integración MVC (`controlador`) y simulador en tiempo real (`SimuladorTiempoReal`) |

---

## Características Principales

- **Autenticación y roles (`ADMIN` / `USUARIO`):** Inicio de sesión y registro contra MySQL. El rol `ADMIN` habilita la edición de los tramos tarifarios.
- **Monitor en Vivo:** Tarjetas KPI de consumo proyectado (kWh), costo estimado (RD$), barra de progreso con alertas automáticas al superar el **85%** y **100%** del presupuesto mensual, simulador en tiempo real y cierre de mes.
- **Gestión de Electrodomésticos (CRUD + Polimorfismo):** Cálculo mensual diferenciado por categoría (`Climatizacion` con factor `0.85`, `LineaBlanca` con factor `0.75` y `Electronica` con factor `1.0`), control de estado encendido/apagado e importación masiva desde `.csv` o `.txt`.
- **Tarifas y Calculadora Rápida:** Consulta de tramos escalonados, calculadora de desglose por kWh y edición de precios/cargos fijos para administradores.
- **Historial y Exportación:** Filtrado de cierres mensuales por mes y año, exportación de factura detallada en `.txt` y exportación de historial completo en `.csv`.

---

## Arquitectura del Proyecto

```text
ContadorElectrico/
├── lib/                       # Dependencias (FlatLaf y MySQL Connector/J)
├── sql/
│   └── script.sql             # Esquema de base de datos y datos iniciales
└── src/
    ├── contadorelectrico/     # Punto de entrada (ContadorElectrico.java)
    ├── modelo/                # Entidades POO y jerarquía de Electrodomestico
    ├── dao/                   # Operaciones CRUD y consultas SQL
    ├── servicio/              # CalculadoraConsumo, GestorArchivos, SimuladorTiempoReal
    ├── controlador/           # DashboardController (coordinación MVC)
    ├── vista/                 # LoginForm, MainDashboard y paneles Swing (.form/.java)
    └── util/                  # ConexionDB (patrón Singleton)
```

---

## Requisitos Previos

- **JDK** compatible con el proyecto (configurado en NetBeans)
- **Apache NetBeans** (proyecto Ant)
- **MySQL Server 8.0+**
- Librerías incluidas en `lib/`:
  - `flatlaf-3.8.jar`
  - `mysql-connector-j-26.10.0.jar`

---

## Instalación y Ejecución

1. **Clonar el repositorio:**

   ```bash
   git clone [https://github.com/emiliogj07/ProyectoFinal_Consumo.git](https://github.com/emiliogj07/ProyectoFinal_Consumo.git)
   ```

2. **Configurar la base de datos MySQL:**
   - Abre **MySQL Workbench** (o la consola de MySQL) y ejecuta el archivo `sql/script.sql` para crear la base de datos `contador_electrico`, sus tablas y los datos iniciales.
   - Si tu contraseña local de MySQL no es `admin123`, actualízala en `src/util/ConexionDB.java`:
     ```java
     private static final String USER = "root";
     private static final String PASSWORD = "tu_password";
     ```

3. **Abrir y ejecutar en NetBeans:**
   - Ve a **File → Open Project** y selecciona la carpeta `ContadorElectrico`.
   - Verifica que los `.jar` de `lib/` estén cargados en **Libraries** y presiona **`F6`** para iniciar la aplicación desde `ContadorElectrico.java`.

---

## Formato para Importar Electrodomésticos (CSV / TXT)

Acepta separadores por coma (`,`) o punto y coma (`;`). Las líneas vacías, comentarios (`#`) y el encabezado se omiten automáticamente:

```csv
nombre,categoria,watts,horas_diarias,cantidad,encendido
Aire Acondicionado 12000 BTU,CLIMATIZACION,1200,8,1,true
Nevera Inverter,LINEA_BLANCA,180,24,1,true
Televisor 55 Pulgadas,ELECTRONICA,120,5,2,false
```

Inicio de sesión:

<img width="986" height="591" alt="image" src="https://github.com/user-attachments/assets/c468122e-a5e6-4131-9105-636fb56170f8" />

Registro:

<img width="628" height="382" alt="image" src="https://github.com/user-attachments/assets/f3944343-48e0-48a4-a800-4d48b551211e" />

Overview:
<img width="1279" height="788" alt="image" src="https://github.com/user-attachments/assets/e7c7cebf-11c6-4e91-9ef5-aeee03a821b4" />

Electrodomésticos:

<img width="1280" height="791" alt="image" src="https://github.com/user-attachments/assets/957c559b-c2e5-40b9-b036-aef5d83713b1" />

Tarifas:
<img width="1280" height="795" alt="image" src="https://github.com/user-attachments/assets/2a6207e2-fde2-4e4d-b037-dd7ef9c6b4dd" />

Historial:

<img width="1284" height="792" alt="image" src="https://github.com/user-attachments/assets/7a1e27b3-665e-42e7-aa0f-137abb73c178" />

Acerca De:

<img width="1284" height="791" alt="image" src="https://github.com/user-attachments/assets/f78ca25f-3b53-4199-92d0-11000e1d8e41" />

Cerrar Sesión: Te envía directo al login.
Cerrar: Cierra la solución.








