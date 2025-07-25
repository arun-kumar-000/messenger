/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package user.ui;

import Db.DBConnection;
import java.awt.Color;
import java.awt.Component;
import java.awt.Point;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.GroupLayout.Alignment;
import javax.swing.DefaultCellEditor;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JComboBox;

/**
 *
 * @author mdi-3
 */
public class SentMessages extends javax.swing.JFrame {

	private static SentMessages sentMessagesObject;
	private static Dashboard dashBoardObject;
	private SendMessage sendMessageObject;
	private ViewMessage viewMessageObject;
	private DBConnection db;
	private String[] USER_DETAILS_DB;
	private static String[] USER_DETAILS;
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
	Vector originalTableModel;
	private JComboBox load_messages;
	/**
	 * Tray params start
	 */
	static TrayIcon trayIcon;
	// Tray param end

	/**
	 * Creates new form Dashboard
	 * @param dashboard 
	 * @param lOGGED_USER_ID2 
	 * @wbp.parser.constructor
	 */
	public SentMessages(String lOGGED_USER_ID2) {
		
		initComponents();
		setLayoutAndIcon();
	}

	public SentMessages(String logged_user,Dashboard dashboard) {
		dashBoardObject=dashboard;
		System.out.println("logged_user: "+logged_user);
		initComponents();
		setLayoutAndIcon();
		sentMessagesObject = this;

		db = new DBConnection();
		USER_DETAILS_DB = db.getUserDetails(logged_user);

		try {
			String user_ip = InetAddress.getLocalHost() + "";
			String[] split = user_ip.split("/");
			LOGGED_MACHINE_USERNAME = "" + split[0];
			LOGGED_IP = "" + split[1];
//            System.out.println(InetAddress.getLocalHost());
		} catch (UnknownHostException ex) {
			Logger.getLogger(SignIn.class.getName()).log(Level.SEVERE, null, ex);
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
		int totalMessages = Integer.parseInt(db.getTotalSentMessages(LOGGED_USER_ID));
//        System.out.println(totalMessages);
		OBJECT_USER_MESSAGES = new Object[totalMessages][8]; // size of the array must be set carefully, first num of
		int days=0;														// rows second for columns
		int d=load_messages.getSelectedIndex();
		switch(d) {
		case 0:
			days=7;	
			break;
		case 1:
			days=15;	
			break;
		case 2:
			days=30;	
			break;
		case 3:
			days=93;	
			break;
		case 4:
			days=365;	
			break;
		case 5:
			days=0;	
			break;
		}
		// get all not deleted messages
		OBJECT_USER_MESSAGES = db.getSentMessages(LOGGED_USER_ID);

		// set column names of the jtable
		String AttributeNames[];
		AttributeNames = new String[9];
		AttributeNames[0] = "ID";
		AttributeNames[1] = "";
		AttributeNames[2] = "Date";
		AttributeNames[3] = "To";
		AttributeNames[4] = "Subject";
		AttributeNames[5] = "Status";
		AttributeNames[6] = "Approved By";
		AttributeNames[7] = "Approved At";
		AttributeNames[8] = "Reply";

		messagesTable.setModel(new javax.swing.table.DefaultTableModel(OBJECT_USER_MESSAGES, AttributeNames) {
			boolean[] canEdit = new boolean[] { false, false, false, false, false, false,false,false,true };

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
		messagesTable.getColumnModel().getColumn(8).setCellRenderer(new ButtonRenderer());
		messagesTable.getColumnModel().getColumn(8).setCellEditor(new ButtonEditor(new JCheckBox()));
//        MyRenderer myRenderer = new MyRenderer();
//        messagesTable.setDefaultRenderer(Object.class, myRenderer);
		originalTableModel = (Vector) ((DefaultTableModel) messagesTable.getModel()).getDataVector().clone();
	}

	public void searchTableContents(String searchString) {
		DefaultTableModel currtableModel = (DefaultTableModel) messagesTable.getModel();
		// To empty the table before search
		currtableModel.setRowCount(0);
		// To search for contents from original table content
		for (Object rows : originalTableModel) {
			Vector rowVector = (Vector) rows;
			for (Object column : rowVector) {
				if (column.toString().toLowerCase().contains(searchString.toLowerCase())) {
					// content found so adding to table
					currtableModel.addRow(rowVector);
					break;
				}
			}
		}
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
			viewMessageObject = new ViewMessage(USER_DETAILS, messageID);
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
		jLabel1 = new javax.swing.JLabel();
		jLabel1.setFont(new Font("Dialog", Font.PLAIN, 13));
		serachMessageTF = new javax.swing.JTextField();

		jMenuItem5.setText("jMenuItem5");

		setTitle("Sent Messages | Mdi Messenger");
		setResizable(true);
		setType(java.awt.Window.Type.UTILITY);

		messagesTable.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
		messagesTable
				.setModel(new javax.swing.table.DefaultTableModel(
						new Object[][] { { null, null, null, null }, { null, null, null, null },
								{ null, null, null, null }, { null, null, null, null } },
						new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
		messagesTable.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mousePressed(java.awt.event.MouseEvent evt) {
				messagesTableMousePressed(evt);
			}
		});
		jScrollPane1.setViewportView(messagesTable);

		jLabel1.setText("Search : ");

		serachMessageTF.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent evt) {
				serachMessageTFKeyPressed(evt);
			}
		});
		
		load_messages = new JComboBox();
		load_messages.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Last 7 Days", "Last 15 Days", "Last 30 Days","Last 6 Month","Last 1 Year","All" }));
		load_messages.setToolTipText("");
		load_messages.setSelectedIndex(0);
		load_messages.setVisible(false);

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1Layout.setHorizontalGroup(
			jPanel1Layout.createParallelGroup(Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup()
					.addContainerGap()
					.addComponent(jLabel1)
					.addGap(3)
					.addComponent(serachMessageTF, GroupLayout.PREFERRED_SIZE, 184, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, 301, Short.MAX_VALUE)
					.addComponent(load_messages, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
					.addGap(23))
				.addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
		);
		jPanel1Layout.setVerticalGroup(
			jPanel1Layout.createParallelGroup(Alignment.TRAILING)
				.addGroup(jPanel1Layout.createSequentialGroup()
					.addGap(0, 5, Short.MAX_VALUE)
					.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
						.addComponent(jLabel1)
						.addComponent(serachMessageTF, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE)
						.addComponent(load_messages, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 365, GroupLayout.PREFERRED_SIZE))
		);
		jPanel1.setLayout(jPanel1Layout);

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

	private void messagesTableMousePressed(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_messagesTableMousePressed
		JTable table = (JTable) evt.getSource();
		Point p = evt.getPoint();
		int row = table.rowAtPoint(p);
		if (evt.getClickCount() == 2) {
			messageRowSelected();
		}
	}// GEN-LAST:event_messagesTableMousePressed

	private void serachMessageTFKeyPressed(java.awt.event.KeyEvent evt) {// GEN-FIRST:event_serachMessageTFKeyPressed
		// TODO add your handling code here:

		searchTableContents("" + serachMessageTF.getText().toString());
	}// GEN-LAST:event_serachMessageTFKeyPressed

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {
		/* Set the Nimbus look and feel */
//		try {
//			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//		} catch (Exception e) {
//			System.err.println("Couldn't use system look and feel.");
//		}

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new SentMessages("131").setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JLabel jLabel1;
	private javax.swing.JMenuItem jMenuItem5;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JScrollPane jScrollPane1;
	private static javax.swing.JTable messagesTable;
	private javax.swing.JTextField serachMessageTF;
	
	static class ButtonRenderer extends JButton implements TableCellRenderer {

        public ButtonRenderer() {
            setText("Reply");
            setBackground(Color.CYAN);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    // Editor for handling the button action
    static class ButtonEditor extends DefaultCellEditor {

        protected JButton button;
        private String value;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);

            // Adding action listener to the button
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Get the value of the first column of the clicked row
                	 int[] selectedRows = messagesTable.getSelectedRows(); 
//         	        if (selectedRows.length <= 0) {
//         	            JOptionPane.showMessageDialog(this, "Select message to reply!", "MDI Messenger", JOptionPane.ERROR_MESSAGE);
//         	            return;
//         	        }
//         	        if (selectedRows.length > 1) {
//         	            JOptionPane.showMessageDialog(this, "Select one message at a time to reply!", "MDI Messenger", JOptionPane.ERROR_MESSAGE);
//         	            return;
//         	        }
         	        int locMessageId = Integer.parseInt(messagesTable.getModel().getValueAt(selectedRows[0], 0).toString());
         	       SendMessage sendMessageObject = new SendMessage(USER_DETAILS, dashBoardObject, locMessageId, false,true);
         	        sendMessageObject.setVisible(true);               
         	        }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            button.setText("Reply");
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return value;
        }
    }
}
