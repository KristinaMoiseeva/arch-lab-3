package org.example.library.api.xml;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class XmlStylesheetRenderer {

    private final XmlMapper xml;

    public XmlStylesheetRenderer() {
        this.xml = XmlMapper.builder()
                .enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION)
                .build();
        this.xml.findAndRegisterModules(); // java.time, etc.
    }

    public ResponseEntity<String> ok(Object body, String xslHref) {
        String xmlBody = write(body);
        String withPi = injectStylesheetPi(xmlBody, xslHref);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(withPi);
    }

    private String write(Object body) {
        try {
            return xml.writeValueAsString(body);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private String injectStylesheetPi(String xmlBody, String xslHref) {
        String pi = "<?xml-stylesheet type=\"text/xsl\" href=\"" + xslHref + "\"?>";
        int declEnd = xmlBody.indexOf("?>");
        if (declEnd >= 0) {
            int insertAt = declEnd + 2;
            return xmlBody.substring(0, insertAt) + "\n" + pi + xmlBody.substring(insertAt);
        }
        return pi + "\n" + xmlBody;
    }
}
