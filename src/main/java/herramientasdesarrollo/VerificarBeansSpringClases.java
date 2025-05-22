/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package herramientasdesarrollo;

import java.io.IOException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 *
 * @author Cmop
 */
public class VerificarBeansSpringClases {

    public static void main(String[] args) throws ParserConfigurationException, SAXException, IOException {
        String archivoXML = "C:\\EPSGRAU\\SISTEMACOMERCIAL\\SistemaComercialEPS\\src\\main\\webapp\\WEB-INF\\beansApp.xml";
        String paquetesSRC = "C:\\EPSGRAU\\SISTEMACOMERCIAL\\SistemaComercialEPS\\src\\main\\java";

        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.parse(archivoXML);
        doc.getDocumentElement().normalize();

        System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

        NodeList nList = doc.getElementsByTagName("bean");
        for (int temp = 0; temp < nList.getLength(); temp++) {

            Node nNode = nList.item(temp);

            System.out.println("\nCurrent Element :" + nNode.getNodeName());

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {

                Element eElement = (Element) nNode;

                System.out.println("id =" + eElement.getAttribute("id"));
                System.out.println("class = " + eElement.getAttribute("class"));
            }
        }
    }
}
