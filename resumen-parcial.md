# Resumen para el parcial de promoción 24/10/2025

## Temas a cubrir

- <a href="#patrones-de-diseño">Patrones de diseño (10)</a>
- <a href="#code-smells">Code Smells (15)</a>
- <a href="#refactorings">Refactorings (21)</a>

# Patrones de diseño

Los patrones de diseño son soluciones reutilizables a problemas comunes en el diseño de software. Son plantillas que pueden ser aplicadas en diferentes contextos para resolver problemas específicos de diseño.

## Adapter

El patrón Adapter permite que dos interfaces incompatibles colaboren. Actúa como un intermediario entre dos sistemas, traduciendo las solicitudes de uno al otro. Se tiene un cliente que ejecuta metodos de clases bien definidas, pero se quiere usar una clase que no cumple con la interfaz esperada por el cliente. El Adapter utiliza la interfaz que espera el cliente y dentro de sus metodos llama a los métodos de la clase que se quiere adaptar.

<img src="./resumen-parcial/adapter.png" alt="Diagrama de Adapter" width="700"/>

## Template Method

El patrón Template Method define el esqueleto de un algoritmo en una operación, delegando algunos pasos a subclases. Permite que las subclases redefinan ciertos pasos de un algoritmo sin cambiar su estructura. Ejemplo: una clase abstracta define un método plantilla que contiene la estructura del algoritmo, dentro de este metodo plantilla se llaman a los metodos que forman los "pasos" del algoritmo. Algunas de estas operaciones pueden ser abstractas, permitiendo que las subclases las implementen según sus necesidades. Se utiliza cuando hay ciertas partes de un algoritmo que se necesita variar, entonces esa logica aparte es implementada en las subclases.

<img src="./resumen-parcial/template-method.png" alt="Diagrama de Template Method" width="700"/>

## Strategy

El patrón Strategy permite definir una familia de algoritmos, encapsular cada uno y hacerlos intercambiables. Permite que el algoritmo varíe independientemente de los clientes que lo utilizan. Se tiene una interfaz común para todos los algoritmos, y diferentes implementaciones concretas de esa interfaz. El cliente puede seleccionar el algoritmo que desea utilizar en tiempo de ejecución.

Ejemplo: Una clase Context que tiene una referencia a una estrategia (interfaz). El context dentro de sus metodos ejecuta los metodos de la estrategia. Como todas las estrategias implementan la misma interfaz, el context puede ejecutar cualquier estrategia que se le asigne. Entonces en tiempo de ejecucion, se puede cambiar la estrategia que tiene como referencia el context. Para esto, el cliente debe conocer todas las estrategias disponibles para poder asignarselas al context.

<img src="./resumen-parcial/strategy.png" alt="Diagrama de Strategy" width="700"/>

## State

El patrón State permite a un objeto alterar su comportamiento cuando su estado interno cambia. El objeto parecerá cambiar su clase. Se tiene una interfaz común para todos los estados, y diferentes implementaciones concretas de esa interfaz. El contexto (objeto principal) tiene una referencia al estado actual y delega las solicitudes al estado actual.

Ejemplo: Una clase Context (objeto principal) es seteado por un cliente con un estado inicial. El context, dentro de sus metodos, va a ejecutar el comportamiento que tenga este estado mediante sus metodos. Como todos los estados implementan la misma interfaz, el context implicitamente puede ejecutar cualquier estado que se le asigne. Entonces en tiempo de ejecucion, el estado actual del context puede cambiar, y con esto el comportamiento del context tambien cambia.

Es crucial entender que, a diferencia del patron Strategy, en el patron State, los estados cambian por si mismos, no por el cliente. Cuando el context ejecuta un metodo del estado actual, este estado tiene una referencia al context para poder cambiar el estado luego de ejecutar su logica. Por ende, un estado debe conocer todos los estados que salen de el para poder cambiarlos.

<img src="./resumen-parcial/state.png" alt="Diagrama de State" width="700"/>

## Composite

El patrón Composite permite tratar objetos individuales y composiciones de objetos de manera uniforme. Se utiliza para representar jerarquías de objetos donde los objetos pueden ser tanto hojas (elementos individuales) como contenedores (objetos que contienen otros objetos). Se tiene una interfaz común para todos los componentes, ya sean hojas o contenedores. Los contenedores pueden contener otros componentes, permitiendo construir estructuras jerárquicas.

Ejemplo: Una interfaz Component define operaciones comunes para hojas y contenedores. Las clases Leaf representan elementos individuales y las clases Composite representan contenedores que pueden contener otros componentes. Los clientes interactúan con los componentes a través de la interfaz común, sin preocuparse si están tratando con una hoja o un contenedor. Cuando se ejecuta un metodo de la interfaz, si es una hoja, se ejecuta su logica. Si es un contenedor, este puede iterar sobre sus hijos y ejecutar el mismo metodo en cada uno de ellos.

Al ejecutar un metodo en un objeto raiz de la jerarquia, este puede propagar la llamada a todos sus hijos, permitiendo operaciones recursivas en toda la estructura.

<img src="./resumen-parcial/composite.png" alt="Diagrama de Composite" width="700"/>

## Builder

El patrón Builder permite construir objetos complejos paso a paso. Se utiliza para separar la construcción de un objeto complejo de su representación, permitiendo crear diferentes representaciones del mismo objeto. Se tiene una clase abstracta Builder que define los pasos para construir el objeto, y una clase Director que utiliza el Builder para construir el objeto siguiendo una secuencia específica. El cliente puede elegir qué tipo de Builder utilizar para crear diferentes representaciones del objeto. Un Builder concreto puede sobreescribir los pasos definidos en la clase abstracta para personalizar la construcción del objeto.

Ejemplo: Se quiere construir un objeto complejo (Producto) que tiene varios componentes (parteA, parteB, parteC). Se define una clase abstracta Builder que tiene metodos para construir cada parte del Producto. Luego, se crean clases concretas de Builder que implementan estos metodos para construir diferentes versiones del Producto, como Producto1 y Producto2, que tienen diferentes valores para sus partes. La clase Director utiliza un Builder para construir el Producto siguiendo una secuencia específica de pasos. El cliente puede elegir qué tipo de Builder utilizar para crear diferentes representaciones del Producto. Por ende el cliente debe conocer las diferentes clases concretas de Builder para poder elegir cual setearle al Director.

<img src="./resumen-parcial/builder.png" alt="Diagrama de Builder" width="700"/>

## Decorator

El patrón Decorator permite agregar responsabilidades adicionales a un objeto de manera dinámica. Se utiliza para extender la funcionalidad de un objeto sin modificar su estructura original. Se tiene una interfaz común para el objeto original y los decoradores. Los decoradores contienen una referencia al objeto que envuelven y pueden agregar su propia funcionalidad antes o después de delegar las llamadas al objeto envolvido.

Ejemplo: Se tiene un objeto original (Componente) al cual se le quiere agregar funcionalidades adicionales, o no, según se necesite, sin alterar su estructura. Se define una interfaz Componente que tiene los metodos que se quieren ejecutar. Luego, se crea una clase concreta de Componente (ComponenteConcreto) que implementa estos metodos. Para agregar funcionalidades adicionales, se crean clases Decorador que implementan la misma interfaz Componente y tienen una referencia al Componente que envuelven. Entonces se pueden ir agregando decoradores al Componente original para extender su funcionalidad de manera dinámica. Cada decorador agrega su propia logica antes o despues de llamar a los metodos del Componente que envuelve.

<img src="./resumen-parcial/decorator.png" alt="Diagrama de Decorator" width="700"/>

## Proxy

El patrón Proxy proporciona un sustituto o representante de un objeto para controlar el acceso a él. Se utiliza para agregar una capa de control sobre el acceso a un objeto, permitiendo realizar acciones adicionales antes o después de acceder al objeto real. Se tiene una interfaz común para el objeto real y el proxy. El proxy contiene una referencia al objeto real y puede realizar acciones adicionales antes o después de delegar las llamadas al objeto real.

<img src="./resumen-parcial/proxy.png" alt="Diagrama de Proxy" width="700"/>

## Factory Method

El patrón Factory Method se utiliza para abstraer la creación de objetos, en vez de instanciar objetos directamente con el operador "new", se delega la responsabilidad de la creación a un método especializado llamado "factory method". Este método es responsable de decidir qué clase concreta instanciar y devolverla al cliente.

Este patrón define una clase abstracta que define el factory method el cual devuelve un objeto con una interfaz común. Luego, se crean clases concretas que implementan este factory method para instanciar diferentes tipos de objetos basados en esa interfaz común.

<img src="./resumen-parcial/factory-method.png" alt="Diagrama de Factory Method" width="700"/>

## Type Object

El patrón Type Object permite definir tipos de objetos en tiempo de ejecución en lugar de en tiempo de compilación. Se suele utilizar cuando se necesita crear objetos con diferentes comportamientos o propiedades sin tener que definir una clase separada para cada tipo. Se tiene una clase Type que define las propiedades y comportamientos comunes para todos los tipos de objetos. Luego, se crean instancias de la clase Type para representar diferentes tipos de objetos.

Ejemplo: Se tiene una clase Type que define propiedades como nombre, comportamientoA, comportamientoB. Luego, se crean instancias de Type para representar diferentes tipos de objetos, como Tipo1 y Tipo2, cada uno con sus propias propiedades y comportamientos. Finalmente, cuando se crea el objeto principal (Objeto), se le asigna un Type específico, y el objeto puede utilizar las propiedades y comportamientos definidos en ese Type.

<img src="./resumen-parcial/type-object.png" alt="Diagrama de Type Object" width="700"/>

# Code Smells

Los code smells son indicios en el código que sugieren que podría haber problemas de diseño o mantenimiento. Son las señales de que el código podría beneficiarse de una refactorización para mejorar su calidad y legibilidad.

## Duplicated Code

El código duplicado se refiere a bloques de código que se repiten en múltiples lugares. Esto puede llevar a problemas de mantenimiento, ya que cualquier cambio en el código duplicado debe realizarse en todos los lugares donde aparece. Para resolver este problema, se puede aplicar algún refactoring como:

- **Extract Method**: Extraer el código duplicado en un método separado y luego llamar a ese método desde los lugares donde se encontraba el código duplicado.
- **Form Template Method**: Si el código duplicado es parte de un algoritmo más grande, se puede crear un método plantilla que defina la estructura del algoritmo y luego delegar las partes variables a métodos separados.
- **Pull Up Field/Method**: Si el código duplicado se encuentra en subclases, se puede mover el código común a la superclase para evitar la duplicación.

## Long Method

Un método largo es un método que contiene demasiadas líneas de código, lo que puede dificultar su comprensión y mantenimiento. Los métodos largos suelen ser difíciles de leer y entender, ya que abarcan múltiples responsabilidades o realizan demasiadas tareas. Para resolver este problema, se pueden aplicar refactorings como:

- **Extract Method**: Dividir el método largo en varios métodos más pequeños y específicos, cada uno con una única responsabilidad.
- **Replace Temp with Query**: Si el método largo utiliza variables temporales para almacenar resultados intermedios, se pueden reemplazar esas variables temporales con métodos que devuelvan los resultados directamente.
- **Decompose Conditional**: Si el método largo contiene condicionales complejas, se pueden descomponer esas condicionales en métodos separados para mejorar la legibilidad.

## Large Class

Una clase grande es una clase que tiene demasiadas responsabilidades o contiene demasiados atributos y métodos. Las clases grandes pueden ser difíciles de entender y mantener, ya que abarcan múltiples conceptos o funcionalidades. Para resolver este problema, se pueden aplicar refactorings como:

- **Extract Class**: Dividir la clase grande en varias clases más pequeñas y específicas, cada una con una única responsabilidad.
- **Extract Subclass**: Si la clase grande tiene atributos o métodos que solo son relevantes para un subconjunto de instancias, se puede crear una subclase para encapsular esa funcionalidad.

## Large Parameter List

Una lista de parámetros larga se refiere a un método que tiene demasiados parámetros, lo que puede dificultar su uso y comprensión. Las listas de parámetros largas pueden hacer que el método sea difícil de llamar correctamente y pueden indicar que el método está realizando demasiadas tareas. Para resolver este problema, se pueden aplicar refactorings como:

- **Introduce Parameter Object**: Crear una clase que encapsule varios parámetros relacionados y pasar una instancia de esa clase en lugar de múltiples parámetros individuales.
- **Preserve Whole Object**: Si varios parámetros provienen de un mismo objeto, se puede pasar ese objeto completo en lugar de sus atributos individuales.
- **Replace Parameter with Method**: Si un parámetro puede ser derivado de otros datos disponibles en el contexto, se puede eliminar el parámetro y obtener su valor mediante un método.

## Divergent Change

Un cambio divergente ocurre cuando una clase necesita ser modificada por diferentes razones o funcionalidades. Esto puede llevar a que la clase se vuelva difícil de mantener, ya que cada cambio puede afectar múltiples aspectos de la clase. Para resolver este problema, se pueden aplicar refactorings como:

- **Extract Class**: Dividir la clase en varias clases más pequeñas, cada una con una única responsabilidad.

## Shotgun Surgery

El shotgun surgery ocurre cuando un cambio en el código requiere modificaciones en múltiples lugares dispersos. Esto puede hacer que el mantenimiento del código sea complicado y propenso a errores. Para resolver este problema, se pueden aplicar refactorings como:

- **Move Method/Field**: Si hay métodos o atributos que no pertenecen a la clase grande, se pueden mover a otras clases donde sean más relevantes.

## Feature Envy

El feature envy ocurre cuando un método en una clase utiliza más datos o métodos de otra clase que de su propia clase. Esto puede indicar que el método está en la clase equivocada. Para resolver este problema, se pueden aplicar refactorings como:

- **Move Method**: Mover el método a la clase que contiene los datos o métodos que utiliza con más frecuencia.

## Data Class

Una data class es una clase que contiene principalmente datos y tiene poca o ninguna lógica de negocio. Estas clases suelen ser simples contenedores de datos y pueden indicar un diseño deficiente. Para resolver este problema, se pueden aplicar refactorings como:

- **Move Method/Field**: Mover métodos o atributos relevantes a la data class para encapsular la lógica relacionada con los datos.

## Switch Statements

Los switch statements pueden ser problemáticos cuando se utilizan para manejar múltiples casos que podrían beneficiarse de un enfoque más orientado a objetos. Se suele dar en casos con muchos condicionales que dependen del tipo de un objeto. Para resolver este problema, se pueden aplicar refactorings como:

- **Replace Conditional with Polymorphism**: Crear una jerarquía de clases donde cada clase maneje su propio comportamiento en lugar de utilizar un switch statement.

## Speculative Generality

La speculative generality ocurre cuando se introduce complejidad en el código para manejar casos que no son necesarios en el momento, es decir, se anticipan necesidades futuras que pueden no materializarse. Esto puede llevar a un código innecesariamente complicado y difícil de mantener. Para resolver este problema, se pueden aplicar refactorings como:

- **Collapse Hierarchy**: Si hay clases o interfaces que no se utilizan o no son necesarias, se pueden eliminar para simplificar el diseño.
- **Inline Class**: Si una clase no tiene suficiente funcionalidad para justificar su existencia, se puede eliminar y mover su funcionalidad a otra clase.
- **Remove Parameter**: Si un parámetro en un método no es necesario, se puede eliminar para simplificar la firma del método.

## Message Chains

Una message chain ocurre cuando un objeto accede a otro objeto, que a su vez accede a otro objeto, y así sucesivamente. Esto puede llevar a un código difícil de leer y mantener, ya que el acceso a los datos se vuelve complicado. Para resolver este problema, se pueden aplicar refactorings como:

- **Hide Delegate**: Crear métodos en la clase original que encapsulen el acceso a los objetos intermedios, reduciendo la cadena de mensajes.
- **Extract Method**: Extraer la cadena de mensajes en un método separado para mejorar la legibilidad.
- **Move Method**: Mover el método que inicia la cadena de mensajes a la clase que contiene los datos necesarios para evitar la cadena.

## Middle man

Un middle man es una clase que simplemente delega la mayoría de sus responsabilidades a otra clase, sin agregar mucha lógica propia. Esto puede indicar que la clase middle man no es necesaria y puede ser eliminada para simplificar el diseño. Para resolver este problema, se pueden aplicar refactorings como:

- **Remove Middle Man**: Eliminar la clase middle man y permitir que los clientes interactúen directamente con la clase a la que se delega.

## Inappropriate Intimacy

El inappropriate intimacy (intimidad inapropiada) ocurre cuando dos clases tienen un conocimiento excesivo entre sí, es decir, una clase accede a los datos o métodos privados de otra clase de manera inapropiada o demasiado frecuente. Esto puede llevar a un acoplamiento fuerte entre las clases, lo que dificulta el mantenimiento y la evolución del código. Para resolver este problema, se pueden aplicar refactorings como:

- **Move Method/Field**: Mover métodos o atributos relevantes a la clase que los utiliza con más frecuencia para reducir la dependencia entre las clases.

## Refused Bequest

El refused bequest (rechazo de herencia) ocurre cuando una subclase hereda métodos o atributos de una superclase que no utiliza o necesita. Esto puede indicar un diseño deficiente en la jerarquía de clases. Para resolver este problema, se pueden aplicar refactorings como:

- **Push Down Method/Field**: Mover métodos o atributos de la superclase a las subclases que los utilizan, eliminándolos de la superclase si no son necesarios allí.

## Comments

El uso excesivo de comentarios en el código puede ser un indicio de que el código no es lo suficientemente claro o legible por sí mismo. Los comentarios deben ser utilizados para explicar el "por qué" del código, no el "qué" o "cómo", ya que el código bien escrito debería ser autoexplicativo. Para resolver este problema, se pueden aplicar refactorings como:

- **Extract Method**: Dividir el código en métodos más pequeños y específicos con nombres descriptivos que expliquen su propósito, reduciendo la necesidad de comentarios.
- **Rename Variable/Method/Class**: Cambiar los nombres de variables, métodos o clases para que sean más descriptivos y claros, mejorando la legibilidad del código.

# Refactorings

Los refactorings son técnicas para mejorar la estructura interna del código sin cambiar su comportamiento externo. Se utilizan para mejorar la legibilidad, mantenibilidad y extensibilidad del código. Un refactoring se caracteriza por tener una estructura clara, un propósito definido (el porqué se realiza) y un conjunto de pasos para llevarlo a cabo.

## Extract Method

El refactoring Extract Method consiste en tomar un fragmento de código dentro de un método y moverlo a un nuevo método separado. Esto se hace para mejorar la legibilidad y reutilización del código, así como para reducir la complejidad de los métodos largos.

Pasos para realizar Extract Method:

1. Crear un nuevo método con un nombre descriptivo que refleje la funcionalidad del fragmento de código.
2. Copiar el fragmento de código seleccionado al nuevo método.
3. Analizar las variables locales utilizadas en el fragmento de código. Si hay variables locales que solo se utilizan dentro del fragmento, se mueve su declaración al nuevo método. Si hay variables locales que se modifican dentro del fragmento y se utilizan fuera de él, si es solo una variable, se puede devolver su valor desde el nuevo método. Si son múltiples variables, no se puede aplicar Extract Method directamente.
4. Pasar como parametro al nuevo metodo las variables que el nuevo metodo lee y que no son locales de este.
5. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Replace Temp with Query

El refactoring Replace Temp with Query consiste en reemplazar una variable temporal que almacena un valor calculado con un método que devuelve ese valor. Esto se hace para mejorar la legibilidad del código y reducir la cantidad de variables temporales.

Pasos para realizar Replace Temp with Query:

1. Identificar las variables temporales con una única asignación, es decir, variables que se asignan un valor una sola vez y luego se utilizan en varias partes del código. Si la variable temporal se asigna múltiples veces, no se puede aplicar este refactoring directamente, es mejor usar Split Temporal Variable.
2. Extraer el cálculo que asigna el valor a la variable temporal en un nuevo método con un nombre descriptivo. Hay que tener cuidado con los efectos secundarios que pueda tener el cálculo, es decir, si el cálculo modifica alguna variable o estado del objeto, no se puede aplicar este refactoring directamente, es mejor usar Separate Query from Modifier.
3. Reemplazar todas las referencias a la variable temporal con llamadas al nuevo método.
4. Eliminar la declaración de la variable temporal y su asignación original.
5. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado

## Split temporal variable

El refactoring Split Temporal Variable consiste en dividir una variable temporal que se utiliza para almacenar diferentes valores en diferentes momentos en múltiples variables temporales, cada una con un propósito específico. Esto se hace para mejorar la claridad y la intención del código.

Pasos para realizar Split Temporal Variable:

1. Cambiar el nombre de la variable temporal original para reflejar su primer propósito. Siempre tener cuidado que las diferentes asignaciones de la variable temporal no sean del tipo i=i+1, i=i\*2, etc. Si es así, no se puede aplicar este refactoring directamente.
2. Declarar la nueva variable temporal como "final" si es posible, para indicar que su valor no cambiará después de la asignación inicial.
3. Reemplazar las referencias a la variable temporal original con la nueva variable temporal en el primer contexto.
4. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
5. Repetir los pasos 1 a 4 para cada asignación posterior de la variable temporal original, creando nuevas variables temporales según sea necesario.

## Separate Query from Modifier

El refactoring Separate Query from Modifier consiste en dividir un método que realiza tanto una consulta (devuelve un valor) como una modificación (cambia el estado del objeto) en dos métodos separados: uno para la consulta y otro para la modificación. Esto se hace para mejorar la claridad y la intención del código.

Pasos para realizar Separate Query from Modifier:

1. Crear un nuevo método para la consulta, que devuelva el valor calculado sin modificar el estado del objeto. Si el valor retornado es un valor temporal, se puede aplicar Replace Temp with Query en este nuevo metodo.
2. Modificar el método original para que solo realice la modificación del estado del objeto y devuelva el valor de la consulta llamando al nuevo método de consulta.
3. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado
4. Reemplazar las llamadas al método original con llamadas al nuevo método de consulta cuando solo se necesite el valor calculado.

## Form Template Method

El refactoring Form Template Method consiste en identificar un patrón común en varios métodos similares y extraer ese patrón en un método plantilla (template method) en una superclase. Los métodos específicos de las subclases luego implementan los pasos variables del algoritmo definido en el método plantilla. Esto se hace para mejorar la reutilización del código y reducir la duplicación.

Este refactoring se suele aplicar luego de haber aplicado Replace conditional with Polymorphism, ya que al tener diferentes subclases con comportamientos específicos, se puede identificar un patrón común en esos comportamientos.

Pasos para realizar Form Template Method:

1. Descomponer los métodos similares en pasos comunes y pasos variables.
2. Usar Pull Up Method para mover los pasos comunes a la superclase.
3. Para los pasos variables, usar Rename Method para darles nombres descriptivos y luego usar Pull Up Method para mover las firmas de estos métodos a la superclase como métodos abstractos.
4. Implementar los métodos abstractos en las subclases con la lógica específica de cada subclase.
5. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Pull Up Field/Method

El refactoring Pull Up Field/Method consiste en mover un campo o método común de varias subclases a su superclase. Esto se hace para mejorar la reutilización del código y reducir la duplicación.

Pasos para realizar Pull Up Field/Method:

1. Inspeccionar los metodos o campos comunes para asegurarse de que son idénticos. Si los metodos parecen hacer cosas similares pero no son idénticos, usar Algorithm Substitution en uno de ellos para que sean idénticos, es decir, hacer que ambos metodos llamen a un mismo metodo que contenga la logica comun.
2. Si los metodos o campos tienen diferentes definiciones (por ejemplo, diferentes tipos de retorno o diferentes nombres), usar Rename Method/Field para hacer que sean idénticos antes de moverlos.
3. Crear el método o campo en la superclase, copiar la definición y la implementación desde una de las subclases, ajustar y luego eliminar la definición de las subclases.
4. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Decompose Conditional

El refactoring Decompose Conditional consiste en descomponer una estructura condicional compleja (como un if-else o switch statement) en métodos separados para cada condición o caso. Esto se hace para mejorar la legibilidad y la mantenibilidad del código.

Pasos para realizar Decompose Conditional:

1. Extraer cada condición o caso en un método separado con un nombre descriptivo que refleje su propósito.
2. Reemplazar la estructura condicional original con llamadas a los nuevos métodos.
3. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Extract Class

El refactoring Extract Class consiste en dividir una clase grande en varias clases más pequeñas y específicas, cada una con una única responsabilidad. Esto se hace para mejorar la claridad y la organización del código, así como para facilitar su mantenimiento y evolución.

Pasos para realizar Extract Class:

1. Decidir como dividir las responsabilidades de la clase original en nuevas clases. Identificar los atributos y métodos que pertenecen a cada nueva clase.
2. Crear una nueva clase para cada conjunto de responsabilidades identificado.
3. Usar Move Field para mover los atributos relevantes de la clase original a las nuevas clases.
4. Compilar y testear despues de cada move.
5. Usar Move Method para mover los métodos relevantes de la clase original a las nuevas clases. Comenzar con los metodos de 'bajo nivel' (segun su complejidad) y luego continuar con los de 'alto nivel'.
6. Compilar y testear despues de cada move.
7. Revisar y reducir las interfaces de cada clase.
8. Decidir si exponer las nuevas clases a los clientes o mantenerlas encapsuladas dentro de la clase original. Si se decide encapsularlas, se pueden agregar métodos delegadores en la clase original para interactuar con las nuevas clases.

## Extract Subclass

El refactoring Extract Subclass consiste en crear una nueva subclase a partir de una clase existente para encapsular un conjunto específico de atributos y comportamientos que son relevantes solo para un subconjunto de instancias de la clase original. Esto se hace para mejorar la claridad y la organización del código.

Pasos para realizar Extract Subclass:

1. Definir la nueva subclase con un nombre descriptivo que refleje su propósito.
2. Crear los constructores necesarios en la nueva subclase para inicializar los atributos heredados de la superclase. Si se quiere ocultar el uso de esa subclase al cliente, se puede usar Replace Constructor with Factory Method en la superclase para que el cliente no tenga que instanciar directamente la subclase.
3. Identificar todas las llamadas al constructor de la superclase. Si algunas de estas llamadas crean instancias que deberían ser de la nueva subclase, reemplazar esas llamadas para que creen instancias de la nueva subclase en su lugar. Si el constructor de la subclase necesita disintos parametros, usar Rename Method para cambiar eso. Tambien sirve para eliminar algun parametro del constructor de la superclase que no es necesario en la subclase.
4. Usar Push Down Method/Field para mover los métodos y atributos relevantes de la superclase a la nueva subclase.
5. Eliminar cualquier atributo que de informacion sobre la jerarquia de clases que ya no sea necesario.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Introduce Parameter Object

El refactoring Introduce Parameter Object consiste en reemplazar varios parámetros de un método con un único objeto que los contenga. Esto se hace para mejorar la legibilidad del código y reducir la complejidad de los métodos.

Pasos para realizar Introduce Parameter Object:

1. Crear una nueva clase que contenga los parámetros que se van a agrupar. Esta clase debe tener atributos para cada parámetro y un constructor para inicializarlos. Hacer que esta clase sea inmutable si es posible.
2. Compilar.
3. Usar Add Parameter para agregar un nuevo parámetro al método que acepte una instancia de la nueva clase. Add Parameter agrega el nuevo parametro al final de la lista de parametros.
4. Por cada parametro en el objeto, reemplazar todas las referencias a los parametros individuales en el metodo con llamadas al objeto para obtener los valores necesarios.
5. Eliminar los parametros individuales del método.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
7. Luego de eliminar los parametros individuales, verificar el comportamiento para ver si es necesario usar Move Method/Field para mover el nuevo objeto a otra clase.

## Preserve Whole Object

El refactoring Preserve Whole Object consiste en reemplazar el paso de un objeto como parámetro a un método con el objeto completo. Esto se hace para mejorar la legibilidad del código y reducir la complejidad de los métodos.

Pasos para realizar Preserve Whole Object:

1. Crear un nuevo parametro en el método que acepte el objeto completo en lugar de sus atributos individuales.
2. Compilar y testear.
3. Determinar que parametros individuales pueden ser reemplazados por el objeto completo.
4. Reemplazar todas las referencias a los parametros individuales en el método con llamadas al objeto completo para obtener los valores necesarios.
5. Eliminar los parametros individuales del método.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
7. Repetir los pasos 3 a 6 para cada parametro individual que pueda ser reemplazado por el objeto completo.
8. Eliminar y ajustar los parametros del método en todas las llamadas a este.

## Replace Parameter with Method

El refactoring Replace Parameter with Method consiste en reemplazar un parámetro de un método con una llamada a un método que encapsula la lógica para obtener ese valor. Esto se hace para mejorar la legibilidad del código y reducir la complejidad de los métodos.

Pasos para realizar Replace Parameter with Method:

1. Si es necesario, usar Extract Method para extraer la lógica que calcula el valor del parámetro en un nuevo método con un nombre descriptivo.
2. Reemplazar todas las referencias al parámetro en el método con llamadas al nuevo método
3. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
4. Eliminar el parámetro del método.

## Move Method/Field

El refactoring Move Method/Field consiste en mover un método o campo de una clase a otra clase donde sea más relevante o apropiado. Esto se hace para mejorar la cohesión de las clases y reducir el acoplamiento entre ellas.

Un code smell que indica que se debe aplicar este refactoring es el Feature Envy, cuando un método utiliza más datos o métodos de otra clase que de su propia clase. Otro code smell es el Inappropriate Intimacy, cuando dos clases tienen un conocimiento excesivo entre sí.

Pasos para realizar Move Method/Field:

1. Examinar si hay mas de un metodo o campo que se pueda mover a la misma clase destino. Si es así, se deben mover todos juntos.
2. Verificar en las subclases si el metodo o campo a mover es sobrescrito o utilizado. De ser asi, no se puede aplicar este refactoring directamente.
3. Declarar el método o campo en la clase destino, copiando la definición y la implementación desde la clase original. Se puede ajustar el nombre si es necesario para que tenga sentido en la nueva clase.
4. Copiar el codigo del metodo a mover en la nueva clase. Ajustar las referencias a otros metodos o campos para que apunten a la clase correcta. Si el metodo utiliza datos de la clase original, se deben pasar como parametros al nuevo metodo. Si el metodo incluye excepciones, se debe decidir que clase debe manejar esas excepciones.
5. Compilar la clase destino para asegurarse de que no hay errores.
6. Determinar si el método o campo movido es utilizado en la clase original. Si es así, se debe crear un método delegador en la clase original que llame al método en la clase destino, o una referencia al campo en la clase destino.
7. Eliminar el método o campo original de la clase original.
8. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Replace Conditional with Polymorphism

El refactoring Replace Conditional with Polymorphism consiste en reemplazar una estructura condicional (como un switch statement o una serie de if-else) que selecciona comportamientos basados en el tipo de un objeto con una jerarquía de clases que utiliza polimorfismo para manejar esos comportamientos. Esto se hace para mejorar la claridad y la extensibilidad del código.

Pasos para realizar Replace Conditional with Polymorphism:

1. Crear la jerarquía de clases necesaria, definiendo una superclase abstracta común para los objetos que tienen diferentes comportamientos.
2. Por cada variante en la estructura condicional, crear una subclase que implemente el comportamiento específico para esa variante, redefiniendo el metodo correspondiente de la superclase.
3. Copiar la lógica de cada caso de la estructura condicional en el método correspondiente de cada subclase.
4. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
5. Eliminar la estructura condicional original del código, ya que ahora el comportamiento se maneja a través del polimorfismo.
6. Compilar y ejecutar pruebas nuevamente para asegurarse de que el comportamiento del código sigue siendo correcto.

## Collapse Hierarchy

El refactoring Collapse Hierarchy consiste en eliminar una jerarquía de clases cuando una subclase no agrega suficiente valor o funcionalidad a la superclase. Esto se hace para simplificar el diseño del código y reducir la complejidad innecesaria.

Pasos para realizar Collapse Hierarchy:

1. Identificar que clase de la jerarquia se va a eliminar.
2. Usar Pull Up Method/Field o Pull Down Method/Field segun corresponda para mover todos los metodos y campos relevantes de la clase a eliminar a la clase padre o a las subclases.
3. Compilar y testear.
4. Ajustar las referencias a la clase eliminada en todo el código para que apunten a la clase padre o a las subclases según corresponda.
5. Eliminar la clase de la jerarquía.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Inline Class

El refactoring Inline Class consiste en eliminar una clase que no tiene suficiente funcionalidad para justificar su existencia, moviendo su funcionalidad a otra clase. Esto se hace para simplificar el diseño del código y reducir la complejidad innecesaria.

Pasos para realizar Inline Class:

1. Declarar la interfaz publica de la clase a eliminar en la clase destino, copiando los métodos y atributos relevantes.
2. Cambiar todas las referencias a la clase a eliminar en el código para que apunten a la clase destino.
3. Compilar y testear.
4. Usar Move Method/Field para mover los métodos y atributos relevantes de la clase a eliminar a la clase destino.

## Remove Parameter

El refactoring Remove Parameter consiste en eliminar un parámetro de un método que ya no es necesario o relevante. Esto se hace para simplificar la firma del método y mejorar la legibilidad del código.

Pasos para realizar Remove Parameter:

1. Comprobar si la firma del metodo es implementada por una superclase o subclase. De ser asi, comprobar si la superclase o sublcase utilizan ese parametro. Si es asi, no se puede aplicar este refactoring directamente.
2. Crear un nuevo método con la misma funcionalidad que el método original, pero sin el parámetro que se va a eliminar. Si hay mas de un parametro a eliminar, es mejor eliminarlos todos juntos.
3. Compilar y testear.
4. Reemplazar todas las llamadas al método original con llamadas al nuevo método, eliminando el parámetro correspondiente.
5. Eliminar el método original.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Hide Delegate

El refactoring Hide Delegate consiste en crear métodos en una clase que encapsulen el acceso a los objetos delegados, reduciendo la dependencia directa de los clientes en esos objetos. Esto se hace para mejorar la encapsulación y reducir el acoplamiento entre las clases.

Pasos para realizar Hide Delegate:

1. Por cada metodo en la delegacion, crear un metodo en la clase original que llame al metodo correspondiente en el objeto delegado.
2. Ajustar las referencias en el codigo para que utilicen los nuevos metodos en la clase original en lugar de acceder directamente al objeto delegado.
3. Compilar y ejecutar luego de cada metodo creado.
4. Si ningun cliente necesita acceder directamente al objeto delegado, se puede eliminar la referencia al objeto delegado de la clase original.
5. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Remove Middle Man

El refactoring Remove Middle Man consiste en eliminar una clase que simplemente delega la mayoría de sus responsabilidades a otra clase, permitiendo que los clientes interactúen directamente con la clase a la que se delega. Esto se hace para simplificar el diseño del código y reducir la complejidad innecesaria.

Pasos para realizar Remove Middle Man:

1. Crear métodos delegadores en la clase original (la clase destino) para cada método que los clientes utilizan en la clase middle man.
2. Por cada cliente que utiliza la clase middle man, eliminar las llamadas a los métodos delegadores y reemplazarlas con llamadas directas a la clase a la que se delega.
3. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Push Down Method/Field

El refactoring Push Down Method/Field consiste en mover un método o campo de una superclase a sus subclases cuando solo es relevante para algunas de ellas. Esto se hace para mejorar la cohesión de las clases y reducir el acoplamiento entre ellas.

Pasos para realizar Push Down Method/Field:

1. Declarar el metodo o campo en cada subclase relevante, copiando la definición y la implementación desde la superclase.
2. Eliminar el método o campo original de la superclase.
3. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.

## Rename Variable/Method/Class

El refactoring Rename Variable/Method/Class consiste en cambiar el nombre de una variable, método o clase para que sea más descriptivo y refleje mejor su propósito. Esto se hace para mejorar la legibilidad del código y facilitar su comprensión.

Pasos para realizar Rename Variable/Method/Class:

1. Comprobar si la variable, método o clase a renombrar es utilizada en una superclase o subclase. De ser asi, realizar los demas pasos para cada implementacion.
2. Declarar el nuevo nombre para la variable, método o clase. Copiar la definición y la implementación desde la variable, método o clase original.
3. Compilar.
4. Reemplazar todas las referencias al nombre antiguo con el nuevo nombre.
5. Eliminar la variable, método o clase original.
6. Compilar y ejecutar pruebas para asegurarse de que el comportamiento del código no ha cambiado.
