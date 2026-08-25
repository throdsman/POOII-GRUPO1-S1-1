2. Compilar y ejecutar la clase "Circulo.java". ¿Puedes ejecutar la clase “Circulo.java”? ¿Por 
qué? : La clase Circulo.java no permite compilar/Run, ya que carece de la clase Main.

3.¿Qué pasos en común debe realizar para ejecutar cada uno de los ejercicios? Describir 
conceptos del paradigma orientada a objetos. : Para realizar cada paso, se debe inicializar el objeto
	Circulo, ya que la única forma hasta el momento de cambiar sus atributos es por medio del 
	Constructor. Y debido a que este circulo existe como atributo de CirculoTest, significa que
	al morir CirculoTest el Circulo creado también dejaría de existir, así creando una relación
	parte/todo de composición.

4. 
a. ¿Qué es el constructor y para qué sirve?
 - El constructor es un método inherente de la clase, que permite inicializar objetos de un tipo en particular.
Ya que este método siempre debe tener el nombre de la clase a la que pertenece y existe a pesar de no estar 
escrita explícitamente. Es acompañada del comando New para crear nuevos objetos y se especifica dentro del código
para añadir funcionalidad al momento de crear un objeto.

b. ¿Con qué método recupero el radio del círculo?
Se creó el método getRadio() para obtener el radio del circulo sin exponer el atributo Radio.

c. ¿Por qué los atributos son privados y los métodos son públicos?
Por seguridad, ya que exponer como públicos esos atributos permite que cualquier clase con acceso al objeto
pueda modificarlos. Para asegurar la clase se genera lo que son los getters y setters, para modificar atributos
pero evitando que agentes/objetos externos puedan acceder a ellos de manera directa.

d. ¿Qué pasa si accedes directamente a los atributos del círculo desde el método 
main()?
Si uno trata de acceder a un atributo/miembro privado de un objeto generaría un error de acceso o directamente 
impediría que el código pueda ser compilado. Ya que java carece de la funcionalidad Friend, existente en c++, que
permite a clases friend acceder a atributos privados de la clase, tratar de acceder a estos en java resulta 
imposible desde una función aparte.

e. ¿Qué pasa si modificas directamente el atributo área del círculo desde el método 
main()?
Sucede el mismo fenómeno presenciado en la pregunta pasada, ya que al ser miembros privados de la clase Circulo, no esta 
permitido modificarlos fuera de la clase de forma directa, se tendría que implementar algún setter del atributo para 
modificar ese miembro.


f. En la clase “CirculoTest.java”, ejecuta la siguiente instrucción: 
System.out.println(c1.radio), donde c1 es una instancia del objeto Círculo. ¿Qué 
ocurrió? Explique el mensaje de error.
Ocurre un error que evita compilar el código. Al entrar en detalle y buscar el error, muestra que el miembro al que se esta
intentando acceder es de caracter privado, por lo tanto no se puede obtener de manera directa.

g. En la clase “CirculoTest.java”, ejecuta la siguiente instrucción: c1.radio=42.0, donde 
c1 es una instancia del objeto Círculo. ¿Qué ocurrió? Explique el mensaje de error.
El miembro de Circulo, "radio", al ser privado, evita que cualquier intento de modificar u obtener su valor fuera de los
limites de la clase Circulo. Por lo tanto, al tratar de obtener un valor privado de manera directa el IDE muestra un error
de acceso e impide la compilación exitosa del programa. 

h. ¿Con qué método modificas el valor de un atributo de la clase “Circulo.java”?
Por medio del método Constructor "Circulo" sobrecargado, ya que el método por default del constructor asigna valores por defecto
al circulo creado, por lo tanto si se quiere hacer algún cambio directo a la clase Circulo, tiene que ser mediante el constructor.
A menos que se amplie su funcionalidad para tener funciones Set, así se podría cambiar sus atributos de manera segura y sin la 
necesidad de inicializar la variable nuavemente por medio del constructor.

j. ¿Para qué sirve la palabra reservada “this”? Modifique el constructor con 
argumentos (radio y color) y utiliza “this” y métodos setters en la clase 
“Circulo.java”.
La palabra reservada "this" permite hacer referencia al mismo objeto dentro de la clase, así evitando confusiones con nombres similares 
al tratar de llamar atributos que pertenecen a la clase. Un ejemplo claro es si existiese un método llamado SetRadio el cual tiene un parametro
llamado radio(double), ese parametro al tener el mismo nombre que el atributo radio de la clase, podría generar confusiones al IDE con respecto
a que variable esta referenciando uno al hacer "radio = 42;", por lo tanto si uno aplica "this" le esta diciendo al IDE que se esta referenciando
al atributo radio de la clase Circulo, de la siguiente manera "this.radio = 42".

k. ¿Para qué sirve el método toString()?
El método toString es una funcionalidad que todo objeto de Java tiene, y que permite ser sobrecargado para generar una funcionalidad personalizada.
En resumidas cuentas, lo que hace este método es resumir la clase en texto mostrando el nombre de la clase + su ID. Por lo tanto, no brinda
la información necesaria para imprimir datos sin ser redundantes por si sola, y es debido a eso que se sobrecarga la función a menudo para 
mostrar datos relevantes de la clase.
