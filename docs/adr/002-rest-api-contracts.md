ADR 002 — Contratos REST y DTO
Contexto
Smart Help Desk utiliza una arquitectura hexagonal que separa el dominio de negocio de los mecanismos de comunicación externos.
Para evitar exponer directamente las entidades del dominio, se implementaron DTO (Data Transfer Objects) específicos para las respuestas REST.
Decisión
Se utilizarán DTO independientes del modelo de dominio y mappers ubicados en la capa de infraestructura.
Contratos de tickets
TicketSummaryResponse
Contiene:
id
subject
priority
status
createdAt
TicketDetailResponse
Contiene:
id
requesterId
categoryId
subject
description
priority
status
createdAt
updatedAt
Contratos de usuarios
UserSummaryResponse
Contiene:
id
fullName
email
UserDetailResponse
Contiene:
id
fullName
email
roles
active
El resumen de usuarios no expondrá roles.
La información de roles en respuestas detalladas deberá protegerse mediante autorización antes de exponerse públicamente.
Reglas de diseño
Los controladores REST no deben devolver directamente entidades del dominio.
Los mappers no deben acceder a repositorios ni ejecutar lógica de negocio.
Los identificadores se representarán como UUID.
Las fechas se serializarán en formato ISO-8601.
Los valores enumerados se expondrán como cadenas de texto.
Los campos de las respuestas deben tener nombres y tipos estables.
Los cambios incompatibles requieren evaluación y una estrategia explícita de versionamiento.
Política de valores nulos
Los mappers rechazan entidades de entrada nulas.
Los roles ausentes en UserDetailResponse se representan mediante un conjunto vacío.
Los campos obligatorios deberán validarse antes de construir las respuestas.
No se deben eliminar ni renombrar campos públicos sin analizar la compatibilidad.
Compatibilidad y versionamiento
Actualmente, el endpoint de consulta implementado utiliza:
GET /api/tickets/{id}
La incorporación de TicketDetailResponse agrega campos de fecha a la respuesta existente.
Se propone utilizar rutas versionadas como /api/v1 para futuros contratos públicos, conservando la compatibilidad con los consumidores existentes.
La migración a /api/v1 queda pendiente de implementación.
Validación realizada
Pruebas unitarias de TicketRestMapper.
Pruebas unitarias de UserRestMapper.
Validación de roles asignados.
Pruebas completas del proyecto mediante Gradle.
Verificación de GET /api/tickets/{id} en Postman.
Consecuencias
Ventajas
Menor acoplamiento entre dominio e infraestructura.
Respuestas REST definidas explícitamente.
Mayor facilidad para evolucionar la API.
Pruebas independientes para los mappers.
Aspectos pendientes
Integrar los DTO de usuario en endpoints de consulta.
Implementar un listado de tickets con TicketSummaryResponse.
Definir controles de autorización para consultar roles.
Formalizar una estrategia de versionamiento de la API.
Añadir pruebas de compatibilidad del JSON.
Principios SOLID relacionados
SRP: cada mapper tiene la responsabilidad de transformar datos.
DIP: los casos de uso dependen de interfaces de repositorio, no de implementaciones concretas de persistencia.
ISP: los contratos REST presentan información específica para cada necesidad de consulta.