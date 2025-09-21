package edu.masanz.da.lmgi;

import java.io.File;
import javax.xml.XMLConstants;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

public class Main {

    public static void main(String[] args) {

        String inputXml = "resultadoBueno1.xml";
//        String inputXml = "resultadoBueno2.xml";
//        String inputXml = "resultadoErroneo1.xml";
//        String inputXml = "resultadoErroneo2.xml";
        String xsdFile = "resultado.xsd";

        Resultado r = null;

        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Resultado.class);

            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

            SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema employeeSchema = sf.newSchema(new File(xsdFile));
            unmarshaller.setSchema(employeeSchema);

            r = (Resultado) unmarshaller.unmarshal(new File(inputXml));
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Leído " + inputXml);
        System.out.println(r);

    }

}