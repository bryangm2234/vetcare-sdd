<div align="center">

# 🐾 VetCare

### Sistema integral de gestión para clínicas veterinarias basado en microservicios

Desde que el propietario pide una cita hasta que paga la factura, todo en un solo sistema<br>
con una **historia clínica única por mascota**.

![Java](https://img.shields.io/badge/Java-17-E76F00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-47A248?logo=mongodb&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Bootstrap_5-005F0F?logo=thymeleaf&logoColor=white)
![JWT](https://img.shields.io/badge/Seguridad-JWT-000000?logo=jsonwebtokens&logoColor=white)
![Render](https://img.shields.io/badge/Despliegue-Render-46E3B7?logo=render&logoColor=black)

**[🌐 Ver la demo en línea](https://vetcare-uts.onrender.com)** · [Capturas](#-capturas) · [Arquitectura](#-arquitectura) · [Ejecutar en local](#-ejecución-local) · [Despliegue](#-despliegue-en-render)

<img src="docs/capturas/landing-inicio.png" alt="Página de inicio de VetCare" width="900">

</div>

> [!NOTE]
> La demo está en el plan gratuito de Render: los servicios se duermen tras 15 minutos sin uso.
> Si al iniciar sesión aparece "Credenciales inválidas", espera 1–2 minutos a que despierten y vuelve a intentar.

## 👥 Equipo

<table align="center">
  <tr>
    <td align="center" width="200">
      <h3>👨‍💻<br>Bryan Garcia</h3>
      Gerente del proyecto<br>Scrum Master
    </td>
    <td align="center" width="200">
      <h3>👨‍💻<br>Alejandro Gonzalez</h3>
      Scrum Master<br>Desarrollador
    </td>
    <td align="center" width="200">
      <h3>👨‍💻<br>Gabriel Ramirez</h3>
      Desarrollador<br>&nbsp;
    </td>
  </tr>
  <tr>
    <td align="center" colspan="3">
      <b>Director y Product Owner:</b> Julian Barney Jaimes<br>
      Tecnología en Desarrollo de Sistemas Informáticos · Facultad de Ciencias Naturales e Ingenierías<br>
      Unidades Tecnológicas de Santander (UTS) · Bucaramanga, 2026
    </td>
  </tr>
</table>

---

## 📑 Contenido

- [El problema](#-el-problema)
- [Funcionalidades](#-funcionalidades)
- [Capturas](#-capturas)
- [Reglas de negocio](#-reglas-de-negocio)
- [Arquitectura](#-arquitectura)
- [Tecnologías](#-tecnologías)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Ejecución local](#-ejecución-local)
- [Usuarios de prueba](#-usuarios-de-prueba)
- [Despliegue en Render](#-despliegue-en-render)
- [Pruebas](#-pruebas)
- [Metodología](#-metodología-scrum--sdd)

---

## 🩺 El problema

En muchas clínicas veterinarias la agenda se lleva en cuadernos, la historia clínica en papel y la farmacia sin control de lotes. Eso provoca:

| Problema | Consecuencia |
|---|---|
| 📅 Citas sin control de cupos | Citas cruzadas y veterinarios sobrecargados |
| 💉 Vacunas sin esquema | Dosis olvidadas y sin recordatorios |
| 💊 Despachos sin fórmula vigente | Riesgo para la salud de la mascota |
| 📦 Inventario desactualizado | Medicamentos vencidos y faltantes |
| 🧾 Servicios desconectados | Facturas incompletas |

**VetCare** conecta todas las áreas de la clínica sobre la misma información:

```
Cita  →  Consulta  →  Laboratorio  →  Fórmula  →  Hospitalización (opcional)  →  Facturación
```

---

## ✨ Funcionalidades

El sistema maneja **10 roles**; cada uno ve en su menú solo lo que le corresponde.

| Rol | Qué puede hacer |
|---|---|
| 🛡️ **Administrador** | Usuarios, tarifas, horarios y cupos; tablero de indicadores con Chart.js |
| 🛎️ **Recepcionista** | Propietarios, mascotas, agenda de citas con cupos y check-in a sala |
| 🩺 **Veterinario** | Consulta, órdenes de laboratorio, fórmulas con alerta de alergias, vacunas y hospitalización |
| 🧑‍⚕️ **Auxiliar** | Signos vitales y evolución de pacientes hospitalizados |
| 🧪 **Laboratorio** | Órdenes priorizadas (urgentes primero) y registro de resultados |
| 💊 **Farmacia** | Inventario por lotes, despacho FEFO, kardex, proveedores y órdenes de compra |
| ✂️ **Peluquería** | Agenda propia con cupos para baño y estética |
| 💵 **Cajero** | Factura consolidada, descuentos, pagos mixtos, abonos y caja diaria |
| 🏠 **Propietario** | Portal web: mascotas, carné de vacunas, fórmulas, resultados, citas y facturas |
| 🚚 **Proveedor** | Consulta y confirma sus órdenes de compra |

---

## 📸 Capturas

### Página pública

<table>
  <tr>
    <td width="50%"><img src="docs/capturas/landing-servicios.png" alt="Servicios clínicos"><p align="center"><b>Servicios clínicos</b></p></td>
    <td width="50%"><img src="docs/capturas/landing-flujo.png" alt="Flujo de atención"><p align="center"><b>Flujo de atención en 6 etapas</b></p></td>
  </tr>
  <tr>
    <td colspan="2"><img src="docs/capturas/login.png" alt="Inicio de sesión"><p align="center"><b>Inicio de sesión con acceso rápido para los 10 roles</b></p></td>
  </tr>
</table>

### Recepción

<table>
  <tr>
    <td width="50%"><img src="docs/capturas/recepcion-agenda.png" alt="Agenda de citas"><p align="center"><b>Agenda de citas con cupos (RN-03)</b></p></td>
    <td width="50%"><img src="docs/capturas/recepcion-mascotas.png" alt="Mascotas"><p align="center"><b>Mascotas con alergias resaltadas (RN-02)</b></p></td>
  </tr>
</table>

### Atención clínica

<table>
  <tr>
    <td width="50%"><img src="docs/capturas/veterinario-agenda.png" alt="Agenda del veterinario"><p align="center"><b>Agenda del día del veterinario</b></p></td>
    <td width="50%"><img src="docs/capturas/veterinario-atencion.png" alt="Atención de un paciente"><p align="center"><b>Atención: alerta de alergia y pestañas clínicas</b></p></td>
  </tr>
  <tr>
    <td width="50%"><img src="docs/capturas/laboratorio-ordenes.png" alt="Órdenes de laboratorio"><p align="center"><b>Laboratorio: órdenes urgentes primero</b></p></td>
    <td width="50%"><img src="docs/capturas/peluqueria-agenda.png" alt="Agenda de peluquería"><p align="center"><b>Peluquería con cupos propios</b></p></td>
  </tr>
</table>

### Farmacia y facturación

<table>
  <tr>
    <td width="50%"><img src="docs/capturas/farmacia-inventario.png" alt="Inventario de farmacia"><p align="center"><b>Inventario con alertas de stock mínimo (RN-04)</b></p></td>
    <td width="50%"><img src="docs/capturas/caja-facturar.png" alt="Factura consolidada"><p align="center"><b>Factura consolidada sin doble cobro</b></p></td>
  </tr>
</table>

### Portales y administración

<table>
  <tr>
    <td width="50%"><img src="docs/capturas/portal-panel.png" alt="Portal del propietario"><p align="center"><b>Portal del propietario</b></p></td>
    <td width="50%"><img src="docs/capturas/portal-carne-vacunas.png" alt="Carné de vacunas"><p align="center"><b>Carné de vacunas con próxima dosis (RN-01)</b></p></td>
  </tr>
  <tr>
    <td width="50%"><img src="docs/capturas/proveedor-ordenes.png" alt="Portal del proveedor"><p align="center"><b>Portal del proveedor</b></p></td>
    <td width="50%"><img src="docs/capturas/admin-tablero.png" alt="Tablero administrativo"><p align="center"><b>Tablero administrativo con Chart.js</b></p></td>
  </tr>
</table>

---

## 📏 Reglas de negocio

Se validan en la capa de servicio de cada microservicio y tienen pruebas automatizadas.

| ID | Regla | Cómo la aplica el sistema |
|---|---|---|
| **RN-01** | Esquema de vacunación con fechas | Al aplicar una dosis calcula la fecha de la siguiente según la especie y alerta las vencidas |
| **RN-02** | No despachar sin fórmula vigente | Farmacia solo entrega lo formulado y vigente; la fórmula se bloquea si la mascota es alérgica |
| **RN-03** | Cupos por veterinario | No se agenda sin cupo ni en una franja ya ocupada |
| **RN-04** | Inventario FEFO | El stock por lote nunca queda negativo; sale primero el lote que vence antes |

---

## 🏗️ Arquitectura

Cinco microservicios independientes, cada uno con su propia base de datos, y una aplicación web que los consume propagando el token JWT de la sesión.

```mermaid
flowchart TB
    U["👥 Usuarios<br/>10 roles"] --> W["vetcare-web :8080<br/>Thymeleaf + Bootstrap 5 + Chart.js"]
    W -->|REST + JWT| P["ms-pacientes :8081"]
    W -->|REST + JWT| A["ms-agenda :8082"]
    W -->|REST + JWT| H["ms-historia-clinica :8083"]
    W -->|REST + JWT| F["ms-farmacia :8084"]
    W -->|REST + JWT| B["ms-facturacion :8085"]
    P --- DP[("vetcare_pacientes")]
    A --- DA[("vetcare_agenda")]
    H --- DH[("vetcare_historia")]
    F --- DF[("vetcare_farmacia")]
    B --- DB[("vetcare_facturacion")]
```

Los microservicios también se consultan entre sí: por ejemplo, **farmacia** le pregunta a **historia clínica** si la fórmula está vigente antes de despachar, y **facturación** recoge de los demás servicios los ítems pendientes de cobro.

| Módulo | Puerto | Base de datos | Responsabilidad | Swagger |
|---|---|---|---|---|
| `vetcare-common` | — | — | Seguridad JWT, roles, manejo de errores, auditoría y cliente REST compartido | — |
| `ms-pacientes` | 8081 | `vetcare_pacientes` | Inicio de sesión, usuarios, propietarios y mascotas | [/swagger-ui.html](http://localhost:8081/swagger-ui.html) |
| `ms-agenda` | 8082 | `vetcare_agenda` | Horarios, cupos, citas y peluquería | [/swagger-ui.html](http://localhost:8082/swagger-ui.html) |
| `ms-historia-clinica` | 8083 | `vetcare_historia` | Consultas, signos vitales, vacunas, laboratorio, fórmulas y hospitalización | [/swagger-ui.html](http://localhost:8083/swagger-ui.html) |
| `ms-farmacia` | 8084 | `vetcare_farmacia` | Medicamentos, lotes, despacho FEFO, kardex y proveedores | [/swagger-ui.html](http://localhost:8084/swagger-ui.html) |
| `ms-facturacion` | 8085 | `vetcare_facturacion` | Tarifas, facturas consolidadas, pagos y caja | [/swagger-ui.html](http://localhost:8085/swagger-ui.html) |
| `vetcare-web` | 8080 | — | Interfaz web para los 10 roles | [/login](http://localhost:8080/login) |

---

## 🛠️ Tecnologías

| Área | Tecnologías |
|---|---|
| Backend | Java 17, Spring Boot 4.1, Spring Security (OAuth2 Resource Server, JWT HS256), Spring Data MongoDB |
| Base de datos | MongoDB Atlas (una base por microservicio) |
| Frontend | Thymeleaf, Bootstrap 5, Chart.js |
| Documentación de API | springdoc-openapi (Swagger UI) |
| Pruebas | JUnit 5, Mockito |
| Construcción | Maven (wrapper incluido), proyecto multimódulo |
| Despliegue | Docker, Render (Blueprint) |

---

## 📂 Estructura del proyecto

```
vetcare/
├── vetcare-common/        # Librería compartida: seguridad JWT, roles, errores, auditoría
├── ms-pacientes/          # Autenticación, usuarios, propietarios y mascotas
├── ms-agenda/             # Horarios, cupos, citas y peluquería
├── ms-historia-clinica/   # Historia clínica, vacunas, laboratorio, fórmulas, hospitalización
├── ms-farmacia/           # Inventario, lotes FEFO, despachos y proveedores
├── ms-facturacion/        # Tarifas, facturas, pagos y caja
├── vetcare-web/           # Aplicación web Thymeleaf
├── docs/
│   ├── specs/HU-VetCare-SDD.md   # Las 80 historias de usuario con criterios Gherkin
│   └── capturas/                 # Imágenes de este README
├── Dockerfile             # Imagen única; APP_MODULE elige qué módulo arrancar
├── render.yaml            # Blueprint de Render: un servicio por módulo
└── pom.xml                # POM padre multimódulo
```

Cada microservicio sigue la misma organización: `controller` → `service` → `repository`, con `dto`, `model`, `client` (llamadas a otros servicios) y `config`.

---

## 💻 Ejecución local

### Requisitos

- JDK 17 o superior
- MongoDB (Atlas o local)

### 1. Configurar el `.env`

Crea un archivo `.env` en la raíz a partir de `.env.example`:

```properties
MONGODB_URI=mongodb+srv://<usuario>:<password>@<cluster>.mongodb.net
JWT_SECRET=una-clave-larga-de-al-menos-32-caracteres
DATOS_SEMILLA=true
```

> [!IMPORTANT]
> El `.env` está en `.gitignore`: nunca subas credenciales al repositorio.
> No pongas el nombre de la base al final de la URI; cada microservicio usa la suya.

### 2. Compilar y probar

```powershell
.\mvnw.cmd clean install
```

### 3. Arrancar los servicios

Inicia cada módulo en este orden (desde su carpeta, o desde el Boot Dashboard de Spring Tools):

```powershell
java -jar ms-pacientes\target\ms-pacientes-1.jar
java -jar ms-agenda\target\ms-agenda-1.jar
java -jar ms-historia-clinica\target\ms-historia-clinica-1.jar
java -jar ms-farmacia\target\ms-farmacia-1.jar
java -jar ms-facturacion\target\ms-facturacion-1.jar
java -jar vetcare-web\target\vetcare-web-1.jar
```

Abre **http://localhost:8080** y comprueba el estado de cada servicio en `http://localhost:808X/actuator/health`.

---

## 👤 Usuarios de prueba

Con `DATOS_SEMILLA=true`, al arrancar con bases vacías se cargan 10 usuarios de prueba. La página de inicio de sesión tiene un botón de acceso rápido para cada uno.

**Contraseña para todos:** `Vetcare123*`

| Rol | Correo | Página inicial |
|---|---|---|
| Administrador | `admin@vetcare.com` | `/admin/tablero` |
| Recepcionista | `recepcion@vetcare.com` | `/recepcion/agenda` |
| Veterinario | `vet@vetcare.com` | `/veterinario/mi-agenda` |
| Auxiliar | `auxiliar@vetcare.com` | `/auxiliar/hospitalizados` |
| Laboratorio | `lab@vetcare.com` | `/laboratorio/ordenes` |
| Farmacia | `farmacia@vetcare.com` | `/farmacia/inventario` |
| Peluquería | `peluqueria@vetcare.com` | `/peluqueria/agenda` |
| Cajero | `caja@vetcare.com` | `/caja/facturar` |
| Propietario | `propietario@vetcare.com` | `/portal/mi-panel` |
| Proveedor | `proveedor@vetcare.com` | `/proveedor/mis-ordenes` |

<details>
<summary><b>🧭 Recorrido completo de prueba (de la cita a la factura)</b></summary>

1. **Recepcionista:** en `/recepcion/mascotas` verifica que Max tiene alergia a la penicilina; en `/recepcion/agenda` haz check-in de una cita.
2. **Auxiliar:** en `/auxiliar/signos-vitales` registra peso, temperatura y frecuencias de la cita en espera.
3. **Veterinario:** en `/veterinario/mi-agenda` pulsa **Atender Paciente** sobre Max.
   - Observa la alerta roja de alergia.
   - **Fórmula (RN-02):** intenta formular amoxicilina y comprueba el bloqueo por alergia; luego formula cefalexina.
   - **Vacunación (RN-01):** aplica la séxtuple canina y revisa la próxima dosis calculada.
   - **Laboratorio:** solicita un examen.
   - **Consulta:** registra el diagnóstico y cierra la consulta (queda inmutable).
4. **Laboratorio:** en `/laboratorio/ordenes` registra el resultado de la orden.
5. **Farmacia:** en `/farmacia/despachar` despacha la fórmula vigente y revisa en el kardex que salió primero el lote más próximo a vencer (RN-04).
6. **Proveedor y farmacia:** confirma la entrega de la orden de compra y recíbela en farmacia.
7. **Peluquería:** finaliza la cita de baño en `/peluqueria/agenda`.
8. **Cajero:** abre caja en `/caja/apertura-cierre`, factura a Max en `/caja/facturar` (descuentos mayores al 20 % exigen administrador) y registra el pago.
9. **Propietario:** en `/portal/mi-panel` revisa el carné de vacunas, los documentos y las facturas.
10. **Administrador:** en `/admin/tablero` revisa los indicadores y las gráficas.

</details>

---

## 🚀 Despliegue en Render

El proyecto se despliega con un **Blueprint** (`render.yaml`) que crea **un servicio por módulo**. Cada JVM de Spring Boot necesita unos 180 MB, así que los 6 juntos (~1 GB) no caben en los 512 MB de una instancia gratuita; por separado, cada uno cabe con margen.

| Servicio en Render | Módulo |
|---|---|
| `vetcare-uts` | `vetcare-web` |
| `vetcare-uts-pacientes` | `ms-pacientes` |
| `vetcare-uts-agenda` | `ms-agenda` |
| `vetcare-uts-historia` | `ms-historia-clinica` |
| `vetcare-uts-farmacia` | `ms-farmacia` |
| `vetcare-uts-facturacion` | `ms-facturacion` |

**Pasos:**

1. En MongoDB Atlas → **Network Access**, permite `0.0.0.0/0` (Render no tiene IP fija).
2. En Render → **New → Blueprint**, elige este repositorio.
3. En **Environment Groups → vetcare-secretos**, agrega `MONGODB_URI` con la cadena de Atlas y guarda con **Save, rebuild, and deploy**.
4. Si Render asigna a algún servicio una URL distinta a `https://<nombre>.onrender.com`, corrígela en el grupo **vetcare-urls**.

El `Dockerfile` construye todos los módulos y la variable `APP_MODULE` define cuál arranca cada servicio.

---

## 🧪 Pruebas

```powershell
.\mvnw.cmd test
```

Pruebas unitarias con JUnit 5 y Mockito para cada microservicio:

- **RN-01:** cálculo de la próxima dosis y rechazo de vacunas fuera de esquema.
- **RN-02:** detección de alergias al formular y vigencia de la fórmula al despachar.
- **RN-03:** control de cupos, horario, franjas sin solapamiento y liberación al cancelar.
- **RN-04:** descuento FEFO, despacho atómico con stock insuficiente y alerta de stock mínimo.
- **Facturación:** consolidación sin doble cobro, límite de descuentos y reversión al anular.

---

## 📋 Metodología: Scrum + SDD

El proyecto se construyó con **Scrum** en 4 sprints de una semana (3 de noviembre – 1 de diciembre de 2026) y con **Spec-Driven Development**: cada historia de usuario se especificó con criterios de aceptación en Gherkin antes de programarla.

| Sprint | Fechas | Épicas |
|---|---|---|
| 1 | 3 – 9 nov | Seguridad, usuarios y roles · Pacientes y propietarios |
| 2 | 10 – 16 nov | Agenda, citas y cupos · Historia clínica y vacunación |
| 3 | 17 – 23 nov | Laboratorio, fórmulas y hospitalización · Farmacia e inventario |
| 4 | 24 nov – 1 dic | Facturación y caja · Portal, reportes y despliegue |

**80 historias de usuario · 8 épicas · 1.112 puntos.** La especificación completa está en [`docs/specs/HU-VetCare-SDD.md`](docs/specs/HU-VetCare-SDD.md).

