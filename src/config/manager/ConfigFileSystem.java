/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package config.manager;

import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;

/**
 *
 * @author Amit
 */
public class ConfigFileSystem {

	public static String myDefaultPath = "";

	/**
	 * create file folders for the first time if doesnt exists Directory Structure
	 * mdi: 1: Production/Settings 2: Production/Reports
	 */
	public static void createFileFoldersForFirstTime() {
		String MAIN_FOLDER_PATH = getMyDefaultDirectory() + "\\mdi";
		File fDir = new File(MAIN_FOLDER_PATH);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		String MAIN_FOLDER_PRODUCTION = getMyDefaultDirectory() + "\\mdi\\Production";
		fDir = new File(MAIN_FOLDER_PRODUCTION);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		String FOLDER_PRODUCTION_SETTINGS = getMyDefaultDirectory() + "\\mdi\\Production\\Settings";
		fDir = new File(FOLDER_PRODUCTION_SETTINGS);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}

		String FOLDER_PRODUCTION_REPORTS = getMyDefaultDirectory() + "\\mdi\\Production\\Reports";
		fDir = new File(FOLDER_PRODUCTION_REPORTS);
		if (!fDir.isDirectory()) {
			fDir.mkdir();
		}
	}

	/**
	 * returns my documents folder path
	 *
	 * @return String which is the path of the my documents folder
	 */
	public static String getMyDefaultDirectory() {
		JFileChooser jFc = new JFileChooser();
		FileSystemView fView = jFc.getFileSystemView();
		myDefaultPath = fView.getDefaultDirectory().toString();
//        File ff = new File("");
//        myDefaultPath = ff.getAbsolutePath();
		return myDefaultPath;
	}

	/**
	 * Returns the default directory which is <folder />/mdi/Production/
	 *
	 * @return
	 */
	public static String getMyDefaultDirProdction() {
		JFileChooser jFc = new JFileChooser();
		FileSystemView fView = jFc.getFileSystemView();
		myDefaultPath = fView.getDefaultDirectory().toString();
		return myDefaultPath + "\\mdi\\Production\\";
	}

	/**
	 * Returns the PATH of the PDF viewer
	 *
	 * @return String having path of the PDF Viewer
	 */
	public static String getMyPDFViewerPATH() {
		File fViewer = new File("AmitPDF\\MyPDFViewer.exe");
		return fViewer.getPath();
	}

	public static void viewPDF(String FILE_PATH) {
		try {
			Runtime.getRuntime()
					.exec(new String[] { "cmd.exe", "/c", "start " + getMyPDFViewerPATH() + " " + FILE_PATH });
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "System not supported, view PDF using other viewer!", "Error",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}
}
