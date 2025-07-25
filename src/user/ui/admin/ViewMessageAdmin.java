package user.ui.admin;

import Db.DBConnectionAdmin;
import config.manager.FileHandler;
import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.sound.midi.SysexMessage;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JOptionPane;
import jcifs.smb.SmbFile;
import jcifs.smb.SmbFileInputStream;
import mdimessenger.ServerAuthentication;
import mdimessenger.ServerIpConfig;
import user.ui.ViewMessage;

/**
 *
 * @author mdi-3
 */
public class ViewMessageAdmin extends javax.swing.JFrame {

	private DBConnectionAdmin db;
	private String[] USER_DETAILS;
	private String LOGGED_IP = "";
	private String LOGGED_MACHINE_USERNAME = "";
	private String LOGGED_USER_ID = "";
	private String LOGGED_USERNAME = "";
	private String LOGGED_PASSWORD = "";
	private String LOGGED_NAME = "";
	private String LOGGED_EMAIL = "";
	private String LOGGED_MOBILE = "";
	private String LOGGED_UTYPE = "";
	private String LOGGED_LAST_LOGIN = "";
//    private String DESTINATION_FOLDER = "smb://192.51.11.216/intramail_protected_final/";
	private String DESTINATION_FOLDER = "smb://"+new ServerIpConfig().getServerIP()+"/intramail_files/";
	private String TARGET_FOLDER_TO_SAVE = "";
	private String[][] SERVERS;
	private String[][] USERS;
	private DashboardAdmin dashboardObject;
	/**
	 * File browsing params
	 */
	public JFileChooser jfc = new JFileChooser();
	private File[] file;
	private File[] filepath;
	private SmbFile[] listFiles;
	Vector files = new Vector();
	private JList list;
	Vector<String> selectedList = new Vector<String>();
	Object MESSAGE[];

	/**
	 * Creates new form SendMessage
	 */
	public ViewMessageAdmin() {
		initComponents();
		setLayoutAndIcon();
	}

	public ViewMessageAdmin(String user_details[]) {
		initComponents();
		setLayoutAndIcon();
		USER_DETAILS = user_details;
		db = new DBConnectionAdmin();
		LOGGED_USER_ID = USER_DETAILS[0];
		LOGGED_NAME = USER_DETAILS[1];
		LOGGED_USERNAME = USER_DETAILS[2];
		LOGGED_PASSWORD = USER_DETAILS[3];
		LOGGED_EMAIL = USER_DETAILS[4];
		LOGGED_MOBILE = USER_DETAILS[5];
		LOGGED_UTYPE = USER_DETAILS[6];
		LOGGED_LAST_LOGIN = USER_DETAILS[7];
		LOGGED_MACHINE_USERNAME = USER_DETAILS[8];
		LOGGED_IP = USER_DETAILS[9];

	}

	public ViewMessageAdmin(String user_details[], int messageID) {
		initComponents();
		setLayoutAndIcon();
		USER_DETAILS = user_details;
		db = new DBConnectionAdmin();
		LOGGED_USER_ID = USER_DETAILS[0];
		LOGGED_NAME = USER_DETAILS[1];
		LOGGED_USERNAME = USER_DETAILS[2];
		LOGGED_PASSWORD = USER_DETAILS[3];
		LOGGED_EMAIL = USER_DETAILS[4];
		LOGGED_MOBILE = USER_DETAILS[5];
		LOGGED_UTYPE = USER_DETAILS[6];
		LOGGED_LAST_LOGIN = USER_DETAILS[7];
		LOGGED_MACHINE_USERNAME = USER_DETAILS[8];
		LOGGED_IP = USER_DETAILS[9];
		MESSAGE = db.getMessage(messageID);

		text_from.setText(MESSAGE[3] + "");
//     
		if (MESSAGE[12].equals("NA")) {
			text_to.setText(MESSAGE[10] + "");
		} else {
			text_to.setText(MESSAGE[12] + "");
		}

		if ((MESSAGE[11] + "").equalsIgnoreCase("") || (MESSAGE[11] + "").equalsIgnoreCase("null")) {
			label_destination_server.setVisible(false);
			text_destination_server.setText("");
		} else {
			text_destination_server.setText(MESSAGE[11] + "");
		}
		setTitle(MESSAGE[4] + "");
		text_subject.setText(MESSAGE[4] + "");
		text_date_time.setText(MESSAGE[2] + "");
		text_message_body.setText(MESSAGE[5] + "");
		text_message_body.setCaretPosition(0);
		listAllFiles();
//        int totalFiles = files.size();
//        if (totalFiles <= 0) {
//            button_single_file.setEnabled(false);
//            button_all_files.setEnabled(false);
//        }
//        if ((MESSAGE[6] + "").equalsIgnoreCase("Pending")) {
//            button_single_file.setEnabled(false);
//            button_all_files.setEnabled(false);
//            button_single_file.setToolTipText("Files pending for approval");
//            button_all_files.setToolTipText("Files pending for approval");
//            list_attachments.setToolTipText("Files pending for approval");
//        }
	}

	public ViewMessageAdmin(DashboardAdmin dashboard, String user_details[], int messageID) {
		initComponents();
		setLayoutAndIcon();
		USER_DETAILS = user_details;
		dashboardObject = dashboard;
		db = new DBConnectionAdmin();
		LOGGED_USER_ID = USER_DETAILS[0];
		LOGGED_NAME = USER_DETAILS[1];
		LOGGED_USERNAME = USER_DETAILS[2];
		LOGGED_PASSWORD = USER_DETAILS[3];
		LOGGED_EMAIL = USER_DETAILS[4];
		LOGGED_MOBILE = USER_DETAILS[5];
		LOGGED_UTYPE = USER_DETAILS[6];
		LOGGED_LAST_LOGIN = USER_DETAILS[7];
		LOGGED_MACHINE_USERNAME = USER_DETAILS[8];
		LOGGED_IP = USER_DETAILS[9];
		MESSAGE = db.getMessage(messageID);

		text_from.setText(MESSAGE[3] + "");
		text_to.setText(MESSAGE[10] + "");
		if ((MESSAGE[11] + "").equalsIgnoreCase("") || (MESSAGE[11] + "").equalsIgnoreCase("null")) {
			label_destination_server.setVisible(false);
			text_destination_server.setText("");
		} else {
			text_destination_server.setText(MESSAGE[11] + "");
		}
		setTitle(MESSAGE[4] + "");
		text_subject.setText(MESSAGE[4] + "");
		text_date_time.setText(MESSAGE[2] + "");
		text_message_body.setText(MESSAGE[5] + "");
		text_message_body.setCaretPosition(0);
		listAllFiles();
//        int totalFiles = files.size();
//        if (totalFiles <= 0) {
//            button_single_file.setEnabled(false);
//            button_all_files.setEnabled(false);
//        }
//        if ((MESSAGE[6] + "").equalsIgnoreCase("Pending")) {
//            button_single_file.setEnabled(false);
//            button_all_files.setEnabled(false);
//            button_single_file.setToolTipText("Files pending for approval");
//            button_all_files.setToolTipText("Files pending for approval");
//            list_attachments.setToolTipText("Files pending for approval");
//        }
	}

	private void listAllFiles() {
		try {
			SmbFile smbFile = new SmbFile(DESTINATION_FOLDER + "" + MESSAGE[0] + "/",
					ServerAuthentication.FileServerAuthentication());
			if (smbFile.isDirectory()) {
				listFiles = smbFile.listFiles();
				for (int i = 0; i < listFiles.length; i++) {
					files.add(listFiles[i].getName().toString());
				}
				list_attachments.setListData(files);
				for (SmbFile f : listFiles) {
//                    System.out.println(f.getName());
//                    System.out.println(f.getPath());
					if (f.isDirectory()) {
						for (SmbFile g : f.listFiles()) {
//                            System.out.println(g.getName());
//                            System.out.println(g.getPath());
						}
					}
				}
			}
			// SmbFile.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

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
		jPanel3 = new javax.swing.JPanel();
		jScrollPane1 = new javax.swing.JScrollPane();
		list_attachments = new javax.swing.JList();
		jPanel5 = new javax.swing.JPanel();
		button_single_file = new javax.swing.JButton();
		button_all_files = new javax.swing.JButton();
		jButton3 = new javax.swing.JButton();
		button_approve_files = new javax.swing.JButton();
		scroll_pane_message_body = new javax.swing.JScrollPane();
		text_message_body = new javax.swing.JTextArea();
		jPanel2 = new javax.swing.JPanel();
		jLabel1 = new javax.swing.JLabel();
		text_from = new javax.swing.JLabel();
		text_date_time = new javax.swing.JLabel();
		jLabel2 = new javax.swing.JLabel();
		jScrollPane3 = new javax.swing.JScrollPane();
		text_subject = new javax.swing.JTextArea();
		jLabel3 = new javax.swing.JLabel();
		text_to = new javax.swing.JLabel();
		label_destination_server = new javax.swing.JLabel();
		text_destination_server = new javax.swing.JLabel();

		setTitle("View Message");
		setResizable(false);
		setType((FileHandler.isUnix()) ? java.awt.Window.Type.UTILITY : java.awt.Window.Type.POPUP);

		jScrollPane1.setViewportView(list_attachments);

		button_single_file.setText("Download");
		button_single_file.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_single_fileActionPerformed(evt);
			}
		});

		button_all_files.setText("Download all attachments");
		button_all_files.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_all_filesActionPerformed(evt);
			}
		});

		jButton3.setText("Cancel");
		jButton3.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				jButton3ActionPerformed(evt);
			}
		});

		button_approve_files.setText("Approve Attached Files");
		button_approve_files.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_approve_filesActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
		jPanel5.setLayout(jPanel5Layout);
		jPanel5Layout.setHorizontalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(button_single_file)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addComponent(button_all_files)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
								javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(button_approve_files)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jButton3)
						.addContainerGap()));
		jPanel5Layout.setVerticalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel5Layout.createSequentialGroup()
						.addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(button_single_file).addComponent(button_all_files).addComponent(jButton3)
								.addComponent(button_approve_files))
						.addGap(0, 7, Short.MAX_VALUE)));

		javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
		jPanel3.setLayout(jPanel3Layout);
		jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
				.addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel3Layout.createSequentialGroup()
						.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 104, Short.MAX_VALUE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel5,
								javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)));

		scroll_pane_message_body.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Message",
				javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION,
				new java.awt.Font("Tahoma", 1, 13), new java.awt.Color(102, 102, 102))); // NOI18N

		text_message_body.setEditable(false);
		text_message_body.setColumns(20);
		text_message_body.setLineWrap(true);
		text_message_body.setRows(5);
		scroll_pane_message_body.setViewportView(text_message_body);

		jLabel1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel1.setText("From");

		text_from.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
		text_from.setText("Sender name Username");

		text_date_time.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		text_date_time.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		text_date_time.setText("Date time");

		jLabel2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		jLabel2.setText("Subject");

		jScrollPane3.setBorder(null);

		text_subject.setEditable(false);
		text_subject.setBackground(new java.awt.Color(240, 240, 240));
		text_subject.setColumns(20);
		text_subject.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
		text_subject.setLineWrap(true);
		text_subject.setRows(2);
		text_subject.setBorder(null);
		jScrollPane3.setViewportView(text_subject);

		jLabel3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel3.setText("To");

		text_to.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
		text_to.setText("Receiver name Username");

		label_destination_server.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		label_destination_server.setText("Destination Server");

		text_destination_server.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

		javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
		jPanel2.setLayout(jPanel2Layout);
		jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel2Layout.createSequentialGroup().addContainerGap().addGroup(jPanel2Layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addGroup(jPanel2Layout.createSequentialGroup()
								.addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
								.addComponent(text_from, javax.swing.GroupLayout.PREFERRED_SIZE, 251,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(
										text_date_time, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE))
						.addGroup(jPanel2Layout.createSequentialGroup()
								.addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 36,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
								.addComponent(text_to, javax.swing.GroupLayout.PREFERRED_SIZE, 251,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(label_destination_server)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addComponent(text_destination_server, javax.swing.GroupLayout.PREFERRED_SIZE, 190,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addGroup(jPanel2Layout.createSequentialGroup().addComponent(jLabel2)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
								.addComponent(jScrollPane3)))
						.addContainerGap()));
		jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel2Layout.createSequentialGroup()
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel1).addComponent(text_from).addComponent(text_date_time))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(text_destination_server, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(label_destination_server)
								.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
										.addComponent(jLabel3).addComponent(text_to)))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(jLabel2).addComponent(jScrollPane3,
										javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE))));

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
				.addComponent(scroll_pane_message_body).addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
						.addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addComponent(scroll_pane_message_body, javax.swing.GroupLayout.DEFAULT_SIZE, 260,
								Short.MAX_VALUE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel3,
								javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								javax.swing.GroupLayout.PREFERRED_SIZE)));

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(layout.createSequentialGroup().addGap(0, 0, 0).addComponent(jPanel1,
						javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addGap(0, 0, 0)));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(layout.createSequentialGroup().addGap(0, 0, 0).addComponent(jPanel1,
						javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addGap(0, 0, 0)));

		pack();
	}// </editor-fold>//GEN-END:initComponents

	private void button_single_fileActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_single_fileActionPerformed
		int[] selectedIndices = list_attachments.getSelectedIndices();
		if (selectedIndices.length <= 0) {
			JOptionPane.showMessageDialog(this, "Select a file to download!", "MDI Messenger",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		File directory = getDirectory();
		if (directory == null) {
			return;
		}

		if (directory.isFile()) {
			directory = directory.getParentFile();
//            System.out.println(directory.getPath() + " Parent Dir");
		}

		DateFormat dateFormat = new SimpleDateFormat("dd_MM_yyyy");
		Date date = new Date();
//        System.out.println(dateFormat.format(date));
		String curDate = dateFormat.format(date) + "";
		// TARGET_FOLDER_TO_SAVE = directory.getPath() + "\\temp_" + curDate;
		TARGET_FOLDER_TO_SAVE = directory.getPath();
		File toSaveDir = new File(TARGET_FOLDER_TO_SAVE);
//        int count = 1;
//        if (!toSaveDir.exists()) { //if folder do no exists
//            toSaveDir.mkdir();
//        } else { // if folder exists
//            while (toSaveDir.exists()) {
//                count++;
//                toSaveDir = new File(TARGET_FOLDER_TO_SAVE + "_" + count);
//            }
//            TARGET_FOLDER_TO_SAVE = TARGET_FOLDER_TO_SAVE + "_" + count;
//            toSaveDir = new File(TARGET_FOLDER_TO_SAVE);
//            toSaveDir.mkdir();
//        }

//        System.out.println(TARGET_FOLDER_TO_SAVE);
		File targetFile;
		SmbFile fileToCopy;
		SmbFileInputStream in;
		OutputStream out;
		int rate = 2;
		try {

			for (int i = 0; i < selectedIndices.length; i++) {
				fileToCopy = new SmbFile(DESTINATION_FOLDER + "" + MESSAGE[0] + "/" + files.get(selectedIndices[i]),
						ServerAuthentication.FileServerAuthentication());
				targetFile = new File(TARGET_FOLDER_TO_SAVE + "/" + files.get(selectedIndices[i]));
				int count = 0;
				while (targetFile.exists()) {
					count++;
					targetFile = new File(
							TARGET_FOLDER_TO_SAVE + "/" + files.get(selectedIndices[i]) + "(" + count + ")");
				}
				System.out.println("Path " + fileToCopy);
				in = new SmbFileInputStream(fileToCopy);
				out = new FileOutputStream(targetFile);

				byte[] buf = new byte[1024 * rate];
				int len;
				while ((len = in.read(buf)) > 0) {
					out.write(buf, 0, len);
				}
				in.close();
				out.close();
			}
			// open directory
			Desktop desktop = Desktop.getDesktop();
			try {
				desktop.open(toSaveDir);
			} catch (IllegalArgumentException iae) {
//                System.out.println("File Not Found");
			}
		} catch (Exception ex) {
			Logger.getLogger(ViewMessageAdmin.class.getName()).log(Level.SEVERE, null, ex);
		}

	}// GEN-LAST:event_button_single_fileActionPerformed

	private void button_all_filesActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_all_filesActionPerformed

		File directory = getDirectory();
		if (directory == null) {
			return;
		}

		if (directory.isFile()) {
			directory = directory.getParentFile();
//            System.out.println(directory.getPath() + " Parent Dir");
		}

		DateFormat dateFormat = new SimpleDateFormat("dd_MM_yyyy");
		Date date = new Date();
//        System.out.println(dateFormat.format(date));
		String curDate = dateFormat.format(date) + "";
		TARGET_FOLDER_TO_SAVE = directory.getPath() + "\\temp_" + curDate;

		File toSaveDir = new File(TARGET_FOLDER_TO_SAVE);
		int count = 1;
		if (!toSaveDir.exists()) { // if folder do no exists
			toSaveDir.mkdir();
		} else { // if folder exists
			while (toSaveDir.exists()) {
				count++;
				toSaveDir = new File(TARGET_FOLDER_TO_SAVE + "_" + count);
			}
			TARGET_FOLDER_TO_SAVE = TARGET_FOLDER_TO_SAVE + "_" + count;
			toSaveDir = new File(TARGET_FOLDER_TO_SAVE);
			toSaveDir.mkdir();
		}

//        System.out.println(TARGET_FOLDER_TO_SAVE);
		File targetFile;
		SmbFile fileToCopy;
		SmbFileInputStream in;
		OutputStream out;
		int rate = 2;
		try {

			for (int i = 0; i < files.size(); i++) {
				fileToCopy = new SmbFile(DESTINATION_FOLDER + "" + MESSAGE[0] + "/" + files.get(i),
						ServerAuthentication.FileServerAuthentication());
				targetFile = new File(TARGET_FOLDER_TO_SAVE + "/" + files.get(i));

				in = new SmbFileInputStream(fileToCopy);
				out = new FileOutputStream(targetFile);

				byte[] buf = new byte[1024 * rate];
				int len;
				while ((len = in.read(buf)) > 0) {
					out.write(buf, 0, len);
				}
				in.close();
				out.close();
			}
			// open directory
			Desktop desktop = Desktop.getDesktop();
			try {
				desktop.open(toSaveDir);
			} catch (IllegalArgumentException iae) {
//                System.out.println("File Not Found");
			}
		} catch (Exception ex) {
			Logger.getLogger(ViewMessage.class.getName()).log(Level.SEVERE, null, ex);
		}

	}// GEN-LAST:event_button_all_filesActionPerformed

	private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton3ActionPerformed
		this.setVisible(false);
	}// GEN-LAST:event_jButton3ActionPerformed

	private void button_approve_filesActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_approve_filesActionPerformed
		Object[] options = { "Approve Now", "Cancel" };
		int n = JOptionPane.showOptionDialog(this, "About to approve message", "MDI Messenger",
				JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
		switch (n) {
		case 0: // exit
			db.setStatusApproved(MESSAGE[0] + "", LOGGED_USER_ID);
			dashboardObject.loadMessagesTable();
			dashboardObject.updateStatusBar("Message Approved!");
			this.setVisible(false);
			break;
		case 1:

			break;
		}
	}// GEN-LAST:event_button_approve_filesActionPerformed

	/**
	 * Check whether the system is allowed to download files and select target
	 * folder
	 *
	 * @return
	 */
	public File getDirectory() {
//        if (!LOGGED_IP.equalsIgnoreCase(MESSAGE[9] + "")) {
//            System.out.println("Comparing: " + LOGGED_IP + " > " + MESSAGE[9]);
//            JOptionPane.showMessageDialog(this, "System not authorised to download files!", "MDI Messenger", JOptionPane.ERROR_MESSAGE);
//            return null;
//        }
		jfc.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
//        jfc.setMultiSelectionEnabled(true);
		jfc.setCurrentDirectory(jfc.getFileSystemView().getParentDirectory(new File("C:\\")));
		jfc.setDialogTitle("Save Files To Folder");
		if (jfc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			return jfc.getSelectedFile();
		} else {
			return null;
		}
	}

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new ViewMessageAdmin().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton button_all_files;
	private javax.swing.JButton button_approve_files;
	private javax.swing.JButton button_single_file;
	private javax.swing.JButton jButton3;
	private javax.swing.JLabel jLabel1;
	private javax.swing.JLabel jLabel2;
	private javax.swing.JLabel jLabel3;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPanel jPanel2;
	private javax.swing.JPanel jPanel3;
	private javax.swing.JPanel jPanel5;
	private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JScrollPane jScrollPane3;
	private javax.swing.JLabel label_destination_server;
	private javax.swing.JList list_attachments;
	private javax.swing.JScrollPane scroll_pane_message_body;
	private javax.swing.JLabel text_date_time;
	private javax.swing.JLabel text_destination_server;
	private javax.swing.JLabel text_from;
	private javax.swing.JTextArea text_message_body;
	private javax.swing.JTextArea text_subject;
	private javax.swing.JLabel text_to;
	// End of variables declaration//GEN-END:variables
}
