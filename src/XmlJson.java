import org.w3c.dom.*;              
import javax.xml.parsers.*;        
import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.*;
public class XmlJson {
    public String auto_convert(String xmlString){
        JSONObject obj=XML.toJSONObject(xmlString);
        String jsonString=obj.toString(4);
        return jsonString;
    }
    public String manl_convert(String xmlString)throws Exception{
            InputStream st=new ByteArrayInputStream(xmlString.getBytes());
            Document doc=DocumentBuilderFactory.newInstance() 
                    .newDocumentBuilder()
                    .parse(st);
                    
            doc.getDocumentElement().normalize();

            XmlJson obj =new XmlJson();
            String jsonString =obj.elementToJson(doc.getDocumentElement(),true);

            return jsonString;
    }
    public String elementToJson(Element element, boolean isRoot) {
        StringBuilder json = new StringBuilder();

        Map<String, List<Element>> childrenMap = new LinkedHashMap<>();
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child instanceof Element) {
                childrenMap.computeIfAbsent(child.getNodeName(), k -> new ArrayList<>())
                        .add((Element) child);
            }
        }

        if (isRoot) {
            json.append("{\"").append(element.getNodeName()).append("\":");
        }

        if (childrenMap.isEmpty()) {
            if (element.hasAttributes()) {
                json.append("{");
                NamedNodeMap attrs = element.getAttributes();
                for (int i = 0; i < attrs.getLength(); i++) {
                    Node attr = attrs.item(i);
                    json.append("\"_").append(attr.getNodeName()).append("\":\"")
                        .append(attr.getNodeValue()).append("\",");
                }
                json.append("\"value\":\"").append(element.getTextContent().trim()).append("\"}");
            } else {
                json.append("\"").append(element.getTextContent().trim()).append("\"");
            }
        } else {
            json.append("{");

            
            if (element.hasAttributes()) {
                NamedNodeMap attrs = element.getAttributes();
                for (int i = 0; i < attrs.getLength(); i++) {
                    Node attr = attrs.item(i);
                    json.append("\"_").append(attr.getNodeName()).append("\":\"")
                        .append(attr.getNodeValue()).append("\",");
                }
            }

            
            for (Map.Entry<String, List<Element>> entry : childrenMap.entrySet()) {
                String tag = entry.getKey();
                List<Element> elems = entry.getValue();
                json.append("\"").append(tag).append("\":");

                if (elems.size() > 1) {
                    
                    json.append("[");
                    for (Element e : elems) {
                        json.append(elementToJson(e, false)).append(",");
                    }
                    json.deleteCharAt(json.length() - 1); 
                    json.append("]");
                } else {
                    
                    json.append(elementToJson(elems.get(0), false));
                }
                json.append(",");
            }

            json.deleteCharAt(json.length() - 1); 
            json.append("}");
        }

        if (isRoot) {
            json.append("}");
        }

        return json.toString();
    }
}