/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package user.ui;

import Db.DBConnection;
import config.manager.FileHandler;
import de.javasoft.plaf.synthetica.SyntheticaBlueLightLookAndFeel;
import de.javasoft.plaf.synthetica.SyntheticaGreenDreamLookAndFeel;
import de.javasoft.plaf.synthetica.SyntheticaOrangeMetallicLookAndFeel;
import jcifs.smb.SmbException;
import jcifs.smb.SmbFile;
import mdimessenger.MdiMessenger;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.UnsupportedLookAndFeelException;
import user.ui.Dashboard;
import user.ui.admin.AboutAppAdmin;
import user.ui.admin.DashboardAdmin;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Dimension;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.ImageIcon;
import javax.swing.border.TitledBorder;

import AutoUpdate.UpdaterMain;

import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import java.awt.Font;
import javax.swing.JMenuItem;

/**
 *
 * @author Amit
 */
public class SignIn extends javax.swing.JFrame {

	private String LOGGED_IP = "";
	private String LOGGED_MACHINE_USERNAME = "";
	private String LOGGED_USERNAME = "";
	private String LOGGED_NAME = "";
	private String LOGGED_USER_ID = "";
	private JOptionPane JOptionUnableToConnect;
	private boolean FAILED_TO_CONNECT = false;
	private DBConnection db = new DBConnection();
	public String currentVersion = new MdiMessenger().currentVersion;
	String dest = "";

	/**
	 * Creates new form Login
	 */
	public SignIn() {
        try {

            FileHandler.createFileFoldersForFirstTime();
            int UI=Integer.parseInt(FileHandler.readTextFile(FileHandler.getMySettingsDir() + "UISettings.mdi"));
            updateLAF(UI);
        } catch (IOException ex) {
            Logger.getLogger(SignIn.class.getName()).log(Level.SEVERE, null, ex);
        }
		initComponents();
		getRootPane().setDefaultButton(btn_login);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		mnThemes = new JMenu("Themes");
		mnThemes.setFont(new Font("Dialog", Font.BOLD, 12));
		menuBar.add(mnThemes);
		
		mntmSystemTheme = new JMenuItem("System Theme");
		mntmSystemTheme.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateLAF(1);
				new FileHandler().writeToUISettingsFile("1");
			}
		});
		mntmSystemTheme.setFont(new Font("Dialog", Font.PLAIN, 12));
		mnThemes.add(mntmSystemTheme);
		
		mntmNimbusTheme = new JMenuItem("Nimbus Theme");
		mntmNimbusTheme.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateLAF(3);
				new FileHandler().writeToUISettingsFile("3");
			}
		});
		mntmNimbusTheme.setFont(new Font("Dialog", Font.PLAIN, 12));
		mnThemes.add(mntmNimbusTheme);
		
		mnThemes_1 = new JMenu("About");
		mnThemes_1.setFont(new Font("Dialog", Font.BOLD, 12));
		menuBar.add(mnThemes_1);
		
		mntmSystemTheme_1 = new JMenuItem("MSG About");
		mntmSystemTheme_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AboutAppAdmin AboutMSG = new AboutAppAdmin(new javax.swing.JFrame(), true);
				AboutMSG.setModal(true);
				AboutMSG.setVisible(true);
			}
		});
		mntmSystemTheme_1.setFont(new Font("Dialog", Font.PLAIN, 12));
		mnThemes_1.add(mntmSystemTheme_1);
		setLayoutAndIcon();
		db = new DBConnection();
		try {
			String user_ip = InetAddress.getLocalHost() + "";
			String[] split = user_ip.split("/");
			LOGGED_MACHINE_USERNAME = "" + split[0];
			LOGGED_IP = "" + split[1];
//            System.out.println(InetAddress.getLocalHost());
		} catch (UnknownHostException ex) {
			Logger.getLogger(SignIn.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	/**
	 * Creates new form Login from logout screen
	 */
	public SignIn(String fromLogout) {
		initComponents();
		setLayoutAndIcon();

	}

	/**
	 * Set Icon of the header
	 */
	final void setLayoutAndIcon() {
		setLocationRelativeTo(null);
		BufferedImage icon_image = null;
		File imageFile = new File("image/Logo64.png");
		try {
			icon_image = ImageIO.read(imageFile);
		} catch (IOException ex) {
		}
		this.setIconImage(icon_image);
	}

	@SuppressWarnings("unchecked")
	// <editor-fold defaultstate="collapsed" desc="Generated
	// Code">//GEN-BEGIN:initComponents
	private void initComponents() {
 
		jPanel1 = new javax.swing.JPanel();
		jLabel2 = new javax.swing.JLabel();
		jLabel3 = new javax.swing.JLabel();
		txt_uname = new javax.swing.JTextField();
		txt_pass = new javax.swing.JPasswordField();
		btn_cancel = new javax.swing.JButton();
		btn_login = new javax.swing.JButton();
		jPanel2 = new javax.swing.JPanel();
		label_logo = new javax.swing.JLabel();

		jLabel1 = new javax.swing.JLabel();
		check_box_signed_in = new javax.swing.JCheckBox();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

		setTitle("MDI Messenger | Login " + currentVersion);

		setResizable(false);
		setType((FileHandler.isUnix()) ? java.awt.Window.Type.UTILITY : java.awt.Window.Type.POPUP);

		jLabel2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		jLabel2.setText("Username");

		jLabel3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		jLabel3.setText("Password");

		txt_uname.setToolTipText("Enter your username here");

		txt_pass.setToolTipText("Enter your password here");
		txt_pass.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyReleased(java.awt.event.KeyEvent evt) {
				txt_passKeyReleased(evt);
			}
		});

		btn_cancel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		btn_cancel.setText("Cancel");
		btn_cancel.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btn_cancelActionPerformed(evt);
			}
		});

		btn_login.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		btn_login.setText("Login");
		btn_login.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btn_loginActionPerformed(evt);
			}
		});

		label_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Logo.png"))); // NOI18N

		jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
		jLabel1.setText("MDI Messenger");

		check_box_signed_in.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		check_box_signed_in.setSelected(true);
		check_box_signed_in.setText("Stay Signed In");
		check_box_signed_in.setToolTipText("You will be automatically logged in next time.");

		JPanel panel = new JPanel();

		GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
		jPanel1Layout.setHorizontalGroup(
			jPanel1Layout.createParallelGroup(Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
						.addGroup(jPanel1Layout.createSequentialGroup()
							.addGap(35)
							.addGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING)
								.addComponent(jLabel2)
								.addComponent(jLabel3))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(txt_pass)
								.addComponent(txt_uname, Alignment.LEADING)
								.addComponent(check_box_signed_in, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 218, GroupLayout.PREFERRED_SIZE)))
						.addGroup(jPanel1Layout.createSequentialGroup()
							.addContainerGap()
							.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 376, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(jPanel1Layout.createSequentialGroup()
							.addGap(82)
							.addComponent(btn_login, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(btn_cancel, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		jPanel1Layout.setVerticalGroup(
			jPanel1Layout.createParallelGroup(Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
						.addComponent(panel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 59, GroupLayout.PREFERRED_SIZE))
					.addGap(30)
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
						.addComponent(jLabel2)
						.addComponent(txt_uname, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
						.addComponent(jLabel3)
						.addComponent(txt_pass, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(check_box_signed_in)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btn_login)
						.addComponent(btn_cancel))
					.addContainerGap(42, Short.MAX_VALUE))
		);
		jPanel1.setLayout(jPanel1Layout);
		jPanel2.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		jPanel2.add(label_logo);
		jPanel2.add(jLabel1);

		btnNewButton = new JButton("");
		btnNewButton.setToolTipText("Check For Update");
		btnNewButton.setIcon(new ImageIcon(SignIn.class.getResource("/icons/RELOAD.PNG")));
		btnNewButton.setPreferredSize(new Dimension(40, 40));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(new Runnable() {

					@Override
					public void run() {
						UpdaterMain up = new UpdaterMain();
						if (up.checkUpdate()) {	
							dispose();
						    up.setVisible(true);
						    up.DoUpdate();
						    return;
						}	
					}
				});
			}
		});
		jPanel2.add(btnNewButton);

		GroupLayout layout = new GroupLayout(getContentPane());
		layout.setHorizontalGroup(
			layout.createParallelGroup(Alignment.LEADING)
				.addGroup(layout.createSequentialGroup()
					.addContainerGap()
					.addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, 405, Short.MAX_VALUE)
					.addContainerGap())
		);
		layout.setVerticalGroup(
			layout.createParallelGroup(Alignment.LEADING)
				.addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 257, Short.MAX_VALUE)
		);
		getContentPane().setLayout(layout);

		pack();
	}// </editor-fold>//GEN-END:initComponents

	private void btn_cancelActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btn_cancelActionPerformed
		System.exit(0);
//        new Dashboard("2").setVisible(true);
//        new Dashboard("1").setVisible(true);
//        dispose();
	}// GEN-LAST:event_btn_cancelActionPerformed

	private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btn_loginActionPerformed
		// login button pressed
		perform_login();
	}// GEN-LAST:event_btn_loginActionPerformed

	private void txt_passKeyReleased(java.awt.event.KeyEvent evt) {// GEN-FIRST:event_txt_passKeyReleased
	}// GEN-LAST:event_txt_passKeyReleased

	@SuppressWarnings("deprecation")
	private boolean perform_login() {
		
		
		
		
		String logged_user_id = "";
		String utype = "";
		String uname = null, pass = null;
		uname = txt_uname.getText().toString();
		char pas[] = txt_pass.getPassword();

		if (pas.length > 1) {
			pass = new String(pas);
		}

		if (uname != null && pass != null) {
			if ((!uname.equals("") && !pass.equals("")) && (uname.length() > 1 && pass.length() > 1)) {

				String[] auth_user = db.auth_user(uname, pass);
				logged_user_id = db.auth_user(uname, pass) + "";

				if (auth_user != null) {
					logged_user_id = auth_user[0];
					utype = auth_user[1];
					if (utype.equalsIgnoreCase("admin")) {

						new DashboardAdmin(logged_user_id).setVisible(true);
						dispose();
					} else {

						if (check_box_signed_in.isSelected()) {
							try {
								FileHandler.setSession(logged_user_id);
							} catch (IOException ex) {
								Logger.getLogger(SignIn.class.getName()).log(Level.SEVERE, null, ex);
							}
						}

						System.out.print("success 2");

						new Dashboard(logged_user_id).setVisible(true);
						dispose();

					}

				} else {
					JOptionPane.showMessageDialog(this, "User authentication failed!", "Login error!",
							JOptionPane.ERROR_MESSAGE);
				}
			} else {
				JOptionPane.showMessageDialog(this, "Username/password must be of atleast 1 digits!", "Login error!",
						JOptionPane.ERROR_MESSAGE);
			}
		} else {
			JOptionPane.showMessageDialog(this, "Username/password cannot be empty!", "Login error!",
					JOptionPane.ERROR_MESSAGE);
		}
		return false;
	}
	public static void main(String args[]) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			System.err.println("Couldn't use system look and feel.");
		}
		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new SignIn().setVisible(true);
			}
		});
	}
	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton btn_cancel;
	private javax.swing.JButton btn_login;
	private javax.swing.JCheckBox check_box_signed_in;
	private javax.swing.JLabel jLabel1;
	private javax.swing.JLabel jLabel2;
	private javax.swing.JLabel jLabel3;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPanel jPanel2;
	private javax.swing.JLabel label_logo;
	private javax.swing.JPasswordField txt_pass;
	private javax.swing.JTextField txt_uname;
	private JButton btnNewButton;
	private JMenuBar menuBar;
	private JMenu mnThemes;
	private JMenuItem mntmSystemTheme;
	private JMenuItem mntmNimbusTheme;
	private JMenu mnThemes_1;
	private JMenuItem mntmSystemTheme_1;
	
	
	public static void updateLAF(int key) {

		try {
			switch (key) {
			case 1:
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				break;

			case 2:
				UIManager.setLookAndFeel(new SyntheticaBlueLightLookAndFeel());
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				break;

			case 3:
				for (LookAndFeelInfo info : UIManager
						.getInstalledLookAndFeels()) {
					if ("Nimbus".equals(info.getName())) {
						UIManager.setLookAndFeel(info.getClassName());
						break;
					}
				}
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				break;
			case 4:
				try {
					UIManager
							.setLookAndFeel(new SyntheticaOrangeMetallicLookAndFeel());
				} catch (Exception e) {
					e.printStackTrace();
				}
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				break;
			case 5:
				try {
					UIManager.setLookAndFeel(new SyntheticaGreenDreamLookAndFeel());
				} catch (Exception e) {
					e.printStackTrace();
				}
				for (Frame frame : Frame.getFrames()) {
					updateLAFRecursively(frame);
				}
				break;

			default:
				break;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (ClassNotFoundException | InstantiationException
					| IllegalAccessException | UnsupportedLookAndFeelException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			for (Frame frame : Frame.getFrames()) {
				updateLAFRecursively(frame);
			}
		}
	}

	public static void updateLAFRecursively(Window window) {
		for (Window childWindow : window.getOwnedWindows()) {
			updateLAFRecursively(childWindow);
		}
		SwingUtilities.updateComponentTreeUI(window);
	}
}
