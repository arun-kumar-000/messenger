package user.ui;

import Db.DBConnection;
import config.manager.FileHandler;
import mdimessenger.ServerAuthentication;
import mdimessenger.ServerIpConfig;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

import jcifs.smb.SmbFile;

/**
 *
 * @author mdi-3
 */
public class SendMessage extends javax.swing.JFrame implements ItemListener {

	public static DBConnection db;
	private Dashboard dashObjectGlobal;
	private SendMessage sendMessageObjectGlobal;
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
	//    private String DESTINATION_FOLDER = "//192.51.11.216/intramail/";
	//    private String DESTINATION_FOLDER = "//192.51.11.216/intramail_protected/";
	//    private String DESTINATION_FOLDER = "smb://192.51.11.216/intramail_protected_final/";
	private String DESTINATION_FOLDER = "smb://"+new ServerIpConfig().getServerIP()+"/intramail_files/";
	private String[][] SERVERS;
	private String[][] USERS;
	private Vector AdRECEIVERS = new Vector();
	/**
	 * File browsing params
	 */
	private SmbFile[] listFiles;
	public JFileChooser jfc = new JFileChooser();
	public File[] file;
	Vector files = new Vector();
	private Vector RECEIVERS = new Vector();
	private JList list;
	Vector<String> selectedList = new Vector<String>();

	/**
	 * Creates new form SendMessageAdmin
	 */
	public SendMessage() {
		initComponents();
		setLayoutAndIcon();
	}

	public SendMessage(String user_details[], Dashboard dashObject) {
		initComponents();
		setLayoutAndIcon();
		dashObjectGlobal = dashObject;
		setCommonParameters(user_details);

		// load servers
		loadServers();

		// loadUsers
		loadUsers();

	}

	/**
	 * reply/forward message constructor
	 *
	 * @param user_details
	 * @param dashObject
	 * @param messageId
	 */
	public SendMessage(String user_details[], Dashboard dashObject, int messageId, boolean isForward,boolean isSentReply) {
		initComponents();
		setLayoutAndIcon();
		dashObjectGlobal = dashObject;
		setCommonParameters(user_details);

		// load servers
		loadServers();
		String[] userDetailsSender=null;
		Object[] messageInfo = db.getMessageInfo(messageId);
		if(isSentReply)
			userDetailsSender = db.getUserDetails(messageInfo[4] + "");
		else
			userDetailsSender = db.getUserDetails(messageInfo[1] + "");
		text_search_user.setText(userDetailsSender[1]);
		// loadUsers
		loadUsers();

		// set selected server
		for (int i = 0; i < SERVERS.length; i++) {
			if ((messageInfo[2] + "").equals(SERVERS[i][2])) {
				combobox_target_server.setSelectedItem(SERVERS[i][1]);
				//                System.out.println("Comparing: " + messageInfo[2] + " & " + SERVERS[i][2]);
			}

		}
		if (!(messageInfo[6] + "").contains("RE:")) {
			text_message_subject.setText("RE: " + messageInfo[6]);

		} else {
			text_message_subject.setText("" + messageInfo[6]);
		}
		listAllFiles(messageInfo[0].toString());
		//        text_message_body.append("\n");
		//        text_message_body.append("On " + messageInfo[8] + " Wrote :" + "\n");
		//        text_message_body.append(messageInfo[15] + "");
		//        text_message_body.setCaretPosition(0);
		//        String selected_user = combobox_to.getSelectedItem() + "";
		//        addReceiversToList(selected_user);
		//        text_message_body.requestFocus();
		text_message_body.append("\n");
		text_message_body.append("On " + messageInfo[8] + "\n");
		text_message_body.append("CC " + messageInfo[16] + " Wrote :" + "\n");
		text_message_body.append(messageInfo[15] + "");
		text_message_body.setCaretPosition(0);
		//        CheckComboStore store = (CheckComboStore) combobox_to.getSelectedItem();
		CheckComboStore store = (CheckComboStore) combobox_to.getItemAt(1);
		String selected_user = store.id + "";
		addReceiversToList1(selected_user);
		text_message_body.requestFocus();
		// now if forward message then set
	}

	private void listAllFiles(String messageID) {
		try {
			SmbFile smbFile = new SmbFile(DESTINATION_FOLDER + "" + messageID + "/",
					ServerAuthentication.FileServerAuthentication());
			if (smbFile.isDirectory()) {
				listFiles = smbFile.listFiles();
				for (int i = 0; i < listFiles.length; i++) {
					files.add(listFiles[i].getPath().toString());

				}
				list_attachments.setListData(files);
			}
			// SmbFile.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void setCommonParameters(String user_details[]) {
		USER_DETAILS = user_details;
		db = new DBConnection();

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
		//        System.out.println("User Details: " + LOGGED_USER_ID + " " + LOGGED_NAME + " " + LOGGED_USERNAME);
	}

	String searchKey = "";

	//    private void loadUsers() {
	//        searchKey = text_search_user.getText() + "";
	//
	//        USERS = db.searchUsers(searchKey);
	//
	//        String[] user_names = new String[USERS.length];
	//
	//        for (int i = 0; i < USERS.length; i++) {
	//            user_names[i] = USERS[i][1] + " - " + USERS[i][2];
	//        }
	//        DefaultComboBoxModel model = new DefaultComboBoxModel(user_names);
	//        combobox_to.setModel(model);
	//    }

	private void loadUsers() {
		searchKey = text_search_user.getText() + "";

		USERS = db.searchUsers(searchKey);
		System.out.println(USERS.length + "nm");
		String[] user_names = new String[USERS.length];
		Boolean[] values = new Boolean[USERS.length];
		CheckComboStore[] stores = new CheckComboStore[USERS.length];
		//        stores[0] = new CheckComboStore( "Select User", "UserName",Boolean.FALSE);
		for (int i = 0; i < USERS.length; i++) {
			values[i] = Boolean.FALSE;
			//            user_names[i] = USERS[i][1] + " - " + USERS[i][2];
			stores[i] = new CheckComboStore(USERS[i][1], USERS[i][2], values[i]);

		}

		DefaultComboBoxModel model = new DefaultComboBoxModel(stores);
		combobox_to.setModel(model);
		combobox_to.setRenderer(new CheckComboRenderer());

		combobox_to.addItemListener(this);

	}

	//    private String getTargetUserID() {
	//        String selectedUser = combobox_to.getSelectedItem() + "";
	//        String[] splitUser = selectedUser.split(" - ");
	//        for (int i = 0; i < USERS.length; i++) {
	//            if (USERS[i][2].equals(splitUser[1])) {
	//                return USERS[i][0] + "";
	//            }
	//        }
	//        return "";
	//    }
	private String getTargetUserIDByUser(String selectedUser) {

		for (int i = 0; i < USERS.length; i++) {
			if (USERS[i][1].equals(selectedUser)) {

				return USERS[i][0];
			}
		}
		return "";
	}
	//    private String getTargetUserIDByUser(String selectedUser) {
	//        String[] splitUser = selectedUser.split(" - ");
	//        for (int i = 0; i < USERS.length; i++) {
	//            if (USERS[i][2].equals(splitUser[1])) {
	//                return USERS[i][0] + "";
	//            }
	//        }
	//        return "";
	//    }

	private void loadServers() {
		SERVERS = db.getServers();
		String[] server_names = new String[SERVERS.length];

		for (int i = 0; i < SERVERS.length; i++) {
			server_names[i] = SERVERS[i][1];
		}
		DefaultComboBoxModel model = new DefaultComboBoxModel(server_names);
		combobox_target_server.setModel(model);
	}

	private String getTargetServerIP() {
		String selectedServer = combobox_target_server.getSelectedItem() + "";
		for (int i = 0; i < SERVERS.length; i++) {
			if (SERVERS[i][1].equals(selectedServer)) {
				return SERVERS[i][2] + "";
			}
		}
		return "";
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
		jPanel2 = new javax.swing.JPanel();
		jLabel1 = new javax.swing.JLabel();
		text_search_user = new javax.swing.JTextField();
		combobox_to = new javax.swing.JComboBox();
		jScrollPane4 = new javax.swing.JScrollPane();
		list_receivers = new javax.swing.JList();
		jLabel7 = new javax.swing.JLabel();
		btn_add_receiver = new javax.swing.JButton();
		btn_remove_receiver = new javax.swing.JButton();
		btn_clear_receiver = new javax.swing.JButton();
		jPanel3 = new javax.swing.JPanel();
		jLabel4 = new javax.swing.JLabel();
		text_message_subject = new javax.swing.JTextField();
		jLabel5 = new javax.swing.JLabel();
		jScrollPane2 = new javax.swing.JScrollPane();
		text_message_body = new javax.swing.JTextArea();
		jLabel6 = new javax.swing.JLabel();
		jScrollPane1 = new javax.swing.JScrollPane();
		list_attachments = new javax.swing.JList();
		jPanel4 = new javax.swing.JPanel();
		button_add_file = new javax.swing.JButton();
		button_remove_file = new javax.swing.JButton();
		jLabel3 = new javax.swing.JLabel();
		combobox_target_server = new javax.swing.JComboBox();
		button_send_message = new javax.swing.JButton();

		setTitle("New Message");
		setResizable(false);
		setType((FileHandler.isUnix()) ? java.awt.Window.Type.UTILITY : java.awt.Window.Type.POPUP);

		jLabel1.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel1.setText("Search");

		text_search_user.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyReleased(java.awt.event.KeyEvent evt) {
				searchUser(evt);
			}
		});

		jScrollPane4.setViewportView(list_receivers);

		jLabel7.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel7.setText("To");

		btn_add_receiver.setText("Add");
		btn_add_receiver.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btn_add_receiverActionPerformed(evt);
			}
		});

		btn_remove_receiver.setText("Remove");
		btn_remove_receiver.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btn_remove_receiverActionPerformed(evt);
			}
		});

		btn_clear_receiver.setText("Clear");
		btn_clear_receiver.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btn_clear_receiverActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
		jPanel2.setLayout(jPanel2Layout);
		jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel2Layout.createSequentialGroup().addContainerGap()
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
								.addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(jPanel2Layout.createSequentialGroup()
										.addComponent(text_search_user, javax.swing.GroupLayout.PREFERRED_SIZE, 211,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(combobox_to, 0, javax.swing.GroupLayout.DEFAULT_SIZE,
												Short.MAX_VALUE))
								.addGroup(jPanel2Layout.createSequentialGroup()
										.addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 401,
												Short.MAX_VALUE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addGroup(jPanel2Layout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(btn_add_receiver, javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(btn_remove_receiver, javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(btn_clear_receiver,
														javax.swing.GroupLayout.PREFERRED_SIZE, 81,
														javax.swing.GroupLayout.PREFERRED_SIZE))))
						.addContainerGap()));
		jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel2Layout.createSequentialGroup().addContainerGap()
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel1)
								.addComponent(text_search_user, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(combobox_to, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(jPanel2Layout.createSequentialGroup().addComponent(jLabel7).addPreferredGap(
										javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67,
										javax.swing.GroupLayout.PREFERRED_SIZE))
								.addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout
										.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
										.addGroup(jPanel2Layout.createSequentialGroup().addComponent(btn_add_receiver)
												.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
												.addComponent(btn_remove_receiver)
												.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
												.addComponent(btn_clear_receiver))
										.addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 83,
												javax.swing.GroupLayout.PREFERRED_SIZE)))
						.addGap(7, 7, 7)));

		jLabel4.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel4.setText("Subject");

		jLabel5.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel5.setText("Message");

		text_message_body.setColumns(20);
		text_message_body.setLineWrap(true);
		text_message_body.setRows(5);
		jScrollPane2.setViewportView(text_message_body);

		jLabel6.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel6.setText("Attachments");

		jScrollPane1.setViewportView(list_attachments);

		button_add_file.setText("Add File");
		button_add_file.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_add_fileActionPerformed(evt);
			}
		});

		button_remove_file.setText("Remove File");
		button_remove_file.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_remove_fileActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
		jPanel4.setLayout(jPanel4Layout);
		jPanel4Layout.setHorizontalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel4Layout.createSequentialGroup().addGap(0, 0, 0)
						.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
								.addComponent(button_add_file, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(button_remove_file, javax.swing.GroupLayout.DEFAULT_SIZE, 100,
										Short.MAX_VALUE))
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		jPanel4Layout.setVerticalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel4Layout.createSequentialGroup().addComponent(button_add_file)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
								javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(button_remove_file)));

		jLabel3.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		jLabel3.setText("Destination Server");

		combobox_target_server.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				combobox_target_serverActionPerformed(evt);
			}
		});

		button_send_message.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
		button_send_message.setText("Send");
		button_send_message.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				button_send_messageActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
		jPanel3.setLayout(jPanel3Layout);
		jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel3Layout.createSequentialGroup()
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
								.addGroup(jPanel3Layout.createSequentialGroup()
										.addGroup(jPanel3Layout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 80,
														Short.MAX_VALUE)
												.addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addGroup(jPanel3Layout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 489,
														Short.MAX_VALUE)
												.addComponent(text_message_subject)))
								.addGroup(jPanel3Layout.createSequentialGroup()
										.addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 81,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addComponent(
												jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 262,
												Short.MAX_VALUE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addGroup(jPanel3Layout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout
														.createSequentialGroup()
														.addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE,
																101, javax.swing.GroupLayout.PREFERRED_SIZE)
														.addPreferredGap(
																javax.swing.LayoutStyle.ComponentPlacement.RELATED)
														.addComponent(button_send_message,
																javax.swing.GroupLayout.DEFAULT_SIZE, 113,
																Short.MAX_VALUE))
												.addComponent(combobox_target_server,
														javax.swing.GroupLayout.Alignment.TRAILING, 0,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING,
														javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
						.addContainerGap()));
		jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel3Layout.createSequentialGroup().addGap(0, 0, 0)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel4).addComponent(text_message_subject,
										javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(jPanel3Layout.createSequentialGroup().addComponent(jLabel5).addGap(0, 0,
										Short.MAX_VALUE))
								.addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(jLabel6)
								.addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 99,
										javax.swing.GroupLayout.PREFERRED_SIZE)
								.addGroup(jPanel3Layout.createSequentialGroup().addComponent(jLabel3)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addComponent(combobox_target_server, javax.swing.GroupLayout.PREFERRED_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addGap(11, 11, 11)
										.addGroup(jPanel3Layout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
												.addComponent(button_send_message, javax.swing.GroupLayout.DEFAULT_SIZE,
														javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
						.addContainerGap()));

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
				.addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
						.addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel3,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
								Short.MAX_VALUE)));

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

	private void searchUser(java.awt.event.KeyEvent evt) {// GEN-FIRST:event_searchUser
		loadUsers();
	}// GEN-LAST:event_searchUser

	private void button_remove_fileActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_remove_fileActionPerformed
		// TODO add your handling code here:
		int[] selectedIndices = list_attachments.getSelectedIndices();
		if (selectedIndices.length <= 0) {
			JOptionPane.showMessageDialog(this, "Select file to remove!", "No file selected!",
					JOptionPane.ERROR_MESSAGE);
		} else {
			for (int i = selectedIndices.length - 1; i >= 0; i--) {
				files.removeElementAt(selectedIndices[i]);
				//                System.out.println(selectedIndices[i]);
			}
			list_attachments.setListData(files);
		}
	}// GEN-LAST:event_button_remove_fileActionPerformed

	private void button_send_messageActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_send_messageActionPerformed
		// TODO add your handling code here:
		//        if (combobox_to.getSelectedIndex() < 0) {
		//            JOptionPane.showMessageDialog(this, "Select user to send message!", "No user selected!", JOptionPane.ERROR_MESSAGE);
		//            combobox_to.requestFocus();
		//            return;
		//        }
		loadUsers();
		if (RECEIVERS.size() <= 0) {
			JOptionPane.showMessageDialog(this, "Select user(s) to send message!", "No user selected!",
					JOptionPane.ERROR_MESSAGE);
			combobox_to.requestFocus();
			return;
		}
		String message_subject = "", message_body = "";
		message_subject = text_message_subject.getText() + "";
		if (message_subject.length() == 0) {
			JOptionPane.showMessageDialog(this, "Enter Subject to send message!", "Enter Subject",
					JOptionPane.ERROR_MESSAGE);
			return;
		}
		message_body = text_message_body.getText() + "";

		String[] data = new String[10];
		data[0] = LOGGED_USER_ID;
		data[1] = LOGGED_IP;
		data[2] = LOGGED_MACHINE_USERNAME; // machine user
		//        data[3] = getTargetUserID(); // target user ID
		data[4] = getTargetServerIP(); // target server IP
		data[5] = message_subject; // message subject
		data[6] = message_body; // message body
		data[7] = files.size() + ""; // attachment count
		data[8] = db.getSetting("bypass_status");
		Object[] arr = RECEIVERS.toArray();
		StringBuilder str = new StringBuilder("");

		// Traversing the ArrayList
		for (Object eachstring : arr) {

			// Each element in ArrayList is appended
			// followed by comma
			String[] newcc = ((String) eachstring).split("-");
			str.append(newcc[0]).append(",");
		}
		if (str.length() > 0) {
			str.deleteCharAt(str.length() - 1);
		}
		// StringBuffer to String conversion
		String commaseparatedlist = str.toString();
		data[9] = commaseparatedlist;
		for (int i = 0; i < RECEIVERS.size(); i++) {
			data[3] = getTargetUserIDByUser(RECEIVERS.get(i) + ""); // target user ID
			//            System.out.println("Sending message to: " + RECEIVERS.get(i) + " > " + data[3]);
			int sendMessage = db.sendMessage(data);
			if (sendMessage > 0) {
				this.setVisible(false);
				SendFiles sendFiles = new SendFiles(dashObjectGlobal, files, sendMessage);
				if (files.size() > 0) {
					sendFiles.SendInBackround();
				}
			} else {
				JOptionPane.showMessageDialog(this, "Unable to deliver message!", "MDI Messenger",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}// GEN-LAST:event_button_send_messageActionPerformed

	private void button_add_fileActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_button_add_fileActionPerformed

		try {
			file = getMultipleFile();
			// files.clear();
			final String[] values = new String[file.length];
			for (int i = 0; i < file.length; i++) {
				// System.out.println("" + file[i].getPath());
				values[i] = file[i].getName();
				files.add(file[i].getPath().toString());
			}

			list_attachments.setListData(files);
		} catch (Exception e2) {
			// TODO: handle exception
		}
	}// GEN-LAST:event_button_add_fileActionPerformed

	private void combobox_target_serverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_combobox_target_serverActionPerformed
		// TODO add your handling code here:
	}// GEN-LAST:event_combobox_target_serverActionPerformed

	private void btn_add_receiverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btn_add_receiverActionPerformed
		if (combobox_to.getSelectedIndex() < 0) {
			JOptionPane.showMessageDialog(this, "Select user to send message!", "No user selected!",
					JOptionPane.ERROR_MESSAGE);
			combobox_to.requestFocus();
			return;
		}
		String selected_user = combobox_to.getSelectedItem() + ""; 
		addReceiversToList(selected_user);
	}// GEN-LAST:event_btn_add_receiverActionPerformed
	//    private void addReceiversToList(String add_receiver) {
	//        boolean all_fine = true;
	////        System.out.println("Size: " + RECEIVERS.size());
	//        for (int i = 0; i < RECEIVERS.size(); i++) {
	////            System.out.println("Comparing: " + add_receiver + " <> " + RECEIVERS.get(i));
	//            if ((add_receiver + "").equalsIgnoreCase(RECEIVERS.get(i) + "")) {
	//                all_fine = false;
	//            }
	//        }
	//        if (all_fine) {
	//            RECEIVERS.add(add_receiver + "");
	//        }
	//        list_receivers.setListData(RECEIVERS);
	//        text_search_user.setText("");
	//        text_search_user.requestFocus();
	//        loadUsers();
	//    }

	private void addReceiversToList(String add_receiver) {
		LinkedHashSet<String> hashSet = new LinkedHashSet<String>(AdRECEIVERS);

		// clear all elements of vector
		AdRECEIVERS.clear();

		// add all unique elements LinkedHashSet to the
		// vector
		AdRECEIVERS.addAll(hashSet);

		RECEIVERS = AdRECEIVERS;
		list_receivers.setListData(AdRECEIVERS);

		text_search_user.setText("");
		text_search_user.requestFocus();
		loadUsers();
	}

	private void addReceiversToList1(String add_receiver) {

		RECEIVERS.add(add_receiver + "");
		AdRECEIVERS.add(add_receiver + "");
		list_receivers.setListData(RECEIVERS);

		text_search_user.setText("");
		text_search_user.requestFocus();
		loadUsers();
		//      AdRECEIVERS.clear();
	}

	private void btn_remove_receiverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btn_remove_receiverActionPerformed
		if (RECEIVERS.size() > 0) {
			int[] selectedIndices = list_receivers.getSelectedIndices();
			if (selectedIndices.length <= 0) {
				JOptionPane.showMessageDialog(this, "Select user to remove!", "No user selected!",
						JOptionPane.ERROR_MESSAGE);
			} else {
				for (int i = selectedIndices.length - 1; i >= 0; i--) {
					RECEIVERS.removeElementAt(selectedIndices[i]);
					// System.out.println(selectedIndices[i]);
				}
				list_receivers.setListData(RECEIVERS);
			}
		}
	}// GEN-LAST:event_btn_remove_receiverActionPerformed

	private void btn_clear_receiverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btn_clear_receiverActionPerformed
		RECEIVERS.clear();
		list_receivers.setListData(RECEIVERS);
	}// GEN-LAST:event_btn_clear_receiverActionPerformed

	/**
	 * get files by file browser
	 *
	 * @return
	 */
	public File[] getMultipleFile() {
		FileNameExtensionFilter filter = new FileNameExtensionFilter("PDF Files", "pdf", "pdf");
		//        jfc.setFileFilter(filter);
		jfc.setMultiSelectionEnabled(true);
		jfc.setDialogTitle("Attach Files");
		if (jfc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			return jfc.getSelectedFiles();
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
				db=new DBConnection();
				new SendMessage().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton btn_add_receiver;
	private javax.swing.JButton btn_clear_receiver;
	private javax.swing.JButton btn_remove_receiver;
	private javax.swing.JButton button_add_file;
	private javax.swing.JButton button_remove_file;
	private javax.swing.JButton button_send_message;
	private javax.swing.JComboBox combobox_target_server;
	private javax.swing.JComboBox combobox_to;
	private javax.swing.JLabel jLabel1;
	private javax.swing.JLabel jLabel3;
	private javax.swing.JLabel jLabel4;
	private javax.swing.JLabel jLabel5;
	private javax.swing.JLabel jLabel6;
	private javax.swing.JLabel jLabel7;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPanel jPanel2;
	private javax.swing.JPanel jPanel3;
	private javax.swing.JPanel jPanel4;
	private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JScrollPane jScrollPane2;
	private javax.swing.JScrollPane jScrollPane4;
	private javax.swing.JList list_attachments;
	private javax.swing.JList list_receivers;
	private javax.swing.JTextArea text_message_body;
	private javax.swing.JTextField text_message_subject;
	private javax.swing.JTextField text_search_user;
	// End of variables declaration//GEN-END:variables

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub

		if (e.getStateChange() == ItemEvent.SELECTED) {
			CheckComboStore store = (CheckComboStore) combobox_to.getSelectedItem();
			System.out.println("storeaction" + store.id);

			CheckComboRenderer ccr = (CheckComboRenderer) combobox_to.getRenderer();
			ccr.checkBox.setSelected((store.state = !store.state));
			if (store.state) {
				AdRECEIVERS.add(store.id);
			}

			//	              combobox_to.setPopupVisible(true);
		}
		SwingUtilities.invokeLater(new Runnable() {

			public void run() {
				// System.out.println()
				combobox_to.showPopup();
			}

		});
	}
}

class CheckComboStore {
	String id;
	String value;
	Boolean state;

	public CheckComboStore(String id, String state, Boolean state1) {
		this.id = id;
		this.value = state;
		this.state = state1;
	}
}

class CheckComboRenderer implements ListCellRenderer {
	JCheckBox checkBox;
	private Map<String, JCheckBox> items = new HashMap<>();

	public CheckComboRenderer() {
		checkBox = new JCheckBox();

	}

	public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected,
			boolean cellHasFocus) {
		CheckComboStore store = (CheckComboStore) value;
		checkBox.setText(store.id);

		checkBox.setSelected(((Boolean) store.state).booleanValue());
		checkBox.setBackground(isSelected ? Color.red : Color.white);
		checkBox.setForeground(isSelected ? Color.white : Color.black);
		return checkBox;
	}
}
