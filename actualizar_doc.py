from docx import Document
from docx.shared import Pt, RGBColor, Inches
from docx.enum.text import WD_ALIGN_PARAGRAPH

doc = Document()

# Título
title = doc.add_paragraph()
title.alignment = WD_ALIGN_PARAGRAPH.CENTER
title_run = title.add_run("DISTRIBUCIÓN DE TRABAJOS")
title_run.font.size = Pt(24)
title_run.font.bold = True
title_run.font.color.rgb = RGBColor(0, 51, 102)

subtitle = doc.add_paragraph()
subtitle.alignment = WD_ALIGN_PARAGRAPH.CENTER
subtitle_run = subtitle.add_run("App Aprendizaje de Idiomas - Fase 1")
subtitle_run.font.size = Pt(14)
subtitle_run.font.italic = True

# Integrantes
integrantes = doc.add_paragraph()
integrantes.alignment = WD_ALIGN_PARAGRAPH.CENTER
integrantes_run = integrantes.add_run("Integrantes del Equipo")
integrantes_run.font.size = Pt(12)
integrantes_run.font.bold = True

# Nombres
nombres = [
    "Paolo Vicente Leon Vela",
    "Portalatino Sumaran Gerhard George",
    "Morales Valenzuela Erick Fernando"
]

for nombre in nombres:
    n_para = doc.add_paragraph(nombre, style='List Bullet')
    n_para.alignment = WD_ALIGN_PARAGRAPH.CENTER

# Fecha
date_para = doc.add_paragraph()
date_para.alignment = WD_ALIGN_PARAGRAPH.CENTER
date_para.add_run("Fecha: Junio 2026").font.size = Pt(11)

doc.add_paragraph()

# Introducción
intro = doc.add_paragraph()
intro.add_run("Alcance del Proyecto:").bold = True
intro_text = doc.add_paragraph(
    "Desarrollo de una aplicación móvil para el aprendizaje de idiomas con sistema de repetición espaciada, "
    "ejercicios de escucha y seguimiento de progreso. El proyecto se divide en 3 áreas complementarias."
)
intro_text.paragraph_format.left_indent = Inches(0.5)

doc.add_paragraph()

# ============ PERSONA 1 ============
p1_heading = doc.add_heading("Paolo Vicente Leon Vela: Modelado de Datos & Especificaciones", level=1)
p1_heading.runs[0].font.color.rgb = RGBColor(0, 102, 204)

table1 = doc.add_table(rows=1, cols=2)
table1.style = 'Light Grid Accent 1'

hdr_cells = table1.rows[0].cells
hdr_cells[0].text = "TAREAS"
hdr_cells[1].text = "DESCRIPCION"

tareas_p1 = [
    ("Completar Modelo Relacional",
     "Agregar relaciones (1:N, N:M) entre clases, definir cardinalidad, crear diagrama ER completo"),

    ("Definir Enums/Tipos de Datos",
     "NivelDificultad (FACIL, INTERMEDIO, DIFICIL), TipoNotificacion, EstadoSesion, Tipos de retorno en metodos"),

    ("Especificar Algoritmo SM-2",
     "Formula exacta para calculo de intervalo, reglas de actualizacion de factorFacilidad, ejemplos numericos, pseudo-codigo de la logica"),

    ("Diseño de Base de Datos",
     "Mapeo de clases a tablas, definir indices (email, IDs), constraints y validaciones, script de creacion inicial"),

    ("Documentacion Tecnica",
     "Especificacion de entidades, diccionario de datos, decisiones de diseño y justificacion"),
]

for tarea, desc in tareas_p1:
    row_cells = table1.add_row().cells
    row_cells[0].text = tarea
    row_cells[1].text = desc

doc.add_paragraph()

# ============ PERSONA 2 ============
p2_heading = doc.add_heading("Portalatino Sumaran Gerhard George: Arquitectura Backend & API", level=1)
p2_heading.runs[0].font.color.rgb = RGBColor(204, 0, 0)

table2 = doc.add_table(rows=1, cols=2)
table2.style = 'Light Grid Accent 1'

hdr_cells = table2.rows[0].cells
hdr_cells[0].text = "TAREAS"
hdr_cells[1].text = "DESCRIPCION"

tareas_p2 = [
    ("Diseño de Arquitectura",
     "Seleccionar stack (Node.js/Express, Django, Spring Boot, etc), diagrama de capas (MVC/Clean Architecture), justificacion tecnica"),

    ("Definir API REST Endpoints",
     "Mapping: Requerimientos -> Endpoints, especificar metodos HTTP (GET, POST, PUT, DELETE), request/response format (JSON), codigos de estado HTTP"),

    ("Autenticacion & Seguridad",
     "Sistema de auth (JWT o sesiones), encriptacion de contraseñas (bcrypt), rate limiting, validacion de inputs"),

    ("Integracion SRS",
     "Logica de calculo de proxima revision, persistencia de datos de tarjetas, endpoints para practica con SRS"),

    ("Documentacion API",
     "Especificacion OpenAPI/Swagger, ejemplos de requests/responses, manejo de errores"),
]

for tarea, desc in tareas_p2:
    row_cells = table2.add_row().cells
    row_cells[0].text = tarea
    row_cells[1].text = desc

doc.add_paragraph()

# ============ PERSONA 3 ============
p3_heading = doc.add_heading("Morales Valenzuela Erick Fernando: Diseño Frontend & UX", level=1)
p3_heading.runs[0].font.color.rgb = RGBColor(0, 153, 0)

table3 = doc.add_table(rows=1, cols=2)
table3.style = 'Light Grid Accent 1'

hdr_cells = table3.rows[0].cells
hdr_cells[0].text = "TAREAS"
hdr_cells[1].text = "DESCRIPCION"

tareas_p3 = [
    ("Wireframes & User Flows",
     "Onboarding (login/registro), pantalla principal, practica de tarjetas, ejercicios de escucha, estadisticas/progreso"),

    ("Diseño Visual",
     "Guia de estilos (Material Design/HIG), paleta de colores, tipografia, componentes reutilizables, adaptacion responsive (4.7 a 6.9 pulgadas)"),

    ("Prototipo Interactivo",
     "Prototipo en Figma/Adobe XD, flujos de navegacion, micro-interacciones, user testing basico"),

    ("Accesibilidad",
     "Tamaños tactiles (44x44px minimo), contraste de colores, navegacion por teclado, etiquetas alt para imagenes"),

    ("Documentacion UX",
     "Decisiones de diseño, justificacion de UX, guia de implementacion para developer"),
]

for tarea, desc in tareas_p3:
    row_cells = table3.add_row().cells
    row_cells[0].text = tarea
    row_cells[1].text = desc

doc.add_paragraph()
doc.add_paragraph()

# ============ CRONOGRAMA ============
crono_heading = doc.add_heading("CRONOGRAMA ESTIMADO", level=2)
crono_heading.runs[0].font.color.rgb = RGBColor(102, 51, 0)

cronograma = doc.add_table(rows=1, cols=4)
cronograma.style = 'Light Grid Accent 1'

hdr = cronograma.rows[0].cells
hdr[0].text = "Fase"
hdr[1].text = "Persona 1"
hdr[2].text = "Persona 2"
hdr[3].text = "Persona 3"

crono_data = [
    ("Semana 1", "Modelo relacional\nEnums/Tipos", "Seleccionar stack\nDiseño arquitectura", "Wireframes\nUser flows"),
    ("Semana 2", "Algoritmo SM-2\nBD design", "Endpoints\nAutenticacion", "Diseño visual\nPrototipo"),
    ("Semana 3", "Validaciones\nDocumentacion", "Rate limiting\nIntegracion SRS", "Accesibilidad\nTesting UX"),
    ("Semana 4", "Review & ajustes", "Documentacion API\nReview", "Review & refinements"),
]

for fase, p1, p2, p3 in crono_data:
    row = cronograma.add_row().cells
    row[0].text = fase
    row[1].text = p1
    row[2].text = p2
    row[3].text = p3

doc.add_paragraph()
doc.add_paragraph()

# ============ ENTREGAS ============
entreg_heading = doc.add_heading("ENTREGAS POR PERSONA", level=2)
entreg_heading.runs[0].font.color.rgb = RGBColor(102, 51, 0)

doc.add_paragraph("Paolo Vicente Leon Vela - Modelo de Datos:", style='Heading 3')
entreg1 = [
    "Diagrama Entidad-Relacion (ER) completo en formato PDF/PNG",
    "Script SQL de creacion de base de datos",
    "Documento tecnico con especificacion de entidades",
    "Algoritmo SM-2 documentado con pseudo-codigo y ejemplos",
    "Archivo de configuracion de indices y constraints"
]
for item in entreg1:
    doc.add_paragraph(item, style='List Bullet')

doc.add_paragraph("Portalatino Sumaran Gerhard George - Backend & API:", style='Heading 3')
entreg2 = [
    "Documento de arquitectura con diagramas",
    "Especificacion OpenAPI/Swagger JSON",
    "Documento de endpoints (tabla con metodos, rutas, parametros)",
    "Guia de implementacion del algoritmo SRS",
    "Documento de seguridad y autenticacion"
]
for item in entreg2:
    doc.add_paragraph(item, style='List Bullet')

doc.add_paragraph("Morales Valenzuela Erick Fernando - Frontend & UX:", style='Heading 3')
entreg3 = [
    "Wireframes de todas las pantallas principales (PDF/PNG)",
    "Prototipo interactivo en Figma/XD (link compartido)",
    "Guia de estilos y paleta de colores",
    "Documento de user flows",
    "Checklist de accesibilidad completado"
]
for item in entreg3:
    doc.add_paragraph(item, style='List Bullet')

doc.add_paragraph()

# ============ DEPENDENCIAS ============
dep_heading = doc.add_heading("DEPENDENCIAS ENTRE EQUIPOS", level=2)
dep_heading.runs[0].font.color.rgb = RGBColor(102, 51, 0)

deps = [
    "Persona 1 -> Persona 2: El modelo de datos define los endpoints y DTOs",
    "Persona 1 -> Persona 3: El modelo de datos influencia la estructura del UI",
    "Persona 2 -> Persona 3: La API define los datos disponibles para el frontend",
    "Sincronizacion semanal: Revisar avances y resolver bloqueos"
]

for dep in deps:
    doc.add_paragraph(dep, style='List Bullet')

# Save
doc.save(r'C:\Users\Administrador\Desktop\paolo\Distribucion_Trabajos_AppIdiomas.docx')
print("Documento actualizado exitosamente!")
