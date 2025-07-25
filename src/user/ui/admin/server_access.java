package user.ui.admin;

import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JFrame;

import Db.DBConnectionAdmin;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionListener;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Cursor;
import javax.swing.border.MatteBorder;
import java.awt.Color;
import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class server_access {
	private DBConnectionAdmin db;
	public JFrame frame;
	JComboBox comboBox_1;
	JList list_1;
	private String[][] SERVERS;
	private String[][] USERS;
	public String[] server_names;
	public String name;
	public String[] s_name;

	public String[] server_ip;
	DefaultComboBoxModel model;
	DefaultComboBoxModel model1;
	DefaultListModel model2 = new DefaultListModel();
	public String[][] ex;

	/**
	 * Launch the application.
	 */
	public server_access() {
		loadServers();
		initialize();

	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					server_access window = new server_access();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void loadServers() {
		db = new DBConnectionAdmin();
		SERVERS = db.getServers();
		server_names = new String[SERVERS.length];
		server_ip = new String[SERVERS.length];
		for (int i = 0; i < SERVERS.length; i++) {
			server_names[i] = SERVERS[i][1];
			server_ip[i] = SERVERS[i][2];
			System.out.print(server_ip[i]);
		}
		model = new DefaultComboBoxModel(server_names);
	}

	String searchKey = "";
	private JTable table;

	private void loadUsers() {
		searchKey = "";

		USERS = db.searchUsers(searchKey);

		String[] user_names = new String[USERS.length];

		for (int i = 0; i < USERS.length; i++) {
			user_names[i] = USERS[i][1] + "-" + USERS[i][2];
		}

		model1 = new DefaultComboBoxModel(user_names);

//         for (int i = 0; i < ex.length; i++) { //this equals to the row in our matrix.
//             for (int j = 0; j < ex[i].length; j++) { //this equals to the column in each row.
//                System.out.print(ex[i][j] + " ");
//             }
//             System.out.println(); //change line on console as row comes to end in the matrix.
//          }

	}

	public Object[][] retrieve() {
		db = new DBConnectionAdmin();

		ex = db.retrieveAll();
		DefaultTableModel model = (DefaultTableModel) table.getModel();

		for (String[] row : ex) {
			model.addRow(row);
		}
		return ex;
	}

	public void remove() {
		try {
			String name = table.getModel().getValueAt(table.getSelectedRow(), 0).toString();

			String s_name = table.getModel().getValueAt(table.getSelectedRow(), 1).toString();
			System.out.print(name);
			System.out.print(s_name);
			db.delete(name, s_name);

			table.setModel(new DefaultTableModel(retrieve(),

					new String[] { "name", "server_name" }));
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "select the Deleted User");
		}
	}

	public void perform() {
		try {
			name = comboBox_1.getSelectedItem().toString();

			Object[] server_name = list_1.getSelectedValuesList().toArray();
//			String ip=db.get(r);

//			
			if (comboBox_1.getSelectedItem().toString().equals("Select User-")) {
				JOptionPane.showMessageDialog(null, "Plesase Select the User");
			} else if (list_1.getSelectedValuesList().isEmpty()) {
				JOptionPane.showMessageDialog(null, "Plesase Seleeect the User");
			} else {
				db.update(name, server_name);

			}
			list_1.clearSelection();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Plesase Select the Server and User");
		}

		table.setModel(new DefaultTableModel(retrieve(),

				new String[] { "name", "server_name" }));
	}

	/**
	 * Create the application.
	 */

	/**
	 * Initialize the contents of the frame.
	 */
	public void initialize() {

		frame = new JFrame();
		frame.setBounds(100, 100, 574, 456);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		loadServers();
		loadUsers();
		comboBox_1 = new JComboBox();
		comboBox_1.setRequestFocusEnabled(false);
		comboBox_1.setVerifyInputWhenFocusTarget(false);
		comboBox_1.setModel(model1);
		comboBox_1.setBounds(25, 38, 145, 24);
		frame.getContentPane().add(comboBox_1);
		JButton Add = new JButton("add");
		Add.setBounds(22, 345, 137, 25);
		frame.getContentPane().add(Add);
		JScrollPane listScroller = new JScrollPane();
		for (int i = 0; i < server_names.length; i++) {
			model2.addElement(server_names[i]);

		}
		JButton btnNewButton = new JButton("remove");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				remove();
			}
		});
		btnNewButton.setBounds(22, 382, 137, 25);
		frame.getContentPane().add(btnNewButton);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		scrollPane.setBounds(218, 42, 332, 365);
		frame.getContentPane().add(scrollPane);

		table = new JTable();
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setAutoCreateRowSorter(true);

		table.setModel(new DefaultTableModel(retrieve(),

				new String[] { "name", "server_name" }));

		scrollPane.setViewportView(table);

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(12, 101, 158, 232);
		frame.getContentPane().add(scrollPane_1);
		list_1 = new JList(model2);
		scrollPane_1.setViewportView(list_1);
		list_1.setDragEnabled(true);

		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "Users", TitledBorder.LEFT, TitledBorder.TOP, null, null));
		panel.setBounds(12, 12, 181, 61);
		frame.getContentPane().add(panel);

		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Servers", TitledBorder.LEFT, TitledBorder.TOP, null, null));
		panel_1.setBounds(0, 74, 190, 269);
		frame.getContentPane().add(panel_1);

		JPanel panel_2 = new JPanel();
		panel_2.setBorder(
				new TitledBorder(null, "Server Access List", TitledBorder.LEFT, TitledBorder.TOP, null, null));
		panel_2.setBounds(199, 22, 363, 397);
		frame.getContentPane().add(panel_2);

		Add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				perform();

			}

		});

	}
}