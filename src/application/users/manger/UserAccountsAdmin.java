/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package application.users.manger;

import Db.DBConnectionAdmin;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;
import javax.swing.GroupLayout.Alignment;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Amit
 */
public class UserAccountsAdmin extends javax.swing.JFrame {

	private DBConnectionAdmin db;
	Object ObjectArray_Users[][];
	String ACCESS_RIGHTS[] = new String[10];
	String selected_UID = "";
	String LoadCase = "";
	final DefaultComboBoxModel btchName = new DefaultComboBoxModel();
	boolean executeUpdate = false;

	/**
	 * Creates new form UserAccountsAdmin
	 */
	public UserAccountsAdmin() {
		initComponents();
		setLayoutAndIcon();
		db = new DBConnectionAdmin();

		loadMessagesTable();
	}

	public void loadMessagesTable() {
		ObjectArray_Users = db.getUsers();
		// set column names of the jtable
		String AttributeNames[];
		AttributeNames = new String[8];
		 AttributeNames[0] = "ID";
		AttributeNames[1] = "Name";
		AttributeNames[2] = "Username";
//        AttributeNames[3] = "Password";
//        AttributeNames[4] = "Email";
//        AttributeNames[5] = "Mobile";
		AttributeNames[3] = "User Type";
		AttributeNames[4] = "Last login";
		AttributeNames[5] = "Status";
//        AttributeNames[6] = "Password";
		AttributeNames[6] = "unit";
		AttributeNames[7] = "Department";

		usersTable.setModel(new javax.swing.table.DefaultTableModel(ObjectArray_Users, AttributeNames) {
			boolean[] canEdit = new boolean[] { false, false, false, false, false, false, false,false };

			public boolean isCellEditable(int rowIndex, int columnIndex) {
				return canEdit[columnIndex];
			}
		});
		usersTable.getTableHeader().setReorderingAllowed(false);
//        usersTable.getTableHeader().setResizingAllowed(false);
		for (int i = 0; i < usersTable.getColumnCount(); i++) {
			DefaultTableColumnModel colModel = (DefaultTableColumnModel) usersTable.getColumnModel();
			TableColumn col = colModel.getColumn(i);
			int width = 0;

			switch (i) {
			case 1:
				col.setPreferredWidth(140);
				break;
			case 2:
				col.setPreferredWidth(140);
				break;
			case 3:
				col.setPreferredWidth(100);
				break;
			case 4:
				col.setPreferredWidth(150);
				break;
			case 5:
				col.setPreferredWidth(70);
				break;
			case 6:
				col.setPreferredWidth(60);
				break;
			}
		}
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

		mainPanel = new javax.swing.JPanel();
		jScrollPane1 = new javax.swing.JScrollPane();
		usersTable = new javax.swing.JTable();
		jPanel4 = new javax.swing.JPanel();
		jLabel7 = new javax.swing.JLabel();
		jLabel8 = new javax.swing.JLabel();
		jLabel9 = new javax.swing.JLabel();
		textUsersTab_username = new javax.swing.JTextField();
		textUsersTab_name = new javax.swing.JTextField();
		textUsersTab_password = new javax.swing.JTextField();
		jLabel2 = new javax.swing.JLabel();
		jPanel1 = new javax.swing.JPanel();
		btnusersTab_AddNew = new javax.swing.JButton();
		btnusersTab_Delete = new javax.swing.JButton();
		btnusersTab_Update = new javax.swing.JButton();
		btnusersTab_Clear = new javax.swing.JButton();
		combo_utype = new javax.swing.JComboBox();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
		setTitle("User Management");

		mainPanel.setOpaque(false);
		mainPanel.setPreferredSize(new java.awt.Dimension(815, 596));

		usersTable.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		usersTable.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null, null,null},
			},
			new String[] {
				"A", "B", "C", "D", "E", "F", "G","H"
			}
		));
		usersTable.getColumnModel().getColumn(0).setPreferredWidth(0);
		usersTable.getColumnModel().getColumn(0).setMinWidth(0);
		usersTable.getColumnModel().getColumn(0).setMaxWidth(0);
		usersTable.getColumnModel().getColumn(1).setPreferredWidth(155);
		usersTable.getColumnModel().getColumn(2).setPreferredWidth(119);
		usersTable.getColumnModel().getColumn(3).setPreferredWidth(110);
		usersTable.getColumnModel().getColumn(4).setPreferredWidth(156);
		usersTable.getColumnModel().getColumn(5).setPreferredWidth(0);
		usersTable.getColumnModel().getColumn(5).setMinWidth(0);
		usersTable.getColumnModel().getColumn(5).setMaxWidth(0);
		usersTable.getColumnModel().getColumn(6).setPreferredWidth(112);
		usersTable.setToolTipText("Select an entry to perform an action");
		usersTable.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		usersTable.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				usersTableMouseClicked(evt);
			}
		});
		jScrollPane1.setViewportView(usersTable);

		jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel7.setText("Name");

		jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel8.setText("Username");

		jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel9.setText("Password");

		jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
		jLabel2.setText("User Type");

		btnusersTab_AddNew.setText("Add");
		btnusersTab_AddNew.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btnusersTab_AddNewActionPerformed(evt);
			}
		});

		btnusersTab_Delete.setText("Delete");
		btnusersTab_Delete.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btnusersTab_DeleteActionPerformed(evt);
			}
		});

		btnusersTab_Update.setText("Update Password");
		btnusersTab_Update.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btnusersTab_UpdateActionPerformed(evt);
			}
		});

		btnusersTab_Clear.setText("Clear");
		btnusersTab_Clear.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				btnusersTab_ClearActionPerformed(evt);
			}
		});

		JLabel lblNewLabel = new JLabel("Status");

		combo_status = new JComboBox();
		combo_status.setModel(new DefaultComboBoxModel(new String[] { "Active", "Inactive" }));

		JButton btnNewButton = new JButton("Update User");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = textUsersTab_name.getText();
				String depart = text_depart.getText();
				System.out.print(name);

				int selected_status = combo_status.getSelectedIndex();
				int selected_unit = comboBox.getSelectedIndex();
				if (name.equals("")) {
					JOptionPane.showMessageDialog(null, "Please Select User!", "MDI Messenger",
							JOptionPane.INFORMATION_MESSAGE);
				}
				int status;
				if (selected_status == 0) {
					status = 1;
				} else {
					status = 0;
				}
				String unit = "";
				unit = comboBox.getSelectedItem().toString();
				int d = db.update_status(name, unit, status, depart);
				if (d > 0) {
					JOptionPane.showMessageDialog(null, "Sucessfully Updated ", "MDI Messenger",
							JOptionPane.INFORMATION_MESSAGE);
					loadMessagesTable();
					refresh();
				} else {
					JOptionPane.showMessageDialog(null, "Failed to Update", "MDI Messenger", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup().addGap(0).addComponent(btnusersTab_AddNew)
						.addPreferredGap(ComponentPlacement.RELATED).addComponent(btnusersTab_Delete)
						.addPreferredGap(ComponentPlacement.RELATED).addComponent(btnusersTab_Update).addGap(18)
						.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 126, Short.MAX_VALUE)
						.addPreferredGap(ComponentPlacement.RELATED).addComponent(btnusersTab_Clear)
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(combo_status, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE)
						.addContainerGap()));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING)
				.addGroup(jPanel1Layout.createSequentialGroup().addContainerGap(19, Short.MAX_VALUE)
						.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
								.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
										.addComponent(btnusersTab_AddNew).addComponent(btnusersTab_Delete)
										.addComponent(btnusersTab_Update).addComponent(btnNewButton))
								.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
										.addComponent(combo_status, GroupLayout.PREFERRED_SIZE,
												GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
										.addComponent(btnusersTab_Clear).addComponent(lblNewLabel)))));
		jPanel1.setLayout(jPanel1Layout);

		combo_utype.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Standard User", "Admin User" }));

		JLabel lblUnit = new JLabel("Unit");

		JLabel lblDepart = new JLabel("Deptt");

		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(
				new String[] { "Unit 1", "Unit 2", "Unit 3", "Unit 4", "Unit 5", "Unit 6", "Kesari", "Saha" }));

		text_depart = new JTextField();
		text_depart.setColumns(10);

		javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
		jPanel4Layout
				.setHorizontalGroup(
						jPanel4Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel4Layout
								.createSequentialGroup().addContainerGap().addGroup(jPanel4Layout
										.createParallelGroup(Alignment.LEADING)
										.addComponent(
												jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE,
												Short.MAX_VALUE)
										.addGroup(jPanel4Layout.createSequentialGroup()
												.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING, false)
														.addComponent(jLabel2, GroupLayout.DEFAULT_SIZE, 76,
																Short.MAX_VALUE)
														.addComponent(jLabel7, GroupLayout.DEFAULT_SIZE,
																GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
												.addPreferredGap(ComponentPlacement.RELATED)
												.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING)
														.addComponent(combo_utype, GroupLayout.PREFERRED_SIZE, 178,
																GroupLayout.PREFERRED_SIZE)
														.addComponent(textUsersTab_name, GroupLayout.PREFERRED_SIZE,
																185, GroupLayout.PREFERRED_SIZE))
												.addPreferredGap(ComponentPlacement.UNRELATED)
												.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING, false)
														.addComponent(jLabel8, GroupLayout.PREFERRED_SIZE, 70,
																Short.MAX_VALUE)
														.addComponent(jLabel9, GroupLayout.DEFAULT_SIZE,
																GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
												.addPreferredGap(ComponentPlacement.RELATED)
												.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING, false)
														.addComponent(textUsersTab_password)
														.addComponent(textUsersTab_username, GroupLayout.DEFAULT_SIZE,
																131, Short.MAX_VALUE))
												.addGap(12)
												.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING)
														.addGroup(jPanel4Layout.createSequentialGroup()
																.addComponent(lblDepart).addGap(6).addComponent(
																		text_depart, GroupLayout.PREFERRED_SIZE,
																		GroupLayout.DEFAULT_SIZE,
																		GroupLayout.PREFERRED_SIZE))
														.addGroup(jPanel4Layout.createSequentialGroup()
																.addComponent(lblUnit)
																.addPreferredGap(ComponentPlacement.RELATED)
																.addComponent(comboBox, 0, 149, Short.MAX_VALUE)))))
								.addContainerGap()));
		jPanel4Layout.setVerticalGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel4Layout
				.createSequentialGroup().addContainerGap()
				.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel4Layout
						.createSequentialGroup()
						.addGroup(jPanel4Layout.createParallelGroup(Alignment.LEADING).addGroup(jPanel4Layout
								.createSequentialGroup()
								.addGroup(jPanel4Layout.createParallelGroup(Alignment.BASELINE).addComponent(jLabel2)
										.addComponent(textUsersTab_username, GroupLayout.PREFERRED_SIZE,
												GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
										.addComponent(jLabel8).addComponent(combo_utype, GroupLayout.PREFERRED_SIZE,
												GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
								.addGap(0, 28, Short.MAX_VALUE))
								.addGroup(Alignment.TRAILING,
										jPanel4Layout.createParallelGroup(Alignment.BASELINE).addComponent(jLabel7)
												.addComponent(textUsersTab_name, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addComponent(jLabel9).addComponent(textUsersTab_password,
														GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
														GroupLayout.PREFERRED_SIZE)))
						.addPreferredGap(ComponentPlacement.RELATED))
						.addGroup(jPanel4Layout.createSequentialGroup()
								.addGroup(jPanel4Layout.createParallelGroup(Alignment.BASELINE)
										.addComponent(comboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(lblUnit))
								.addPreferredGap(ComponentPlacement.UNRELATED)
								.addGroup(jPanel4Layout.createParallelGroup(Alignment.BASELINE)
										.addComponent(text_depart, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(lblDepart))
								.addGap(3)))
				.addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
				.addContainerGap()));
		jPanel4.setLayout(jPanel4Layout);

		javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
		mainPanelLayout.setHorizontalGroup(mainPanelLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 748, Short.MAX_VALUE)
				.addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
						.addComponent(jPanel4, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addContainerGap()));
		mainPanelLayout.setVerticalGroup(mainPanelLayout.createParallelGroup(Alignment.LEADING).addGroup(mainPanelLayout
				.createSequentialGroup().addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
				.addPreferredGap(ComponentPlacement.RELATED)
				.addComponent(jPanel4, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
				.addContainerGap()));
		mainPanel.setLayout(mainPanelLayout);

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 719, Short.MAX_VALUE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 515, Short.MAX_VALUE));

		pack();
	}// </editor-fold>//GEN-END:initComponents
	private void refresh() {
		combo_utype.setSelectedIndex(0);
		textUsersTab_username.setText("");
		textUsersTab_name.setText("");
		textUsersTab_password.setText("");
		text_depart.setText("");
		comboBox.setSelectedIndex(0);
		combo_status.setSelectedIndex(0);
	}

	private void usersTableMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_usersTableMouseClicked
		String selected_UserName = "", selected_Name = "", selected_utye = "", selected_status = "", selected_unit = "",
				selected_depart = "";
		int selected_row = usersTable.getSelectedRow();

		 selected_UID = usersTable.getModel().getValueAt(selected_row, 0) + "";
	
		selected_Name = usersTable.getModel().getValueAt(selected_row, 1) + "";
		selected_UserName = usersTable.getModel().getValueAt(selected_row, 2) + "";
		selected_utye = usersTable.getModel().getValueAt(selected_row, 3) + "";
		selected_status = usersTable.getModel().getValueAt(selected_row, 5) + "";
		// selected_pass = usersTable.getModel().getValueAt(selected_row, 6) + "";
		selected_unit = usersTable.getModel().getValueAt(selected_row, 6) + "";
		selected_depart = usersTable.getModel().getValueAt(selected_row, 7) + "";
		System.out.print(selected_status);
		textUsersTab_name.setText(selected_Name);
		textUsersTab_username.setText(selected_UserName);
		text_depart.setText(selected_depart);
		comboBox.setSelectedItem(selected_unit);
		combo_status.setSelectedItem(selected_status);
		combo_utype.setSelectedItem(selected_utye);
		textUsersTab_password.setText("");
//        comboBox_unit.setSelectedItem(selected_Unit);
	}// GEN-LAST:event_usersTableMouseClicked

	private void btnusersTab_AddNewActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_AddNewActionPerformed
		String user_name = "", user_username = "", user_password = "", user_utype = "", unit = "", depart = "";
		int status;
		user_name = textUsersTab_name.getText() + "";
		user_username = textUsersTab_username.getText() + "";
		user_password = textUsersTab_password.getText() + "";
		depart = text_depart.getText() + "";
		if (user_name.equalsIgnoreCase("")) {
			JOptionPane.showMessageDialog(this, "Enter Name!", "MDI Messenger", JOptionPane.INFORMATION_MESSAGE);
			textUsersTab_name.requestFocus();
			return;
		}
		if (user_username.equalsIgnoreCase("")) {
			JOptionPane.showMessageDialog(this, "Enter Username!", "MDI Messenger", JOptionPane.INFORMATION_MESSAGE);
			textUsersTab_username.requestFocus();
			return;
		}
		if (user_password.equalsIgnoreCase("")) {
			JOptionPane.showMessageDialog(this, "Enter Password!", "MDI Messenger", JOptionPane.INFORMATION_MESSAGE);
			textUsersTab_password.requestFocus();
			return;
		}
		if (depart.equalsIgnoreCase("")) {
			JOptionPane.showMessageDialog(this, "Enter Department Name!", "MDI Messenger",
					JOptionPane.INFORMATION_MESSAGE);
			text_depart.requestFocus();
			return;
		}
		int selectedIndex = combo_utype.getSelectedIndex();
		if (selectedIndex == 0) {
			user_utype = "normal";
		} else {
			user_utype = "admin";
		}

		unit = comboBox.getSelectedItem().toString();

		String[] userdata = new String[8];
		userdata[0] = user_name;
		userdata[1] = user_username;
		userdata[2] = user_password;
		userdata[3] = "";
		userdata[4] = "";
		userdata[5] = user_utype;
		userdata[6] = unit;
		userdata[7] = depart;

		int addNewUser = db.addNewUser(userdata);
		if (addNewUser > 0) {
			JOptionPane.showMessageDialog(this, "User successfully created!", "MDI Messenger",
					JOptionPane.INFORMATION_MESSAGE);
			loadMessagesTable();
			refresh();

		} else {
			JOptionPane.showMessageDialog(this, "Unable to create user", "MDI Messenger", JOptionPane.ERROR_MESSAGE);
		}
	}// GEN-LAST:event_btnusersTab_AddNewActionPerformed

	private void btnusersTab_DeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_DeleteActionPerformed
		int selectedRow = usersTable.getSelectedRow();
		if (selectedRow < 0) {
			JOptionPane.showMessageDialog(this, "Select user to delete", "MDI Messenger", JOptionPane.PLAIN_MESSAGE);
			return;
		}
		Object[] options = { "Delete User", "Cancel" };
		int n = JOptionPane.showOptionDialog(this, "About to delete user", "MDI Messenger",
				JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
		switch (n) {
		case 0: // exit
			selec_UID = usersTable.getModel().getValueAt(selectedRow, 0).toString();
			System.out.print(selec_UID);
			int deleteUser = db.deleteUser(selec_UID);
			if (deleteUser != 0) {
				JOptionPane.showMessageDialog(this, "User deleted!", "Success", JOptionPane.PLAIN_MESSAGE);
				loadMessagesTable();
				refresh();
			} else {
				JOptionPane.showMessageDialog(this, "Unable to update data", "Error", JOptionPane.ERROR_MESSAGE);
			}
			break;
		case 1:
			break;
		}
	}// GEN-LAST:event_btnusersTab_DeleteActionPerformed

	String selec_UID = "", selec_UserName = "", selected_Name = "", selected_pass = "";

	private void btnusersTab_UpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_UpdateActionPerformed
		int selectedRow = usersTable.getSelectedRow();
		if (selectedRow <= 0) {
			JOptionPane.showMessageDialog(this, "Select user to chnage password", "MDI Messenger",
					JOptionPane.PLAIN_MESSAGE);
			return;
		}
		selec_UID = usersTable.getModel().getValueAt(selectedRow, 0) + "";
		selected_Name = textUsersTab_name.getText() + "";
		selec_UserName = textUsersTab_username.getText() + "";
		selected_pass = textUsersTab_password.getText() + "";
		//System.out.print(selec_UID + selected_Name + selec_UserName + selected_pass);
		if ((!(selected_pass.length() > 3))) {
			JOptionPane.showMessageDialog(this, "New Password must be of atleast four characters",
					"Invalid new password!", JOptionPane.ERROR_MESSAGE);
			textUsersTab_password.requestFocus();
			return;
		}
		if (!selected_pass.isEmpty()) {

			Object[] options = { "Update", "Cancel" };
			int n = JOptionPane.showOptionDialog(this,
					"User: " + selected_Name + " with username \"" + selec_UserName + "\" will be updated!", "Modify",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
			if (n == 0) {
             //   System.out.println("Update password pre");
				int updatePassword = db.updatePassword(selec_UID, selected_pass);
				if (updatePassword > 0) {
					JOptionPane.showMessageDialog(this, "Password changed!", "MDI Messenger",
							JOptionPane.INFORMATION_MESSAGE);
					loadMessagesTable();
				}
			}
		} else {
			JOptionPane.showMessageDialog(this, "Enter password to change!", "MDI Messenger",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}// GEN-LAST:event_btnusersTab_UpdateActionPerformed

	private void showDialogAfterLoadingTask() {
		if (executeUpdate) {
			JOptionPane.showMessageDialog(this, "Information updated!", "Success", JOptionPane.PLAIN_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(this, "Unable to update data", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void btnusersTab_ClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_ClearActionPerformed
		textUsersTab_name.setText("");
		textUsersTab_password.setText("");
		textUsersTab_username.setText("");
//        comboBox_unit.setSelectedIndex(0);
	}// GEN-LAST:event_btnusersTab_ClearActionPerformed

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new UserAccountsAdmin().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton btnusersTab_AddNew;
	private javax.swing.JButton btnusersTab_Clear;
	private javax.swing.JButton btnusersTab_Delete;
	private javax.swing.JButton btnusersTab_Update;
	private javax.swing.JComboBox combo_utype;
	private javax.swing.JComboBox combo_status;
	private javax.swing.JComboBox comboBox;
	private javax.swing.JLabel jLabel2;
	private javax.swing.JLabel jLabel7;
	private javax.swing.JLabel jLabel8;
	private javax.swing.JLabel jLabel9;
	private javax.swing.JPanel jPanel1;
	private javax.swing.JPanel jPanel4;
	private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JPanel mainPanel;
	private javax.swing.JTextField textUsersTab_name;
	private javax.swing.JTextField textUsersTab_password;
	private javax.swing.JTextField textUsersTab_username;
	private javax.swing.JTable usersTable;
	private JTextField text_depart;
}
