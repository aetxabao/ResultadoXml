# Proyecto ResultadoXml

Este proyecto quiere mostrar como se podría validar un documento XML contra un esquema XSD
mediante Java. Además, muestra como transformar un documento XML en un objeto Java.
También se incluye la funcionalidad de escribir un objeto Java en un documento XML.

## Documento XML

Un documento XML de ejemplo podría ser `resultado.xml`:

```
<resultado><valor1>5</valor1><valor2>7</valor2></resultado>
```

Si en el elemento raíz `<resultado>` se incluye el espacion de nombres
xsi para indicar el esquema XSD como en el código siguiente:

```
<resultado xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
           xsi:noNamespaceSchemaLocation="resultado.xsd">
```

el documento XML se puede 
validar contra el esquema XSD directamente utilizando el propio IDE.

## Esquema XSD
El esquema XSD que valida los documentos XML es `resultado.xsd`:

Este esquema define un elemento raíz `<resultado>` que debe contener dos elementos hijos
en el orden indicado siendo estos `<valor1>` y `<valor2>`, ambos de tipo entero cuyos 
valores deben estar comprendidos entre 0 y 7.

## Clase Resultado

La clase `Resultado` es una clase Java que representa la estructura del documento XML. 
Contiene dos atributos: `valor1` y `valor2`, ambos de tipo entero y públicos por simplicidad. 
Para las transformaciones a XML utilizando JAXB la clase utiliza anotaciones. El método toXML
existe para hacer pruebas. La representación con toString de `Resultado` es 
del tipo `[5-7]`.

## Clase Main

La clase `Main` permite hacer pruebas de lectura de archivos XML. Modificando el input 
se pueden probar distintos ficheros XML para ver si son válidos según el esquema XSD.

## Clase XmlSaver

La clase `XmlSaver` permite guardar un objeto `Resultado` en un archivo XML.