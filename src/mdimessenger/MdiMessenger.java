/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mdimessenger;

import config.manager.FileHandler;
import de.javasoft.plaf.synthetica.SyntheticaBlueLightLookAndFeel;
import de.javasoft.plaf.synthetica.SyntheticaGreenDreamLookAndFeel;
import de.javasoft.plaf.synthetica.SyntheticaOrangeMetallicLookAndFeel;

import java.awt.Frame;
import java.awt.Window;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.UIManager.LookAndFeelInfo;

import AutoUpdate.UpdaterMain;
import user.ui.Dashboard;
import user.ui.SignIn;

/**
 *
 * @author mdi-3
 */
public class MdiMessenger {
	public String currentVersion="3.0.3";
	public boolean developmentVar=false;
	public String updateModulePassword="messenger";
	/**
	 * @param args the command line arguments
	 * @wbp.parser.entryPoint
	 */
	public static void main(String[] args) {
		// TODO code application logic here
		try { // to get systems look and feel
//			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException
				| UnsupportedLookAndFeelException e) {
			System.err.println("Couldn't use system look and feel.");
		}
		UpdaterMain up = new UpdaterMain();
		if (up.checkUpdate()) {	
			ImageIcon icon=new ImageIcon(SignIn.class.getResource("/icons/updates.png"));
			int response = JOptionPane.showOptionDialog(
					null, 
					"Do you want to update now or later?", 
					"Update Confirmation", 
					JOptionPane.YES_NO_OPTION, 
					JOptionPane.QUESTION_MESSAGE, 
					icon, 
					new Object[] {"Now", "Later"}, 
					"Later");
			if (response == JOptionPane.YES_OPTION) {
				up.setVisible(true);
				up.DoUpdate();
				return;		      
				}else if(response == JOptionPane.NO_OPTION){}else {
					System.exit(0);
				}
		}	
		String session_user_id = FileHandler.getSession();
		if (!"".equals(session_user_id)) {
			new Dashboard(session_user_id).setVisible(true);
		} else {
			new SignIn().setVisible(true);
		}
	}
	
}
