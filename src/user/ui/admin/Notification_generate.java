package user.ui.admin;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.toedter.calendar.JDateChooser;

import Db.DBConnectionAdmin;

import javax.swing.JButton;
import java.beans.PropertyChangeListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.beans.PropertyChangeEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.InputMethodListener;
import java.awt.event.InputMethodEvent;

public class Notification_generate {

	public JFrame frmAnnouncement;
	public JTextField msg_text;
	private static Date from_date;
	private static Date to_date;
	private static String msg;
	JDateChooser date_from;
	JDateChooser date_to;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Notification_generate window = new Notification_generate();
					window.frmAnnouncement.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void notif() {
		String msg = msg_text.getText();
		// System.out.print(to_date));

		Date from_date = date_from.getDate();

		Date to_date = date_to.getDate();
		if (msg.equals("")) {
			JOptionPane.showMessageDialog(null, "please enter a message");
		} else if (from_date.before(new Date()) && (from_date.equals(new Date()))) {
			JOptionPane.showMessageDialog(null, "From Date Is Invalid");
		} else {
			SimpleDateFormat dt1 = new SimpleDateFormat("yyyy/MM/dd");
			DBConnectionAdmin d = new DBConnectionAdmin();
			d.updateNotification(msg, dt1.format(from_date).toString(), dt1.format(to_date).toString());
//     d.details(msg,dt1.format(from_date).toString(),dt1.format(to_date).toString());
			frmAnnouncement.dispose();

			JOptionPane.showMessageDialog(null, "Notification  Saved Successfully");

		}
	}

	/**
	 * Create the application.
	 */
	public Notification_generate() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmAnnouncement = new JFrame();
		frmAnnouncement.setTitle("Announcement");
		frmAnnouncement.setResizable(false);
		frmAnnouncement.setBounds(100, 100, 517, 189);
		frmAnnouncement.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmAnnouncement.getContentPane().setLayout(null);

		msg_text = new JTextField();
		msg_text.setBounds(97, 13, 234, 90);
		frmAnnouncement.getContentPane().add(msg_text);
		msg_text.setColumns(10);

		JLabel lbl_msg = new JLabel("Message :-");
		lbl_msg.setBounds(12, 17, 83, 15);
		frmAnnouncement.getContentPane().add(lbl_msg);

		JButton btnNewButton = new JButton("Send");

		btnNewButton.setBounds(97, 115, 83, 25);
		frmAnnouncement.getContentPane().add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Cancel");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmAnnouncement.dispose();
			}
		});
		btnNewButton_1.setBounds(244, 115, 83, 25);
		frmAnnouncement.getContentPane().add(btnNewButton_1);

		date_from = new JDateChooser(new Date());

		date_from.setDateFormatString("yyyy/MM/dd");

		date_from.setBounds(369, 33, 118, 19);
		frmAnnouncement.getContentPane().add(date_from);
		date_to = new JDateChooser(new Date());
		date_to.setDateFormatString("yyyy/MM/dd");
		date_to.setBounds(369, 80, 118, 19);
		frmAnnouncement.getContentPane().add(date_to);

		JLabel lblFrom = new JLabel("From :-");
		lblFrom.setBounds(371, 13, 70, 15);
		frmAnnouncement.getContentPane().add(lblFrom);

		JLabel lblTo = new JLabel("To :-");
		lblTo.setBounds(368, 64, 46, 15);
		frmAnnouncement.getContentPane().add(lblTo);

		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				notif();

			}

		});

	}
}
