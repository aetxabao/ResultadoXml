package edu.masanz.da.lmgi;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import java.io.File;

public class XmlSaver {

    public static void main(String[] args) {

        String outputXml = "resultadoGrabado.xml";

        Resultado r = new Resultado(6, 2);

        try{
            JAXBContext jaxbContext = JAXBContext.newInstance(Resultado.class);
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//            jaxbMarshaller.marshal(r, System.out);
            jaxbMarshaller.marshal(r, new File(outputXml));
        }catch (JAXBException e) {
            e.printStackTrace();
        }

        System.out.println("Escrito " + outputXml);

    }

}