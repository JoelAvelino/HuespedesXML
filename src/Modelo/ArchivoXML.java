package Modelo;

import java.io.File;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class ArchivoXML {

    private final String archivo = "huespedes.xml";

    public void guardar(Huesped h) {

        try {

            File file = new File(archivo);

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document doc;

            Element raiz;

            if (file.exists()) {

                doc = builder.parse(file);
                raiz = doc.getDocumentElement();

            } else {

                doc = builder.newDocument();

                raiz = doc.createElement("Huespedes");

                doc.appendChild(raiz);
            }

            Element huesped = doc.createElement("Huesped");

            Element id = doc.createElement("Id");
            id.appendChild(doc.createTextNode(
                    String.valueOf(h.getId())));

            Element nombre = doc.createElement("Nombre");
            nombre.appendChild(doc.createTextNode(
                    h.getNombre()));

            Element apellidos = doc.createElement("Apellidos");
            apellidos.appendChild(doc.createTextNode(
                    h.getApellidos()));

            Element procedencia = doc.createElement("Procedencia");
            procedencia.appendChild(doc.createTextNode(
                    h.getProcedencia()));

            huesped.appendChild(id);
            huesped.appendChild(nombre);
            huesped.appendChild(apellidos);
            huesped.appendChild(procedencia);

            raiz.appendChild(huesped);

            TransformerFactory tf =
                    TransformerFactory.newInstance();

            Transformer transformer =
                    tf.newTransformer();

            transformer.transform(
                    new DOMSource(doc),
                    new StreamResult(file));

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String leer() {

        StringBuilder datos = new StringBuilder();

        try {

            File file = new File(archivo);

            if (!file.exists()) {
                return "No hay registros";
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document doc = builder.parse(file);

            NodeList lista =
                    doc.getElementsByTagName("Huesped");

            for (int i = 0; i < lista.getLength(); i++) {

                Element h = (Element) lista.item(i);

                datos.append("ID: ")
                        .append(h.getElementsByTagName("Id")
                                .item(0).getTextContent())
                        .append("\n");

                datos.append("Nombre: ")
                        .append(h.getElementsByTagName("Nombre")
                                .item(0).getTextContent())
                        .append("\n");

                datos.append("Apellidos: ")
                        .append(h.getElementsByTagName("Apellidos")
                                .item(0).getTextContent())
                        .append("\n");

                datos.append("Procedencia: ")
                        .append(h.getElementsByTagName("Procedencia")
                                .item(0).getTextContent())
                        .append("\n\n");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return datos.toString();
    }
}