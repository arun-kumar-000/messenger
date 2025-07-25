/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package config.manager;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Amit
 */
public class ConfigServerAddress {

	public static String SERVER_SETTINGS_FILE_PATH = ConfigFileSystem.getMyDefaultDirProdction()
			+ "\\Settings\\ServerSettings.mdi";

	/**
	 * if file ServerSettings.mdi doesn't exist this method creates this file
	 * (ServerSettings.mdi) and set default value of the server address as
	 * http://192.51.11.98
	 */
	public static void firstTimeCreateServerSettings() {
		File fSettings = new File(SERVER_SETTINGS_FILE_PATH);
		String showInputDialog = null;
		if (!fSettings.exists()) {
			try {

				showInputDialog = JOptionPane.showInputDialog(
						"<html>Enter Server address, eg http://192.51.11.98/<br /> Or http://www.mdimembrane.com/</html>",
						"http://192.51.11.98/");
				if (showInputDialog == null) {
					JOptionPane.showMessageDialog(null, "You entered nothing try again!");
					showInputDialog = JOptionPane.showInputDialog(
							"<html>Enter Server address, eg http://192.51.11.98/<br /> Or http://www.mdimembrane.com/</html>",
							"http://192.51.11.98/");
				}
				boolean FAILED_CONFIG_SERVER = false;
				while (!testConnection(showInputDialog)) {
					int showConfirmDialog = JOptionPane.showConfirmDialog(null,
							"Failed to connect server, do you want to try again", "Failed to connect",
							JOptionPane.YES_NO_OPTION);
					if (showConfirmDialog == 0) {
						showInputDialog = JOptionPane.showInputDialog(
								"<html>Enter Server address, eg http://192.51.11.98/<br /> Or http://www.mdimembrane.com/</html>",
								showInputDialog);
					} else {
						FAILED_CONFIG_SERVER = true;
						break;
					}
				}
				boolean createNewFile = fSettings.createNewFile();
//                System.out.println("File created: " + createNewFile);
				if (FAILED_CONFIG_SERVER) {
					JOptionPane.showMessageDialog(null, "Failed to configure server, try again later", "Failed",
							JOptionPane.ERROR_MESSAGE);
					return;
				}

				Path fPath = fSettings.toPath();
				Path writeReturn = Files.write(fPath, showInputDialog.getBytes(), StandardOpenOption.WRITE);

			} catch (IOException ex) {
				Logger.getLogger(ConfigServerAddress.class.getName()).log(Level.SEVERE, null, ex);
			}

		}
	}

	private static String HTTP_ACTION = "";
	private static String HTTP_PARAMS = "";
	private static final String HTTP_REQUEST_FAILED = null;

	/**
	 * For testing connection
	 *
	 * @param indexExt extended PATH to the directory in server to test Connection
	 *
	 * @return Boolean true if connection successful, else false
	 */
	static boolean testConnection(String newAddress) {
		HTTP_PARAMS = "action=" + URLEncoder.encode("testCon") + "&";
		String sendHttpRequest = sendHttpRequest(HTTP_PARAMS, newAddress);
		if (sendHttpRequest != null) {
			if (sendHttpRequest.contains("1")) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * This method is used to test new server address entered by user Returns the
	 * server response, returns 1 if successful otherwise 0
	 *
	 * @param params   contains information
	 * @param FULLPATH the path to test for connectivity
	 * @return response of the server 1 if successful
	 */
	private static String sendHttpRequest(String params, String FULLPATH) {
		URL url;
		String result = new String();
		try {
			url = new URL(FULLPATH + "mdi/");
			HttpURLConnection connection;
			connection = (HttpURLConnection) url.openConnection();
			connection.setDoOutput(true);

			PrintWriter out = new PrintWriter(connection.getOutputStream());

			out.println(params);
			out.close();

			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			String inputLine;

			while ((inputLine = in.readLine()) != null) {
				result = result.concat(inputLine);
			}
			in.close();
		} catch (MalformedURLException e) {
		} catch (IOException e) {
		}
		if (result.isEmpty()) {
			result = HTTP_REQUEST_FAILED;
		}
		return result;
	}

	/**
	 * This method return the server address e.g http://192.51.11.98/ show
	 * JOptionPane if the server address is null
	 *
	 * @return String as server address
	 */
	public static String getServerAddress() {
		String SERVER_ADDRESS = "";
		File fSettings = new File(SERVER_SETTINGS_FILE_PATH);
		Path fPath = fSettings.toPath();
		byte[] decyptMyBytesToString = null;
		try {
			decyptMyBytesToString = Files.readAllBytes(fPath);
		} catch (IOException ex) {
			Logger.getLogger(ConfigServerAddress.class.getName()).log(Level.SEVERE, null, ex);
		}
		if (decyptMyBytesToString == null) {
			JOptionPane.showMessageDialog(null, "Return Null address");
			return SERVER_ADDRESS;
		}
		SERVER_ADDRESS = new String(decyptMyBytesToString);
		if (SERVER_ADDRESS == null) {
			JOptionPane.showInternalMessageDialog(null, "Server Configuration file error", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
		return SERVER_ADDRESS;
	}

	/**
	 * This method updates the server address of the application e.g of valid server
	 * address is http://192.51.11.98
	 *
	 * @param NEW_SERVER_ADDRESS Updated server address
	 */
	public static void setServerAddress(String NEW_SERVER_ADDRESS) {
		File fSettings = new File(SERVER_SETTINGS_FILE_PATH);
		try {
			Path fPath = fSettings.toPath();
			Path writeReturn = Files.write(fPath, NEW_SERVER_ADDRESS.getBytes(), StandardOpenOption.WRITE);
		} catch (Exception ex) {
		}
	}
}
