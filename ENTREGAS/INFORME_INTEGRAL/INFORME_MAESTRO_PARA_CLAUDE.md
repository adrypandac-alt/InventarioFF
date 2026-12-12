# Expediente técnico de InventarioFF para Claude

**Estado:** material de apoyo, no informe final. Corte: 6 dic. 2026 (hora Ecuador). El PDF de Héctor Gavin (36 pp.) sirve como modelo de cobertura; no se deben copiar texto, código, resultados ni capturas. Mantener la identidad visual morado/blanco.

## Hechos verificados
App Android Kotlin/Compose con Navigation Compose, Room, DAO/repositorio, ViewModel/StateFlow, login local de demostración, CRUD, búsqueda/filtro, validaciones y Undo. Los encabezados recientes en 18 archivos Kotlin son solo comentarios. Último resultado comprobable: 16 pruebas unitarias y 2 instrumentadas aprobadas sobre v4; `:app:lintDebug` pasó con 0 errores y 19 advertencias. Ver reportes XML y `RESULTADOS_PRUEBAS.md`.

## Incidente de datos
Las capturas previas 10–13 y 23–25 muestran cinco bienes y 27 unidades en una sesión antigua. Después de instalar la APK actual, la base del emulador difería de las capturas históricas y no se halló respaldo. Con autorización previa para completar los ejemplos faltantes, se reingresaron los cinco registros con los mismos nombres/categorías/cantidades/donante/estado de las capturas, se eliminó el temporal y el listado volvió a 5 bienes/27 unidades. Room asignó nuevos códigos FF-0003 a FF-0007. Las capturas 35–37 prueban el estado actual; 10–13 y 23–25 siguen siendo históricas.

## Mapa
[Matriz comparativa](MATRIZ_COMPARACION_HECTOR.md), [requisitos](MATRIZ_REQUISITOS.md), [funcionalidades](FUNCIONALIDADES_IMPLEMENTADAS.md), [arquitectura](ARQUITECTURA.md), [navegación](NAVEGACION.md), [datos](MODELO_DATOS.md), [cambios](REGISTRO_CAMBIOS.md), [pruebas](RESULTADOS_PRUEBAS.md), [capturas](INDICE_CAPTURAS.md), [diagramas](DIAGRAMAS.md), [accesibilidad](ACCESIBILIDAD.md), [referencias/IA](REFERENCIAS.md), [pendientes](PENDIENTES.md), [integración de contenidos](INTEGRACION_CONTENIDOS.md), [guion audiovisual](GUION_AUDIOVISUAL_PARA_CLAUDE.md), [verificación ZIP/APK](VERIFICACION_ENTREGA.md), [instrucciones](INSTRUCCIONES_PARA_CLAUDE.md).

El ZIP v4 se extrajo y compiló; sus 52 archivos no contienen directorios excluidos. Los 36 pares correspondientes a capturas pertinentes existen. El AVD muestra de nuevo los cinco ejemplos y el resumen 5/27. El contraste de los pares principales fue calculado (7.25:1–14.21:1), pero falta la comprobación manual con TalkBack y objetivos táctiles. También falta que el estudiante grabe/presente el video y obtenga URL; no hay URL de repositorio verificada.





## Índice de rutas completo

Consulta el [índice central de rutas absolutas](C:/Users/adryp/OneDrive/Desktop/MOVILES/InventarioFF/ENTREGAS/INFORME_INTEGRAL/RUTAS_ARCHIVOS.md).

