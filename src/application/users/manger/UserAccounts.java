/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package application.users.manger;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author Amit
 */
public class UserAccounts extends javax.swing.JFrame {

	Object ObjectArray_Users[][];
	String ACCESS_RIGHTS[] = new String[10];
	String selected_UID = "";
	String LoadCase = "";
	boolean executeUpdate = false;

	/**
	 * Creates new form UserAccounts
	 */
	public UserAccounts() {
		initComponents();
		setLayoutAndIcon();
	}

	public JPanel getMainPanel() {
		return mainPanel;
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
		comboBox_unit = new javax.swing.JComboBox();
		jLabel1 = new javax.swing.JLabel();
		jLabel2 = new javax.swing.JLabel();
		text_userID = new javax.swing.JTextField();
		btnusersTab_AddNew = new javax.swing.JButton();
		btnusersTab_Delete = new javax.swing.JButton();
		btnusersTab_Update = new javax.swing.JButton();
		btnusersTab_Clear = new javax.swing.JButton();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

		mainPanel.setOpaque(false);
		mainPanel.setPreferredSize(new java.awt.Dimension(815, 596));

		usersTable.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		usersTable
				.setModel(new javax.swing.table.DefaultTableModel(
						new Object[][] { { null, null, null, null }, { null, null, null, null },
								{ null, null, null, null }, { null, null, null, null } },
						new String[] { "User Id", "Name", "Username", "Account Type" }) {
					Class[] types = new Class[] { java.lang.Integer.class, java.lang.String.class,
							java.lang.String.class, java.lang.String.class };
					boolean[] canEdit = new boolean[] { false, false, false, false };

					public Class getColumnClass(int columnIndex) {
						return types[columnIndex];
					}

					public boolean isCellEditable(int rowIndex, int columnIndex) {
						return canEdit[columnIndex];
					}
				});
		usersTable.setToolTipText("Select an entry to perform an action");
		usersTable.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				usersTableMouseClicked(evt);
			}
		});
		jScrollPane1.setViewportView(usersTable);

		jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

		jLabel7.setText("Name");

		jLabel8.setText("Username");

		jLabel9.setText("Password");

		comboBox_unit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Unit 1", "Unit 2", "Unit 3" }));

		jLabel1.setText("Unit");

		jLabel2.setText("User Id");

		text_userID.setEditable(false);

		javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
		jPanel4.setLayout(jPanel4Layout);
		jPanel4Layout.setHorizontalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel4Layout.createSequentialGroup().addContainerGap().addGroup(jPanel4Layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jLabel9)
						.addGroup(jPanel4Layout.createSequentialGroup()
								.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
										.addComponent(jLabel8).addComponent(jLabel7).addComponent(jLabel2))
								.addGap(32, 32, 32)
								.addGroup(jPanel4Layout
										.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
										.addComponent(textUsersTab_username, javax.swing.GroupLayout.Alignment.LEADING)
										.addComponent(textUsersTab_name, javax.swing.GroupLayout.Alignment.LEADING)
										.addComponent(textUsersTab_password).addComponent(text_userID,
												javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE))
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58,
										Short.MAX_VALUE)
								.addComponent(jLabel1).addGap(18, 18, 18).addComponent(comboBox_unit,
										javax.swing.GroupLayout.PREFERRED_SIZE, 218,
										javax.swing.GroupLayout.PREFERRED_SIZE)))
						.addContainerGap()));
		jPanel4Layout.setVerticalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel4Layout.createSequentialGroup().addContainerGap()
						.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel1)
								.addComponent(comboBox_unit, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(jLabel2)
								.addComponent(text_userID, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
				.addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
						.addContainerGap(44, Short.MAX_VALUE)
						.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel7).addComponent(textUsersTab_name,
										javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(textUsersTab_username, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(jLabel8))
						.addGap(14, 14, 14)
						.addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(jLabel9).addComponent(textUsersTab_password,
										javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addContainerGap()));

		btnusersTab_AddNew.setText("Add New");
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

		btnusersTab_Update.setText("Update");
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

		javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
		mainPanel.setLayout(mainPanelLayout);
		mainPanelLayout.setHorizontalGroup(mainPanelLayout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 815, Short.MAX_VALUE)
				.addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
						.addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(btnusersTab_AddNew, javax.swing.GroupLayout.Alignment.TRAILING,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										Short.MAX_VALUE)
								.addComponent(btnusersTab_Delete, javax.swing.GroupLayout.Alignment.TRAILING,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										Short.MAX_VALUE)
								.addComponent(btnusersTab_Update, javax.swing.GroupLayout.Alignment.TRAILING,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										Short.MAX_VALUE)
								.addComponent(btnusersTab_Clear, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
						.addContainerGap()));
		mainPanelLayout.setVerticalGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(mainPanelLayout.createSequentialGroup()
						.addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 467, Short.MAX_VALUE)
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
						.addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
								.addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addGroup(mainPanelLayout.createSequentialGroup().addComponent(btnusersTab_AddNew)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(btnusersTab_Delete)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(btnusersTab_Update)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(btnusersTab_Clear).addGap(9, 9, 9)))
						.addGap(0, 0, 0)));

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(
				layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(mainPanel,
						javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 615, Short.MAX_VALUE));

		pack();
	}// </editor-fold>//GEN-END:initComponents

	private void usersTableMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_usersTableMouseClicked
		String selected_UserName = "", selected_Name = "", selected_Unit;
		int selected_row = usersTable.getSelectedRow();

		selected_UID = usersTable.getModel().getValueAt(selected_row, 0).toString();
		selected_Name = usersTable.getModel().getValueAt(selected_row, 1).toString();
		selected_UserName = usersTable.getModel().getValueAt(selected_row, 2).toString();
		selected_Unit = usersTable.getModel().getValueAt(selected_row, 4).toString();
		// Perfform action here when a row is selcted
		text_userID.setText(selected_UID);
		textUsersTab_name.setText(selected_Name);
		textUsersTab_username.setText(selected_UserName);
		comboBox_unit.setSelectedItem(selected_Unit);
	}// GEN-LAST:event_usersTableMouseClicked

	private void btnusersTab_AddNewActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_AddNewActionPerformed
	}// GEN-LAST:event_btnusersTab_AddNewActionPerformed

	private void btnusersTab_DeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_DeleteActionPerformed

		String selec_UID = "", selec_UserName = "", selected_Name;
		selec_UID = text_userID.getText().toString();
		selec_UserName = textUsersTab_username.getText().toString();
		selected_Name = textUsersTab_name.getText().toString();
		if (!selec_UID.isEmpty() && !selec_UserName.isEmpty()) {

			Object[] options = { "Delete Now", "Cancel" };
			int n = JOptionPane.showOptionDialog(this,
					"User: " + selected_Name + " with username \"" + selec_UserName + "\" will be deleted!", "Delete?",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
			if (n == 0) {
			}
		} else {
			JOptionPane.showMessageDialog(this, "Select an entry from table to delete", "Select a row",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}// GEN-LAST:event_btnusersTab_DeleteActionPerformed

	String selec_UID = "", selec_UserName = "", selected_Name = "", selected_pass = "";

	private void btnusersTab_UpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnusersTab_UpdateActionPerformed
		int selectedRow = usersTable.getSelectedRow();
		selec_UID = usersTable.getModel().getValueAt(selectedRow, 0).toString();
		selected_Name = textUsersTab_name.getText().toString();
		selec_UserName = textUsersTab_username.getText().toString();
		selected_pass = textUsersTab_password.getText().toString();

		if (!selec_UserName.isEmpty() && !selec_UserName.isEmpty() && !selected_pass.isEmpty()) {

			Object[] options = { "Update", "Cancel" };
			int n = JOptionPane.showOptionDialog(this,
					"User: " + selected_Name + " with username \"" + selec_UserName + "\" will be updated!", "Modify",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
			if (n == 0) {
			}
		} else {
			JOptionPane.showMessageDialog(this, "Select an entry from table to update", "Select a row",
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
		comboBox_unit.setSelectedIndex(0);
	}// GEN-LAST:event_btnusersTab_ClearActionPerformed

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new UserAccounts().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton btnusersTab_AddNew;
	private javax.swing.JButton btnusersTab_Clear;
	private javax.swing.JButton btnusersTab_Delete;
	private javax.swing.JButton btnusersTab_Update;
	private javax.swing.JComboBox comboBox_unit;
	private javax.swing.JLabel jLabel1;
	private javax.swing.JLabel jLabel2;
	private javax.swing.JLabel jLabel7;
	private javax.swing.JLabel jLabel8;
	private javax.swing.JLabel jLabel9;
	private javax.swing.JPanel jPanel4;
	private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JPanel mainPanel;
	private javax.swing.JTextField textUsersTab_name;
	private javax.swing.JTextField textUsersTab_password;
	private javax.swing.JTextField textUsersTab_username;
	private javax.swing.JTextField text_userID;
	private javax.swing.JTable usersTable;
	// End of variables declaration//GEN-END:variables
}
