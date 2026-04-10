# Apuntes para el parcial del redictado de Orientacion a Objetos 2

## Temas importantes

- **Code Smells**: indicios en el código que pueden sugerir futuras dificultades en el mantenimiento o evolución del software. Ver los distintos code smells.
- **Refactorings**: técnicas para mejorar la estructura del código sin cambiar su comportamiento externo. Ver los distintos refactorings.
- **Refactorings y precondiciones**: condiciones que tienen que cumplirse para poder aplicar un refactoring correctamente. Si estas precondiciones no se cumplen, el refactoring no se puede aplicar.
- **Mecanica general de un refactoring**: se divide en dos pasos principales: (1) Evaluar las precondiciones y (2) Ejecutar los pasos atomicos. Un paso atomico es una transformacion minima y segura. Despues de cada paso se debe compilar el codigo y correr los tests. Cada paso debe mantener el programa funcionando.
- **Patrones de diseño**: soluciones reutilizables a problemas comunes en el diseño de software orientado a objetos. Ver los distintos patrones de diseño.
- **Estudio de un patron**: de cada patron se debe conocer:
  - Nombre.
  - Proposito: cual es el problema que resuelve.
  - Estructura: clases y relaciones que lo componen.
  - Variantes de implementacion: como puede adaptarse el patron.
  - Consecuencias: ventajas y desventajas de usar el patron.
  - Relacion con otros patrones: como se integra en diseños mas complejos.
- **Test Doubles y tipos**

## Pull Up Method en detalle

Objetivo: queremos mover un metodo desde subclases a la superclase.

Antes de aplicar el refactoring Pull Up Method, se deben verificar las siguientes precondiciones:

- EL metodo debe tener la misma firma (nombre, parametros, tipo de retorno) en todas las subclases.
- Debe tener comportamiento equivalente en todas las subclases.

Pasos para aplicar el refactoring.

1. Inspeccionar los metodos: verificar que los metodos son identicos en las subclases.
2. Si difieren en firma, debemos unificarlos: ajustamos los nombres, parametros y tipos de retorno para que coincidan.
3. Creamos el metodo nuevo en la superclase: Copiamos ahi el cuerpo de uno de los metodos.
4. Si usa campos de la subclase, debemos aplicar Pull Up Field o Self Encapsulate Field.
5. Borrar el metodo en una subclase y compilar.
6. Repetir el paso anterior para las demas subclases.
7. Revisar los lugares donde se llama al metodo: es posible que haya que reemplazar tipos concretos por la superclase comun.

## Estudio de Template Method

- Nombre: Template Method.
- Proposito: define el esqueleto de un algoritmo en un metodo, permitiendo que las subclases redefinan ciertos pasos sin cambiar la estructura del algoritmo. Se suele utilizar cuando:
  - Existen diferentes variantes de un algoritmo que comparten una misma estructura.
  - Cuando hay codigo duplicado entre subclases.
  - Cuando se quiere forzar un orden de pasos fijos pero permitir variaciones en algunos de ellos.
  - Cuando se quiere controlar como las subclases pueden extender el comportamiento (guiño a Frameworks whitebox).
- Estructura:

  - AbstractClass:
    - Define el algoritmo en un unico metodo (template method).
    - Declara metodos abstractos para los pasos variables.
    - Puede ofrecer implementaciones por defecto para algunos pasos.
  - ConcreteClass:
    - Proporciona las implementaciones concretas de los pasos variables.
    - Hereda el esqueleto del algoritmo (no lo cambia)
  - Consecuencias:

    - Pros:

      - Reuso de codigo: el esqueleto del algoritmo vive en un unico lugar.
      - Inversion de control: el flujo principal esta en la superclase, las subclases solo implementan pasos. Esto se conoce como el principio Hollywood "No me llames, yo te llamo".
      - Hook methods: tenemos dos tipos:
        - Metodos abstractos: obligatorios de redefinir
        - Metodos con implementacion por defecto: opcionales de redefinir
        - Ambos hooks permiten que las subclases "enganchen" su comportamiento sin romper el algoritmo principal.

    - Contras:

      - Las subclases pueden volverse complejas: si el algoritmo requiere de muchos pasos, cada subclase debe implementar todos esos pasos. Esto puede convertirse en una carga.
      - Aumento de acoplamiento vertical: las subclases dependen fuertemente de la estructura definida en la superclase.

Funcion en diseños OO:
El Template Method aparece una y otra vez en consecuencia de:

- Eliminar codigo duplicado (code smell: Duplicated Code, refactoring: Extract Method + Template Method).
- Unificar comportamiento comun de subclases (code smell: Divergent Change, refactoring: Pull Up Method + Template Method).
- Aplicar el refactoring Form Template Method.
- Organizar algoritmos complejos con pasos variables (code smell: Long Method, refactoring: Extract Method + Template Method).

Este patron es la base para:

- Strategy: cuando se quiere desacoplar aun mas el comportamiento variable. En lugar de tener subclases, se usan objetos Strategy que implementan la variacion.
- Builder: cuando los pasos son muchos. Cada paso puede ser un metodo en el Builder, y el Template Method define el orden de construccion.
- Frameworks: cuando se necesita control centralizado

## Refactorings hacia patrones

1. **Form Template Method**: consiste en identificar codigo duplicado en subclases y extraerlo a un metodo en la superclase que define el esqueleto del algoritmo, dejando los pasos variables para que las subclases los implementen.
2. **Extract Adapter**: consiste en crear un adaptador para que una clase existente pueda cumplir con una nueva interfaz sin modificar su codigo original.
3. **Replace implicit tree with composite**: consiste en reemplazar una estructura de datos jerarquica representada por condicionales anidados con una estructura de objetos compuesta que representa la misma jerarquia.
4. **Replace conditional logic with strategy**: consiste en reemplazar condicionales que seleccionan comportamientos con una familia de objetos Strategy que encapsulan esos comportamientos.
5. **Replace State-Altering conditionals with State**: consiste en reemplazar condicionales que dependen del estado de un objeto con una clase State que encapsula el comportamiento asociado a cada estado.
6. **Move embellishment to decorator**: consiste en mover funcionalidades adicionales de una clase a un Decorator que envuelve la clase original, permitiendo agregar o quitar funcionalidades dinamicamente.

## Soluciones a codigo duplicado (Duplicated Code)

Tenemos dos opciones:

- User Extract Method y Pull Up Method: a veces con hacer esto es suficiente.
- Usar Form Template Method: Cuuando el codigo es similar pero tiene variaciones por clase.

## Mecanica del Refactoring Form Template Method

1. Identificar el metodo similar
2. Extraer en metodos identicos o unicos. Separar los pasos que son 100% iguales en metodos identicos, y los pasos que cambian en metodos unicos.
3. Aplicar Rename Method sobre los metodos unicos, para que tengan la misma firma pero distinto cuerpo.
4. Compilar y testear.
5. Hacer Rename Method sobre el metodo generalizado, para que los nombres de cada paso coincidan.
6. Hacer Pull Up Method para el esqueleto. El template sube a la superclase.
7. Definir metodos abstractos para los pasos variables.
8. Compilar y testear, hasta llegar al patron perfectamente implementado.

## Patrones importantes

- Template Method
- Strategy
- State
- Composite
- Builder
- Decorator
- Adapter
- Proxy

## Patron Proxy en detalle

El patron proxy es un patron del tipo Wrapper que preporciona un objeto apoderado que maneja el acceso costoso a un objeto. Es clave entender el concepto de costoso. Razones por las que usar un proxy:

- El objeto real está en remoto (RPC o Servidor): el costo aca es la latencia de red. Por lo tanto, un proxy permite mejorar el rendimiento al manejar la comunicación de manera eficiente.
- El objeto real tarda mucho en crearse (Imagen grande o BD): el costo aca es el tiempo de inicialización. Un proxy puede retrasar la creación del objeto real hasta que sea realmente necesario (Lazy Initialization).
- El objeto real necesita control de permiso: el costo aca es la seguridad. Un proxy puede verificar permisos antes de permitir el acceso al objeto real.
- El objeto real requiere lazy initialization: el costo aca es el uso de recursos. Un proxy puede crear el objeto real solo cuando se necesita, ahorrando recursos hasta ese momento.

Tipos de proxies mas comunes:

- **Virtual Proxy**: carga un objeto pesado solo cuando se necesita.
- **Remote Proxy**: hace que un objeto remoto parezca local.
- **Protection Proxy**: controla permisos de acceso y roles.
- **Smart Proxy**: agrega responsabilidades como logging. Logging consiste en registrar informacion sobre el acceso al objeto real, como quien lo accede y cuando.

## Test Doubles

Un test double es un "doble de prueba" que se utiliza en contextos de pruebas unitarias. Cuando estamos testeando un metodo (SUT) este metodo puede realiar llamadas a metodos de otros objetos (dependencias), pero estas dependencias puede que no existan al momento de testear o que sean costosas de usar (por ejemplo, una base de datos o un servicio web). Para solucionar esto, usamos test doubles que simulan el comportamiento de estas dependencias.

Entonces un test double es un objeto que reemplaza al objeto real que el SUT necesita.

Existen 4 tipos principales de test doubles que se pueden utilizar segun la necesidad:

1. **Stub**: es el tipo mas simple. Implementa la interfaz que espera el SUT sin agregar logica, por dentro esta vacio. Se usa cuando la dependencia no interesa, solo importa el objeto para mandarle el mensaje.
2. **Spy**: es un stub que ademas registra informacion sobre como fue utilizado. Se utiliza en casos donde se quiere verificar la cantidad de veces que se reciben los mensajes o los parametros con los que se llaman.
3. **Mock**: es un spy pero que ademas puede implementar logica de dominio. Se usa cuando se quiere verificar que las interacciones se hagan en cierto orden o con ciertos parametros.
4. **Fake**: es el test double mas completo. Es un Mock que implementa toda la logica de dominio necesaria para que el SUT funcione correctamente. Se utiliza cuando se quiere tener un comportamiento realista sin usar la dependencia real.

## Evaluacion de un diseño

Cuando se aplica un patron de diseño, es importante evaluar si esta bien implementado siguiendo estos pasos:

1. La estructura del patron esta bien definida? Se deben verificar las clases y relaciones que componen el patron.
2. Las clases implementadas corresponden a los participantes del patron? Cada clase debe cumplir con el rol que le corresponde en el patron.
3. El conocimiento está bien distribuido? Cada clase debe tener la responsabilidad adecuada sin sobrecargarla.
4. Las colaboraciones respetan el patron? Se deben revisar las interacciones entre las clases para asegurar que siguen el flujo definido por el patron.
5. Se consideran detalles de implementacion? Es importante verificar que las variantes y detalles de implementacion del patron se hayan aplicado correctamente.

Evaluar el contexto, relacion del patron con el problema real:

1. El problema es acorde al patron? Se debe asegurar que el patron elegido es adecuado para resolver el problema planteado.
2. Los beneficios son acorde a sus consecuencias? Se deben analizar las ventajas y desventajas de usar el patron en el contexto especifico.
3. Los beneficios superan los costos? Se debe evaluar si las mejoras en el diseño justifican la complejidad adicional introducida por el patron.

## Code smells importantes

1. Divergent Change: cuando una clase sufre muchos cambios por diferentes razones.
2. Shotgun Surgery: cuando un cambio requiere modificar muchos puntos en el codigo.
3. Duplicated Code: cuando el mismo codigo aparece en varios lugares.
4. Long Method: cuando un metodo es demasiado largo y complejo.
5. Feature Envy: cuando un metodo accede excesivamente a los atributos o metodos de otra clase.
6. Data Clumps: cuando ciertos datos siempre aparecen juntos en varias clases o metodos.
7. Large Class: cuando una clase tiene demasiadas responsabilidades o atributos.
8. Data Class: cuando una clase solo contiene datos sin logica de negocio.
9. Innappropriate Intimacy: cuando una clase accede a detalles internos de otra clase de manera inapropiada. La diferencia con Feature Envy es que aca la relacion entre clases es mas fuerte y se viola el encapsulamiento.
10. Message Chains: cuando una secuencia larga de llamadas a metodos es necesaria para obtener un resultado.
11. Primitive Obsession: cuando se usan tipos primitivos en lugar de clases para representar conceptos del dominio.
12. Switch Statements: cuando se usan muchos condicionales para manejar diferentes casos.
13. Speculative Generality: cuando se agrega codigo o estructuras que no son necesarias en el momento, pero se anticipa que podrian ser utiles en el futuro.
14. Temporary Field: cuando un atributo de una clase solo se usa en ciertos casos o momentos, lo que puede llevar a confusiones.
15. Refused Bequest: cuando una subclase no utiliza o necesita los metodos o atributos heredados de su superclase.
16. Comments: cuando hay muchos comentarios en el codigo, lo que puede indicar que el codigo no es claro por si mismo.
17. Loops: cuando hay bucles complejos que pueden ser simplificados o extraidos a metodos separados.
18. Dead Code: cuando hay codigo que nunca se ejecuta o se usa.
19. Large Parameter List: cuando un metodo tiene demasiados parametros, lo que dificulta su uso y mantenimiento.
20. Type Code: cuando se usan condicionales basados en tipos para manejar diferentes comportamientos en lugar de usar polimorfismo.
21. Magic Numbers: cuando se usan numeros literales en el codigo sin un significado claro.

## Refactorings generales

1. Extract Method: extraer un fragmento de codigo a un nuevo metodo con un nombre descriptivo.
2. Inline Method: reemplazar una llamada a un metodo con el cuerpo del metodo.
3. Rename Method: cambiar el nombre de un metodo para que sea mas descriptivo.
4. Move Method: mover un metodo a otra clase donde tenga mas sentido.
5. Pull Up Method: mover un metodo desde subclases a la superclase comun.
6. Push Down Method: mover un metodo desde la superclase a las subclases que lo usan.
7. Extract Class: crear una nueva clase a partir de atributos y metodos relacionados en una clase existente.
8. Inline Class: eliminar una clase y mover sus atributos y metodos a otra clase.
9. Replace Temp with Query: reemplazar una variable temporal con un metodo que calcule su valor.
10. Replace Method with Method Object: convertir un metodo complejo en una clase separada que encapsule su logica.
11. Introduce Parameter Object: crear una nueva clase para agrupar varios parametros relacionados de un metodo.
12. Remove Parameter: eliminar un parametro innecesario de un metodo.
13. Form Template Method: extraer codigo comun de subclases a un metodo en la superclase que define el esqueleto del algoritmo.
14. Replace Inheritance with Delegation: reemplazar una relacion de herencia con una relacion de delegacion.
15. Replace Delegation with Inheritance: reemplazar una relacion de delegacion con una relacion de herencia.
16. Encapsulate Field: crear metodos getter y setter para un atributo y hacer el atributo privado.
17. Self Encapsulate Field: usar los metodos getter y setter dentro de la clase en lugar de acceder directamente al atributo.
18. Introduce Null Object: crear una clase Null Object que implemente la misma interfaz que una clase concreta, pero representa la ausencia de un objeto real.
19. Replace Conditional with Polymorphism: reemplazar condicionales que seleccionan comportamientos con polimorfismo.
20. Replace Magic Number with Symbolic Constant: reemplazar numeros literales con constantes con nombres descriptivos.
