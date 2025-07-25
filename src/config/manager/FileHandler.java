package config.manager;

import convertors.DateConvertor;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileSystemView;

public class FileHandler {

	public static String myDefaultPath = "";
	private static String sp = "";

	public static void createFileFoldersForFirstTime() throws IOException {
		sp = getSP();
		String MAIN_FOLDER_PATH = getMyDefaultDirectory() + sp + "mdi";
		File fDir = new File(MAIN_FOLDER_PATH);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		String MAIN_FOLDER_SIGNAL_TRACKER = getMyDefaultDirectory() + sp + "mdi" + sp + "IntranetEmail";
		fDir = new File(MAIN_FOLDER_SIGNAL_TRACKER);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		String FOLDER_SIGNAL_TRACKER_SETTINGS = getMyDefaultDirectory() + sp + "mdi" + sp + "IntranetEmail" + sp
				+ "Settings";
		fDir = new File(FOLDER_SIGNAL_TRACKER_SETTINGS);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		File fSettings = new File(FileHandler.getMySettingsDir() + "Settings.mdi");
		if (!fSettings.exists()) {
			fSettings.createNewFile();
		} 

		File fSettings2 = new File(FileHandler.getMySettingsDir() + "SettingsLog.mdi");
		if (!fSettings.exists()) {
			fSettings.createNewFile();
		} 
		
		File fSettings3 = new File(FileHandler.getMySettingsDir() + "UISettings.mdi");
		if (!fSettings3.exists()) {
			writeToUISettingsFile("1");
		} 

		FileWriter fw = new FileWriter(fSettings, true);
		fw.append("");
		fw.close();
	}

	public static String getMyDefaultDirectory() {
		JFileChooser jFc = new JFileChooser();
		FileSystemView fView = jFc.getFileSystemView();
		myDefaultPath = fView.getDefaultDirectory().toString();
		return myDefaultPath;
	}

	public static String getMySettingsDir() {
		sp = getSP();
		JFileChooser jFc = new JFileChooser();
		FileSystemView fView = jFc.getFileSystemView();
		myDefaultPath = fView.getDefaultDirectory().toString();
		return myDefaultPath + sp + "mdi" + sp + "IntranetEmail" + sp + "Settings" + sp;
	}

	public static String getAppFolderInDocuments() {
		sp = getSP();
		JFileChooser jFc = new JFileChooser();
		FileSystemView fView = jFc.getFileSystemView();
		myDefaultPath = fView.getDefaultDirectory().toString();
		return myDefaultPath + sp + "mdi" + sp + "IntranetEmail" + sp;
	}

	public static String getSession() {
		String returnText = "";
		File fSettings = new File(FileHandler.getMySettingsDir() + "Settings.mdi");
		if (fSettings.exists()) {
			returnText = readTextFile(FileHandler.getMySettingsDir() + "Settings.mdi");
		}
		return returnText;
	}

	public static void setSession(String UserName) throws IOException {
		File fSettings = new File(FileHandler.getMySettingsDir() + "Settings.mdi");
		if (!fSettings.exists()) {
			fSettings.createNewFile();
		} else {
			fSettings.delete();
			fSettings.createNewFile();
		}

		FileWriter fw = new FileWriter(fSettings, true);
		fw.append(UserName + "");
		fw.close();
	}

	public static void clearSession() throws IOException {
		File fSettings = new File(FileHandler.getMySettingsDir() + "Settings.mdi");
		if (fSettings.exists()) {
			fSettings.delete();
		}
	}

	public static void setSessionLog(String log) throws IOException {
		File fSettings = new File(FileHandler.getMySettingsDir() + "Exceptions.class");
		if (!fSettings.exists()) {
			fSettings.createNewFile();
		}
		FileWriter fw = new FileWriter(fSettings, true);
		fw.append("\n");
		fw.append(DateConvertor.dateChooserDatetoSqlDate(new Date()) + " : " + log + "");
		fw.close();
	}

	public static String readTextFile(String fileName) {
		String returnValue = "";
		FileReader file = null;

		try {
			file = new FileReader(fileName);
			BufferedReader reader = new BufferedReader(file);
			String line = "";
			while ((line = reader.readLine()) != null) {
				returnValue += line;
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			if (file != null) {
				try {
					file.close();
				} catch (IOException e) {
					// Ignore issues during closing
				}
			}
		}
		return returnValue;
	}

	public static void writeToLogFile(String dataTowrite) {
		try {
			File fLog = new File(FileHandler.getAppFolderInDocuments() + "ErrorLog.txt");
			if (!fLog.exists()) {
				fLog.createNewFile();
			}
			FileWriter fw = null;
			fw = new FileWriter(fLog, true);

			fw.append(dataTowrite);
			fw.close();
		} catch (IOException ex) {
			Logger.getLogger(FileHandler.class.getName()).log(Level.SEVERE, null, ex);
		}
	}
	 public static void writeToUISettingsFile( String content) {
		 
			File fSettings3 = new File(FileHandler.getMySettingsDir() + "UISettings.mdi");
			if (!fSettings3.exists()) {
				try {
					fSettings3.createNewFile();
					content="1";
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} 
	        try {
	            BufferedWriter writer = new BufferedWriter(new FileWriter(FileHandler.getMySettingsDir() + "UISettings.mdi", false));
	            writer.write(content);
	            writer.close();
	        } catch (IOException e) {
	            System.err.println("Error writing to file: " + e.getMessage());
	        }
	    }
	/**
	 * Check OS scripts
	 *
	 * @return
	 */
	private static String OS = System.getProperty("os.name").toLowerCase();

	public static boolean isWindows() {
		return (OS.indexOf("win") >= 0);
	}

	public static boolean isMac() {
		return (OS.indexOf("mac") >= 0);
	}

	public static boolean isUnix() {
		return (OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0);
	}

	public static boolean isSolaris() {
		return (OS.indexOf("sunos") >= 0);
	}

	public static String getOS() {
		if (isWindows()) {
			return "win";
		} else if (isMac()) {
			return "osx";
		} else if (isUnix()) {
			return "uni";
		} else if (isSolaris()) {
			return "sol";
		} else {
			return "err";
		}
	}

	public static String getSP() {
		if (isWindows()) {
			return "\\";
		} else if (isMac()) {
			return "/";
		} else if (isUnix()) {
			return "/";
		} else if (isSolaris()) {
			return "/";
		} else {
			return "\\";
		}
	}
}
