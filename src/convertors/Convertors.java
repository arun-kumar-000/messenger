/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package convertors;

import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

/**
 *
 * @author mdi-3
 */
public class Convertors {

	/*
	 * Converts xml-string to document
	 */
	public static Document loadXMLFromString(String xml) throws Exception {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		InputSource is = new InputSource(new StringReader(xml));
		return builder.parse(is);
	} // xml processing ends here

	/*
	 * Unit convertor accepts string and convert to Unit name
	 */
	public static String unitToStringReadable(String index) {
		int choos = Integer.parseInt(index);
		String reply = "";
		switch (choos) {
		case 0:
			reply = "Unit 1";
			break;
		case 1:
			reply = "Unit 2";
			break;
		case 2:
			reply = "Unit 3";
			break;
		}
		return reply;
	}

	/*
	 * Unit convertor accepts string and convert to Unit integer
	 */
	public static String unitStringToUnitInteger(String index) {
		String reply = "";
		switch (index) {
		case "Unit 1":
			reply = "0";
			break;
		case "Unit 2":
			reply = "1";
			break;
		case "Unit 3":
			reply = "2";
			break;
		}
		return reply;
	}

}
