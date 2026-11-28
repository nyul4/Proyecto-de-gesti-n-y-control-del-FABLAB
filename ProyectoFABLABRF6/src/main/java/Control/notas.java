package Control;

public class notas{

}
/*
RÚBRICA (escala 0.0 - 5.0):
 *   C1. Clase contenedora FabLab: colecciones y firmas de servicios RF1-RF7: 0.00 / 0.7
 *        FabLab solo tiene un atributo Laboratorio (no colección) y ningún servicio de RF1 a RF7.
 *        No cumple la función de contenedora.
 *   C2. Clases del negocio y atributos según el enunciado: 0.60 / 1.5
 *        Laboratorio completo (0.3). Persona/roles (0.15): +no tiene correo+ y mezcla referencias que
 *        no le corresponden. Curso (0.15): +no tiene código.+ Inscripción (0.15): +participante y
 *        curso son texto+ +y la asistencia es String+. Recurso (0.15): le faltan las cantidades en
 *        uso, dañada y perdida.
 *   C3. Relaciones OO: herencia, todo/parte, clases de asociación, asociaciones: 0.30 / 1.2
 *        Herencia de Persona correcta pero +MaterialSolicitado extends Recurso+ está mal usada
 *        (0.15). Todo/parte con el arreglo dado desde afuera y sin métodos para agregar (0.15).
 *        Inscripción no relaciona objetos (0). Asignación de recursos al curso mal planteada (0).
 *        Curso no conoce Laboratorio ni Instructor (0).
 *   C4. Encapsulamiento, constructores y buenas prácticas: 0.20 / 0.6
 *        Atributos privados con getters y setters, pero hay constructores vacíos que dejan todo en
 *        null, Persona guarda referencias que no le corresponden y la asistencia es String.
 *   C5. Capa de presentación (Swing) con estructura visual y conectada al negocio sin lógica: 0.10 / 1.0
 *        El menú tiene 4 botones y 3 áreas de texto que no corresponden a los RF, y Perfil tiene
 *        campos de registro (0.1). No hay formularios para programar, iniciar/cerrar, certificar ni
 *        informes, y FabLab no está conectado.
 *
 *  NOTA FINAL: 1.2 / 5.0
 *
 *  OBSERVACIONES / POR MEJORAR:
 *   - HERENCIA MAL USADA: MaterialSolicitado extends Recurso. Por qué está mal: heredar significa
 *     'es un'; un MaterialSolicitado sería un Recurso más del inventario, con su propio código,
 *     cantidad total y valor. Lo que se necesita es registrar 'cuántas unidades de un recurso del
 *     laboratorio se le entregaron a un curso', y eso es una RELACIÓN entre Curso y Recurso, no un
 *     tipo de recurso. Con la herencia, cada solicitud crea una copia del recurso y el inventario
 *     real del laboratorio nunca se descuenta. Cómo debe ser: una clase (ej. EntregaRecurso) que
 *     tenga un Curso, un Recurso (atributos, no herencia) y las cantidades entregada, buena, dañada
 *     y perdida.
 *   - RECURSOS ASIGNADOS AL CURSO: Curso tiene una sola Conciliacion, y esta guarda el recurso como
 *     texto (recursoRecibido) y un arreglo de MaterialSolicitado. Por qué está mal: no queda
 *     registrado por cada recurso del laboratorio cuánto se entregó y cuánto volvió bueno, dañado o
 *     perdido, y al ser texto no se puede actualizar el inventario del Recurso real.
 *   - PERSONA CON CURSO Y SOLICITUD: Persona tiene MyCurso y MySolicitud. Por qué está mal: una
 *     persona puede estar en varios cursos, y la relación persona-curso ya la representa la
 *     inscripción, así que se duplica la información. Además a Persona le falta el correo.
 *   - INSCRIPCIÓN CON TEXTOS: SolicitudInscripcion guarda 'participante' y 'cursoFormacion' como
 *     String, y el porcentaje de asistencia también es String. Por qué está mal: con un texto no se
 *     puede llegar al objeto Participante para validar su población objetivo, ni al Curso para
 *     validar cupo. Un error de escritura rompe la relación y no se puede calcular con la
 *     asistencia. Cómo debe ser: atributos de tipo Participante y Curso, y la asistencia como
 *     double.
 *   - CURSO: no tiene código, ni Laboratorio, ni Instructor. Sin ellos no se pueden validar las
 *     reglas de RF2 (capacidad, cruce de horario en el laboratorio, instructor ocupado).
 *   - FABLAB: tiene un solo Laboratorio (no los 5) y ningún servicio de RF1 a RF7. Debe tener las
 *     colecciones de laboratorios, personas, cursos e inscripciones y las firmas de cada RF.
 *   - RECURSO: le faltan las cantidades en uso, dañada y perdida, que se necesitan en RF4, RF5 y
 *     RF7.
 *   - CONSTRUCTORES VACÍOS: Persona(), Curso(), Conciliacion(), etc. dejan todos los atributos en
 *     null y permiten crear objetos sin datos.
 *   - VENTANAS: Menú y Perfil no corresponden a los servicios del enunciado, y no usan FabLab.
 *   - ANOTACIÓN (no afecta la nota): los paquetes deben llamarse Negocio y Presentacion (se usaron
 *     Control y Vista).
 * ==================================================================


//RF2 - correciones
--- arreglar que instructor y laboratorio debe tener un bton para validar que no este ocupado
--- mandar la validacion de fechas a la vista
--- quitar codigo redundante
--- modular las validaciones de laboratorio (validaciones de laboratorio, validacion de cupo
--- poner primero hora y fecha para poder listar laboratorios disponibles a esa hora
--- sumar +1 al codigo al inscribir un curso 
--- listar instructores disponibles A ESA HORA

//RF4 - correciones
--- listar cursos al presionar el combo

//vista


//23/10
añadir notas a cada participante al certificar
--- eliminar la relacion de solicitud a curso si NO sirve O arreglarla
--- cambiar inventario de los recursos asignados del fablab a los recursos de cada laboratorio

 */