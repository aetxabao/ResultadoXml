package edu.masanz.da.lmgi;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "resultado")
public class Resultado {

    @XmlElement(name="valor1")
    public int valor1;
    @XmlElement(name="valor2")
    public int valor2;

    public Resultado() {}

    public Resultado(int v1, int v2) {
        valor1 = v1;
        valor2 = v2;
    }

    public String toXml() {
        return "<resultado><valor1>" + valor1 + "</valor1><valor2>" + valor2 + "</valor2></resultado>";
    }

    public String toString() {
        return "[" + valor1 + "-" + valor2 + "]";
    }

    public static void main(String[] args) {

        Resultado r1 = new Resultado();
        System.out.println(r1.toXml());

        Resultado r2 = new Resultado(4, 6);
        System.out.println(r2.toXml());

    }

}
