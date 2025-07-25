/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package user.ui.admin;

import Db.DBConnectionAdmin;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author mdi-3
 */
public class TrashAdmin extends javax.swing.JFrame {

	private static TrashAdmin dashBoardObject;
	private SendMessageAdmin sendMessageObject;
	private ViewMessageAdmin viewMessageObject;
	private DBConnectionAdmin db;
	private String[] USER_DETAILS_DB;
	private String[] USER_DETAILS;
	private String LOGGED_IP = "";
	private String LOGGED_MACHINE_USERNAME = "";
	private String LOGGED_USER_ID = "";
	private String LOGGED_USERNAME = "";
	private String LOGGED_NAME = "";
	private String LOGGED_EMAIL = "";
	private String LOGGED_MOBILE = "";
	private String LOGGED_UTYPE = "";
	private String LOGGED_LAST_LOGIN = "";
	private JOptionPane JOptionUnableToConnect;
	private boolean FAILED_TO_CONNECT = false;
	private Object[][] OBJECT_USER_MESSAGES;
	private int[] selectedRows;

	/**
	 * Creates new form Dashboard
	 */
	public TrashAdmin() {
		initComponents();
		setLayoutAndIcon();
	}

	public TrashAdmin(String logged_user) {
		initComponents();
		setLayoutAndIcon();
		dashBoardObject = this;

		db = new DBConnectionAdmin();
		USER_DETAILS_DB = db.getUserDetails(logged_user);

		try {
			String user_ip = InetAddress.getLocalHost() + "";
			String[] split = user_ip.split("/");
			LOGGED_MACHINE_USERNAME = "" + split[0];
			LOGGED_IP = "" + split[1];
//            System.out.println(InetAddress.getLocalHost());
		} catch (UnknownHostException ex) {
			Logger.getLogger(SignInAdmin.class.getName()).log(Level.SEVERE, null, ex);
		}

		LOGGED_USER_ID = USER_DETAILS_DB[0];
		LOGGED_NAME = USER_DETAILS_DB[1];
		LOGGED_USERNAME = USER_DETAILS_DB[2];
		LOGGED_EMAIL = USER_DETAILS_DB[4];
		LOGGED_MOBILE = USER_DETAILS_DB[5];
		LOGGED_UTYPE = USER_DETAILS_DB[6];
		LOGGED_LAST_LOGIN = USER_DETAILS_DB[7];
		loadMessagesTable();

		// gather user details
		USER_DETAILS = new String[10];
		USER_DETAILS[0] = USER_DETAILS_DB[0];
		USER_DETAILS[1] = USER_DETAILS_DB[1];
		USER_DETAILS[2] = USER_DETAILS_DB[2];
		USER_DETAILS[3] = USER_DETAILS_DB[2];
		USER_DETAILS[4] = USER_DETAILS_DB[4];
		USER_DETAILS[5] = USER_DETAILS_DB[5];
		USER_DETAILS[6] = USER_DETAILS_DB[6];
		USER_DETAILS[7] = USER_DETAILS_DB[7];
		USER_DETAILS[8] = LOGGED_MACHINE_USERNAME;
		USER_DETAILS[9] = LOGGED_IP;
	}

	private void loadMessagesTable() {
		int selectedRow = messagesTable.getSelectedRow();
		int totalMessages = Integer.parseInt(db.getTotalDeletedMessages(LOGGED_USER_ID));
//        System.out.println(totalMessages);
		OBJECT_USER_MESSAGES = new Object[totalMessages][8]; // size of the array must be set carefully, first num of
																// rows second for columns

		// get all not deleted messages
		OBJECT_USER_MESSAGES = db.getMessages(LOGGED_USER_ID, true, "");

		// set column names of the jtable
		String AttributeNames[];
		AttributeNames = new String[8];
		AttributeNames[0] = "ID";
		AttributeNames[1] = "";
		AttributeNames[2] = "Date";
		AttributeNames[3] = "From";
		AttributeNames[4] = "Subject";
		AttributeNames[5] = "Status";
		AttributeNames[6] = "Approved By";
		AttributeNames[7] = "Approved At";

		messagesTable.setModel(new javax.swing.table.DefaultTableModel(OBJECT_USER_MESSAGES, AttributeNames) {
			boolean[] canEdit = new boolean[] { false, false, false, false, false, false };

			public boolean isCellEditable(int rowIndex, int columnIndex) {
				return canEdit[columnIndex];
			}
		});
		messagesTable.getTableHeader().setReorderingAllowed(false);
		messagesTable.getTableHeader().setResizingAllowed(false);
		for (int i = 0; i < messagesTable.getColumnCount(); i++) {
			DefaultTableColumnModel colModel = (DefaultTableColumnModel) messagesTable.getColumnModel();
			TableColumn col = colModel.getColumn(i);
			int width = 0, width1 = 0;

			switch (i) {
			case 1:
				col.setPreferredWidth(40);
				break;
			case 2:
				col.setPreferredWidth(120);
				break;
			case 3:
				col.setPreferredWidth(100);
				break;
			case 4:
				col.setPreferredWidth(200);
				break;
			case 5:
				col.setPreferredWidth(80);
				break;
			case 6:
				col.setPreferredWidth(100);
				break;
			}
		}
		messagesTable.getColumnModel().getColumn(0).setMinWidth(0);
		messagesTable.getColumnModel().getColumn(0).setMaxWidth(0);
		messagesTable.getColumnModel().getColumn(0).setWidth(0);
		messagesTable.getColumnModel().getColumn(1).setMinWidth(0);
		messagesTable.getColumnModel().getColumn(1).setMaxWidth(0);
		messagesTable.getColumnModel().getColumn(1).setWidth(0);
	}

	private void messageRowSelected() {
		String selectedMessageID = "";

		int messageID = 0;
		int selected_row = messagesTable.getSelectedRow();
		if (selected_row < 0) {
			return;
		}
		selectedMessageID = messagesTable.getModel().getValueAt(selected_row, 0).toString();
		try {
			messageID = Integer.parseInt(selectedMessageID);
		} catch (Exception e) {
		}
		if (messageID > 0) {
			viewMessageObject = new ViewMessageAdmin(USER_DETAILS, messageID);
			viewMessageObject.setVisible(true);
//            System.out.println("messageID " + messageID);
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

		jMenuItem5 = new javax.swing.JMenuItem();
		jPanel1 = new javax.swing.JPanel();
		jScrollPane1 = new javax.swing.JScrollPane();
		messagesTable = new javax.swing.JTable();
		jPanel2 = new javax.swing.JPanel();
		label_status_bar = new javax.swing.JLabel();

		jMenuItem5.setText("jMenuItem5");

		setTitle("Trash | MDI Messenger");
		setResizable(false);
		setType(java.awt.Window.Type.UTILITY);

		messagesTable.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		messagesTable
				.setModel(new javax.swing.table.DefaultTableModel(
						new Object[][] { { null, null, null, null }, { null, null, null, null },
								{ null, null, null, null }, { null, null, null, null } },
						new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
		jScrollPane1.setViewportView(messagesTable);

		label_status_bar.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
		label_status_bar.setText("Contact admin to recover deleted messages");

		javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
		jPanel2.setLayout(jPanel2Layout);
		jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel2Layout.createSequentialGroup().addContainerGap().addComponent(label_status_bar)
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		jPanel2Layout.setVerticalGroup(
				jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout
						.createSequentialGroup().addComponent(label_status_bar).addGap(0, 6, Short.MAX_VALUE)));

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
				.addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE,
						javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
						.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 372, Short.MAX_VALUE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel2,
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

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {
		/* Set the Nimbus look and feel */
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			System.err.println("Couldn't use system look and feel.");
		}

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new TrashAdmin().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JMenuItem jMenuItem5;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPanel jPanel2;
	private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JLabel label_status_bar;
	private javax.swing.JTable messagesTable;
	// End of variables declaration//GEN-END:variables
}
