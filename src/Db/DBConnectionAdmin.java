package Db;

import convertors.DateConvertor;
import mdimessenger.ServerIpConfig;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

//this class handles all database connections
public class DBConnectionAdmin {

	Connection connect = null;
	Statement statement = null;
	ResultSet rs = null;
	// Database configuration
	String DB_HOST = new ServerIpConfig().getServerIP();
	String DB_PORT_NUMBER = "";
	String DB_NAME = "intranetemail";
	String DB_USER_NAME = "intranetemail";
	String DB_PASSWORD = "intranetemail";

	/**
	 * Creates a new instance of ConnectToDB
	 */
	// initialize the variables in this constructor
	public DBConnectionAdmin() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// System.out.println("Where is your MySQL JDBC Driver?");
			return;
		}

		// System.out.println("MySQL JDBC Driver Registered!");

	}

	// to get connection
	public Connection getConnection() {
		Connection connection = null;

		try {
			connection = DriverManager.getConnection(
					"jdbc:mysql://" + DB_HOST + DB_PORT_NUMBER + "/" + DB_NAME + "?zeroDateTimeBehavior=convertToNull",
					DB_USER_NAME, DB_PASSWORD);
			statement = connection.createStatement();
		} catch (SQLException e) {
			System.out.println("Connection Failed! Check output console");
			e.printStackTrace();

		}

		if (connection != null) {
			connect = connection;
			// System.out.println("You made it, take control your database now!");
		} else {
			System.out.println("Failed to make connection!");
		}
		return connect;
	}

	// method to update database; use this for all insert, update statements
	public void UpDateLastLoginDate(String query) {
		try {
			statement.executeUpdate(query);
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
	}

	// method to update database; use this for all insert, update statements
	public void UpDate(String query) {
		try {
			statement.executeUpdate(query);
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
	}

	// method to retrieve records from db;use this for all select statements
	public ResultSet retrieve(String query) {
		try {
			rs = statement.executeQuery(query);
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
		return rs;
	}

	/*
	 * used to authenticate users returns user type as string
	 */
	public String auth_user(String uname, String pass) {
		String logged_user_id;
		String utype;
		// String sql = "select utype from users where uname=\"" + uname + "\" AND
		// pass=\"" + pass + "\";";
		String sql1 = "select id, utype from users_master where uname=? AND upass=? AND utype='admin';";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql1);
			pstmt.setString(1, uname);
			pstmt.setString(2, pass);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			// rs = statement.executeQuery(sql);
			while (rs.next()) {
				logged_user_id = rs.getString(1);
				utype = rs.getString(2);
				if (!utype.isEmpty()) {
					java.util.Date dt = new java.util.Date();
					Calendar cc = Calendar.getInstance();
					dt = cc.getTime();
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
					String sdate = sdf.format(dt);
					// System.out.println(sdate);

					String updateLdate = "UPDATE users_master SET last_login=\"" + sdate + "\" WHERE " + "uname=\""
							+ uname + "\" AND upass=\"" + pass + "\";";
					UpDateLastLoginDate(updateLdate);

				}
				return logged_user_id;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return "";
	}

	// To get column names and table name
	public void writeMetaData(ResultSet resultSet) throws SQLException {
//        System.out.println("The columns in the table are: ");

//        System.out.println("Table: " + resultSet.getMetaData().getTableName(1));
		for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
//            System.out.println("Column " + i + " " + resultSet.getMetaData().getColumnName(i));
		}

	}

	// to get values from database
	public void writeResultSet(ResultSet resultSet) throws SQLException {
		// ResultSet is initially before the first data set
		while (resultSet.next()) {
			// It is possible to get the columns via name
			// also possible to get the columns via the column number
			// which starts at 1
			// e.g. resultSet.getSTring(2);
			String col11 = resultSet.getString(2);
			int id = resultSet.getInt(1);
//            System.out.print("Id: " + id);
//            System.out.println(": " + col11);
		}
	}

	// Close the database connection
	public void closeConnection() {
		try {
			statement.close();
			connect.close();
		} catch (SQLException error) {
			JOptionPane.showMessageDialog(null, error.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
	}

	/*
	 * Use this to perform all insert statements
	 */
	public int executeUpdate_preparedStmt(PreparedStatement preparedStatement) {
		try {
			int executeUpdate = preparedStatement.executeUpdate();
			return executeUpdate;
		} catch (SQLException ex) {
			Logger.getLogger(DBConnectionAdmin.class.getName()).log(Level.SEVERE, null, ex);
		}
		return 0;
	}

	public int executeUpdatePreparedStmt(PreparedStatement preparedStatement) {
		int last_inserted_id = 0;
		try {
			int executeUpdate = preparedStatement.executeUpdate();
			ResultSet rs = preparedStatement.getGeneratedKeys();
			if (rs.next()) {
				last_inserted_id = rs.getInt(1);
			}
		} catch (SQLException ex) {
			Logger.getLogger(DBConnectionAdmin.class.getName()).log(Level.SEVERE, null, ex);
		}
		return last_inserted_id;
	}

	/**
	 * get user details by user_id
	 *
	 * @return String array of user details
	 */
	public String[] getUserDetails(String LOGGED_USER_ID) {
		String sql = "select `name`, `uname`, `upass`, `email`, `mobile`, `utype`, `last_login`,`fkey_id`,`notifications` from users_master where id=?;";
		String[] user_details = new String[10];
		user_details[0] = LOGGED_USER_ID;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				user_details[1] = rs.getString(1);
				user_details[2] = rs.getString(2);
				user_details[3] = rs.getString(3);
				user_details[4] = rs.getString(4);
				user_details[5] = rs.getString(5);
				user_details[6] = rs.getString(6);
				if (rs.getString(7) != null) {
					user_details[7] = DateConvertor.stringToIndianDate(rs.getString(7));
				} else {
					user_details[7] = "Never";
				}
				user_details[8] = rs.getString(8);
				user_details[9] = rs.getString(9);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return user_details;
	}

	/**
	 * Search users by name or username
	 *
	 * @param keyword
	 * @return
	 */
	public String[][] searchUsers(String keyword) {
		String sql = "SELECT count(*) as total_users FROM users_master where (name LIKE '%" + keyword
				+ "%' OR uname LIKE '%" + keyword + "%') AND `active`=1;";
		int total_users = 0;
		System.out.println(sql);

		try {
			getConnection();
			PreparedStatement pstmt1 = connect.prepareStatement(sql);
			rs = pstmt1.executeQuery();
			while (rs.next()) {
				total_users = Integer.parseInt(rs.getString(1));
			}
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
//        System.out.println(total_users);
		sql = "select `id`, `name`, `uname` from users_master where (name LIKE '%" + keyword + "%' OR uname LIKE '%"
				+ keyword + "%') AND `active`=1 ORDER BY `name`;";
		System.out.println(sql);
		String[][] users = new String[total_users + 1][3];
		int rowCount = 1;
		try {
			PreparedStatement pstmt = connect.prepareStatement(sql);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			users[0][0] = "Select User";
			users[0][1] = "Select User";
			users[0][2] = "";
			while (rs.next()) {
				users[rowCount][0] = rs.getString(1);
				users[rowCount][1] = rs.getString(2);
				users[rowCount][2] = rs.getString(3);
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}

		return users;
	}

	/**
	 * get all user for user management
	 *
	 * @return
	 */
    public String[][] getUsers() {
        String sql = "SELECT count(*) as total_users FROM users_master;";
        String total_users = "";
//        System.out.println(sql);
        try {
        	getConnection();
            PreparedStatement pstmt1 = connect.prepareStatement(sql);
            rs = pstmt1.executeQuery();
            while (rs.next()) {
                total_users = rs.getString(1);
            }
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
//        System.out.println(total_users);
        sql = "select `id`, `name`, `uname`, `utype`, `last_login`, `active`, `unit`,`department` from users_master ORDER BY name;";
        String[][] users = new String[Integer.parseInt(total_users)][8];
        int rowCount = 0;
        try {
            PreparedStatement pstmt = connect.prepareStatement(sql);
            //System.out.println(pstmt);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                users[rowCount][0] = rs.getString(1);
                users[rowCount][1] = rs.getString(2);
                users[rowCount][2] = rs.getString(3);
                if ((rs.getString(4) + "").equalsIgnoreCase("admin")) {
                    users[rowCount][3] = "Admin User";
                } else {
                    users[rowCount][3] = "Standard User";
                }
                users[rowCount][4] = rs.getString(5);
                if ((rs.getString(6) + "").equalsIgnoreCase("1")) {
                    users[rowCount][5] = "Active";
                } else {
                    users[rowCount][5] = "Inactive";
                }
                users[rowCount][6] = rs.getString(7);
                users[rowCount][7] = rs.getString(8);
                rowCount++;
           
            }
            closeConnection();
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
        return users;
    }

	/**
	 * get server names, unique server names
	 *
	 * @return
	 */
	public String[][] getServers() {

		String sql = "SELECT count(*) as total_servers FROM `server_master`;";
		String total_servers = "";
		getConnection();
		try {
			PreparedStatement pstmt1 = connect.prepareStatement(sql);
			rs = pstmt1.executeQuery();
			while (rs.next()) {
				total_servers = rs.getString(1);
			}
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
		sql = "select * from server_master ORDER BY `name`;";
		String[][] server_details = new String[Integer.parseInt(total_servers)][3];
		int rowCount = 0;
		try {
			PreparedStatement pstmt = connect.prepareStatement(sql);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				server_details[rowCount][0] = rs.getString(1);
				server_details[rowCount][1] = rs.getString(2);
				server_details[rowCount][2] = rs.getString(3);
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}

		finally {
			closeConnection();
		}
		return server_details;
	}

	public String getTotalMessages(String LOGGED_USER_ID) {
//        String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`=?;";
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0;";
		String total_messages = "";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
//            pstmt.setString(1, LOGGED_USER_ID);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalMessagesNew(String LOGGED_USER_ID, int LOAD_MESSAGE_ID) {
		String search = "";
		System.out.println("LOAD_MESSAGE_ID" + LOAD_MESSAGE_ID);
		if (LOAD_MESSAGE_ID == 0) {
			search = "and sent_at > now() - INTERVAL 7 day";
		} else if (LOAD_MESSAGE_ID == 1) {
			search = "and sent_at > now() - INTERVAL 15 day";
		} else if (LOAD_MESSAGE_ID == 2) {
			search = "and sent_at > now() - INTERVAL 30 day";
		} else if (LOAD_MESSAGE_ID == 3) {
			search = "and sent_at >now() - INTERVAL 182 day";
		} else if (LOAD_MESSAGE_ID == 4) {
			search = "and sent_at >now() - INTERVAL 366 day";
		} else if (LOAD_MESSAGE_ID == 5) {
			search = "";
		}
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`='"
				+ LOGGED_USER_ID + "'  " + search + "  ;";
//      String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`='"+LOGGED_USER_ID+"' AND `seen_status`='"+STATUS_ID+"' AND `sent_at`='2021-06-14 12:19:27';";
		System.out.println(sql + "");
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
//          pstmt.setString(1, LOGGED_USER_ID);
//          pstmt.setInt(2, STATUS_ID);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalMessages2(String LOGGED_USER_ID) {
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`=?;";
//        String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0;";
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalMessages(String LOGGED_USER_ID, int STATUS_ID) {
//        String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`=?;";
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `status_id`=?;";
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
//            pstmt.setInt(1, STATUS_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
//            System.out.println("" + total_messages);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalMessages(String LOGGED_USER_ID, int STATUS_ID, int LOAD_MESSAGE_ID) {
		String search = "";
//      String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `target_user_id`=?;";
		if (LOAD_MESSAGE_ID == 0) {
			search = "and sent_at > now() - INTERVAL 7 day";
		} else if (LOAD_MESSAGE_ID == 1) {
			search = "and sent_at > now() - INTERVAL 15 day";
		} else if (LOAD_MESSAGE_ID == 2) {
			search = "and sent_at > now() - INTERVAL 30 day";
		} else if (LOAD_MESSAGE_ID == 3) {
			search = "and sent_at >now() - INTERVAL 182 day";
		} else if (LOAD_MESSAGE_ID == 4) {
			search = "and sent_at >now() - INTERVAL 366 day";
		} else if (LOAD_MESSAGE_ID == 5) {
			search = "";
		}
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `status_id`='" + STATUS_ID
				+ "' " + search + " ;";
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
//          pstmt.setInt(1, STATUS_ID);
//          System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
//          System.out.println("" + total_messages);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalDeletedMessages(String LOGGED_USER_ID) {
//        String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=1 AND `target_user_id`=?;";
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=1;";
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
//            pstmt.setString(1, LOGGED_USER_ID);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return total_messages;
	}

	public String getTotalSentMessages(String LOGGED_USER_ID) {
//        String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `source_user_id`=?;";
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `source_user_id`=?;";
		String total_messages = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				total_messages = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}

		return total_messages;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, String search) {
		String sql = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}

		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND m.`deleted`=1 ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`message_subject`LIKE ?  ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");

//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, String search, String searchsubject) {
		String sql = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}

		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND m.`deleted`=1 ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`message_subject`LIKE ?  ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setString(2, "%" + searchsubject + "%");
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, String search, int Load_Message_ID,
			String searchsubject) {
		String sql = "", searchsend = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}
		if (Load_Message_ID == 0) {
			searchsend = "sent_at > now() - INTERVAL 7 day";
		} else if (Load_Message_ID == 1) {
			searchsend = "sent_at > now() - INTERVAL 15 day";
		} else if (Load_Message_ID == 2) {
			searchsend = "sent_at > now() - INTERVAL 30 day";
		} else if (Load_Message_ID == 3) {
			searchsend = "sent_at >now() - INTERVAL 182 day";
		} else if (Load_Message_ID == 4) {
			searchsend = "sent_at >now() - INTERVAL 366 day";
		} else if (Load_Message_ID == 5) {
			searchsend = "";
		}
		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND m.`deleted`=1 ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`message_subject`LIKE ?  AND " + searchsend
					+ " ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setString(2, "%" + searchsubject + "%");
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}

		return ALL_MESSAGES;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, boolean mymessagesOnly, String search,
			int Load_Message_ID, String searchsubject) {
		String sql = "", searchsend = "";
		int totalMessages = Integer.parseInt(getTotalMessagesNew(LOGGED_USER_ID, Load_Message_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}
		if (Load_Message_ID == 0) {
			searchsend = "sent_at > now() - INTERVAL 7 day";
		} else if (Load_Message_ID == 1) {
			searchsend = "sent_at > now() - INTERVAL 15 day";
		} else if (Load_Message_ID == 2) {
			searchsend = "sent_at > now() - INTERVAL 30 day";
		} else if (Load_Message_ID == 3) {
			searchsend = "sent_at >now() - INTERVAL 182 day";
		} else if (Load_Message_ID == 4) {
			searchsend = "sent_at >now() - INTERVAL 366 day";
		} else if (Load_Message_ID == 5) {
			searchsend = "";
		}
		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=1 AND m.`target_user_id`=? ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`target_user_id`=? AND m.`message_subject`LIKE ? AND "
					+ searchsend + " ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setString(2, LOGGED_USER_ID);
			pstmt.setString(3, "%" + searchsubject + "%");
			System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, int STATUS_ID, String search,
			int Load_Message_ID) {
		String sql = "", searchsend = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID, STATUS_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}
		if (Load_Message_ID == 0) {
			searchsend = "sent_at > now() - INTERVAL 7 day";
		} else if (Load_Message_ID == 1) {
			searchsend = "sent_at > now() - INTERVAL 15 day";
		} else if (Load_Message_ID == 2) {
			searchsend = "sent_at > now() - INTERVAL 30 day";
		} else if (Load_Message_ID == 3) {
			searchsend = "sent_at >now() - INTERVAL 182 day";
		} else if (Load_Message_ID == 4) {
			searchsend = "sent_at >now() - INTERVAL 366 day";
		} else if (Load_Message_ID == 5) {
			searchsend = "";
		}
		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=1 AND m.`status_id`=? ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`status_id`=? AND " + searchsend
					+ " ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setInt(2, STATUS_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getMessagesNew(String LOGGED_USER_ID, Boolean deteled, int STATUS_ID, String search,
			int Load_Message_ID, String searchsubject) {
		System.out.println("pppp");
		String sql = "", searchsend = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID, STATUS_ID, Load_Message_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}
		if (Load_Message_ID == 0) {
			searchsend = "sent_at > now() - INTERVAL 7 day";
		} else if (Load_Message_ID == 1) {
			searchsend = "sent_at > now() - INTERVAL 15 day";
		} else if (Load_Message_ID == 2) {
			searchsend = "sent_at > now() - INTERVAL 30 day";
		} else if (Load_Message_ID == 3) {
			searchsend = "sent_at >now() - INTERVAL 182 day";
		} else if (Load_Message_ID == 4) {
			searchsend = "sent_at >now() - INTERVAL 366 day";
		} else if (Load_Message_ID == 5) {
			searchsend = "";
		}
		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=1  AND m.`status_id`=? ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`message_subject`LIKE ? AND m.`status_id`=? AND "
					+ searchsend + "  ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setInt(3, STATUS_ID);
			pstmt.setString(2, "%" + searchsubject + "%");
			System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getMessages(String LOGGED_USER_ID, Boolean deteled, int STATUS_ID, String search) {
//    	System.out.println("pppp");
		String sql = "";
		int totalMessages = Integer.parseInt(getTotalMessages(LOGGED_USER_ID, STATUS_ID));
//        System.out.println(totalMessages);
		if (deteled) {
			totalMessages = Integer.parseInt(getTotalDeletedMessages(LOGGED_USER_ID));
		}

		Object ALL_MESSAGES[][] = new Object[totalMessages][9];
		if (deteled) {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=1 AND m.`status_id`=? ORDER BY m.`sent_at` DESC;";
		} else {
			sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, um3.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
					+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
					+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
					+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
					+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
					+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
					+ "WHERE um.`name` LIKE ? AND  m.`deleted`=0 AND m.`status_id`=? ORDER BY m.`sent_at` DESC;";
		}

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "%" + search + "%");
			pstmt.setInt(2, STATUS_ID);
			System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // name
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // message_subject
				ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				if (rs.getString(9) != null) {
					ALL_MESSAGES[rowCount][8] = rs.getString(9) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][8] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[][] getSentMessages(String LOGGED_USER_ID) {
		String sql = "";
		int totalMessages = Integer.parseInt(getTotalSentMessages(LOGGED_USER_ID));

		Object ALL_MESSAGES[][] = new Object[totalMessages][8];

		sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, m.`message_subject`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at` FROM `messages` m "
				+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
				+ "LEFT JOIN users_master um ON um.`id`=m.`target_user_id` "
				+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
				+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` "
				+ "WHERE m.`source_user_id`=? ORDER BY m.`sent_at` DESC;";

		int rowCount = 0;
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ALL_MESSAGES[rowCount][0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					ALL_MESSAGES[rowCount][1] = "Unread"; // sent_at
				} else {
					ALL_MESSAGES[rowCount][1] = "";
				}
				if (rs.getString(3) != null) {
					ALL_MESSAGES[rowCount][2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					ALL_MESSAGES[rowCount][2] = "";
				}
				ALL_MESSAGES[rowCount][3] = rs.getString(4) + ""; // name
				ALL_MESSAGES[rowCount][4] = rs.getString(5) + ""; // message_subject
				ALL_MESSAGES[rowCount][5] = rs.getString(6) + ""; // status_name
				if (rs.getString(7) != null) {
					ALL_MESSAGES[rowCount][6] = rs.getString(7) + ""; // approved_by
				} else {
					ALL_MESSAGES[rowCount][6] = "";
				}
				if (rs.getString(8) != null) {
					ALL_MESSAGES[rowCount][7] = rs.getString(8) + ""; // approval_at
				} else {
					ALL_MESSAGES[rowCount][7] = "";
				}
				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return ALL_MESSAGES;
	}

	public Object[] getMessage(int message_id) {
		String sql = "";

		Object MESSAGE[] = new Object[13];
		sql = "SELECT m.`id`, m.`seen_status`, m.`sent_at`, um.`name`, m.`message_subject`, m.`message_body`, ms.`status_name`, um2.`name` AS approved_by, m.`approval_at`, m.`target_server_ip`, um3.`name` AS recever, sm.`name`,m.`cc_list` FROM `messages` m "
				+ "LEFT JOIN server_master sm ON sm.`server_ip`=m.`target_server_ip` "
				+ "LEFT JOIN users_master um ON um.`id`=m.`source_user_id` "
				+ "LEFT JOIN users_master um2 ON um2.`id`=m.`approval_user_id` "
				+ "LEFT JOIN users_master um3 ON um3.`id`=m.`target_user_id` "
				+ "LEFT JOIN messages_status ms ON ms.`status_id`=m.`status_id` " + "WHERE m.`id`=?;";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "" + message_id);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				MESSAGE[0] = rs.getString(1) + ""; // id
				if ("0".equals(rs.getString(2))) {
					MESSAGE[1] = "Unread"; // status
				} else {
					MESSAGE[1] = "";
				}
				if (rs.getString(3) != null) {
					MESSAGE[2] = DateConvertor.stringToIndianDate(rs.getString(3)); // sent_at
				} else {
					MESSAGE[2] = "";
				}
				MESSAGE[3] = rs.getString(4) + ""; // name
				MESSAGE[4] = rs.getString(5) + ""; // message_subject
				MESSAGE[5] = rs.getString(6) + ""; // message_body
				MESSAGE[6] = rs.getString(7) + ""; // status_name
				if (rs.getString(8) != null) {
					MESSAGE[7] = rs.getString(8) + ""; // approved_by
				} else {
					MESSAGE[7] = "";
				}
				if (rs.getString(9) != null) {
					MESSAGE[8] = rs.getString(9) + ""; // approval_at
				} else {
					MESSAGE[8] = "";
				}
				if (rs.getString(10) != null) {
					MESSAGE[9] = rs.getString(10) + ""; // target_server_ip
				} else {
					MESSAGE[9] = "";
				}
				MESSAGE[10] = rs.getString(11) + ""; // receiver name
				MESSAGE[11] = rs.getString(12) + "";
				MESSAGE[12] = rs.getString(13) + "";
				// destination server name
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return MESSAGE;
	}

	public Object[] getMessageInfo(int message_id) {
		String sql = "";

		Object MESSAGE[] = new Object[17];
		sql = "SELECT `id`, `source_user_id`, `source_server_ip`, "
				+ "`source_machine_username`, `target_user_id`, `target_server_ip`, "
				+ "`message_subject`, `message_body`, `attachment`, " + "`sent_at`, `seen_at`, `seen_status`, "
				+ "`notify_status`, `status_id`, `approval_user_id`, "
				+ "`approval_at`, `deleted`,`cc_list` FROM `messages` WHERE `id`=?;";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, "" + message_id);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				MESSAGE[0] = rs.getString("id") + ""; // id
				MESSAGE[1] = rs.getString("source_user_id") + ""; // source_user_id
				MESSAGE[2] = rs.getString("source_server_ip") + ""; // source_server_ip
				MESSAGE[3] = rs.getString("source_machine_username") + ""; // source_machine_username
				MESSAGE[4] = rs.getString("target_user_id") + ""; // target_user_id
				MESSAGE[5] = rs.getString("target_server_ip") + ""; // target_server_ip
				MESSAGE[6] = rs.getString("message_subject") + ""; // message_subject
				MESSAGE[7] = rs.getString("attachment") + ""; // attachment
				MESSAGE[8] = rs.getString("sent_at") + ""; // sent_at
				MESSAGE[9] = rs.getString("seen_at") + ""; // seen_at
				MESSAGE[10] = rs.getString("seen_status") + ""; // seen_status
				MESSAGE[11] = rs.getString("notify_status") + ""; // notify_status
				MESSAGE[12] = rs.getString("status_id") + ""; // status_id
				MESSAGE[13] = rs.getString("approval_user_id") + ""; // approval_user_id
				MESSAGE[14] = rs.getString("approval_at") + ""; // approval_at
				MESSAGE[15] = rs.getString("message_body") + "";
				MESSAGE[16] = rs.getString("cc_list") + ""; // message_body//message_body
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return MESSAGE;
	}

	/**
	 * Send message to the user
	 *
	 * @param data
	 * @return
	 */
	public int sendMessage(String[] data) {
		String sql = "INSERT INTO `messages`" + "(`source_user_id`, `source_server_ip`, `source_machine_username`, "
				+ "`target_user_id`, `target_server_ip`, `message_subject`, "
				+ "`message_body`, `attachment`, `sent_at`,"
				+ "`status_id`, `approval_user_id`, `approval_at`, `source_mac`,`cc_list`) VALUES (" + "?,?,?,"
				+ "?,?,?," + "?,?,NOW()," + "?,?,?,?,?)";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, data[0]);
			pstmt.setString(2, data[1]);
			pstmt.setString(3, data[2]);
			pstmt.setString(4, data[3]);
			pstmt.setString(5, data[4]);
			pstmt.setString(6, data[5]);
			pstmt.setString(7, data[6]);
			pstmt.setString(8, data[7]);
			int checkAttach = Integer.parseInt(data[7]);
			if (checkAttach <= 0) { // no attachments
				pstmt.setString(9, "4");
				pstmt.setString(10, "0");
				pstmt.setString(11, "0000-00-00 00:00:00");
			} else { // with attachments
				pstmt.setString(9, "2");
				pstmt.setString(10, data[0]);
				pstmt.setDate(11, new java.sql.Date(System.currentTimeMillis()));
			}
			pstmt.setString(12, getMacAddress());
			pstmt.setString(13, data[9]);
//            System.out.println(pstmt);

			return executeUpdatePreparedStmt(pstmt);

		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return 0;
	}

	/**
	 * To add new user
	 *
	 * @param data
	 * @return
	 */
	public int addNewUser(String[] data) {
		String sql = "INSERT INTO `users_master`" + "(`name`, `uname`, `upass`," + " `email`, `mobile`, `utype`, "
				+ "`last_login`, `active`,unit,department) VALUES (" + "?,?,?," + "?,?,?,"
				+ "'0000-00-00 00:00:00',1,?,?)";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, data[0]);
			pstmt.setString(2, data[1]);
			pstmt.setString(3, data[2]);
			pstmt.setString(4, data[3]);
			pstmt.setString(5, data[4]);
			pstmt.setString(6, data[5]);
			pstmt.setString(7, data[6]);
			pstmt.setString(8, data[7]);
			// System.out.println(pstmt);
			return executeUpdatePreparedStmt(pstmt);

		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return 0;
	}

	/**
	 *
	 * @param messageID
	 * @return
	 */
	public int deleteUser(String userID) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "DELETE FROM `users_master` WHERE `name`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, userID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	/**
	 * getUnNotifiedMessageCount
	 *
	 * @return
	 */
	public int getUnNotifiedMessageCount(String LOGGED_USER_ID) {
		// m.`notify_status`
		int unNotifiedMessageCount = 0;
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `notify_status`=0 AND `target_user_id`=? AND `deleted`=0;";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				unNotifiedMessageCount = Integer.parseInt(rs.getString(1));
			}
//            System.out.println("Un notified: " + unNotifiedMessageCount);
			if (unNotifiedMessageCount > 0) {
				sql = "UPDATE `messages` SET `notify_status`=1 WHERE `target_user_id`=?;";
				PreparedStatement pstmt2 = connect.prepareStatement(sql);
				pstmt2.setString(1, LOGGED_USER_ID);
//                System.out.println("Update" + pstmt2);
				executeUpdate_preparedStmt(pstmt2);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return unNotifiedMessageCount;
	}

	public int getUnreadMessageCount(String LOGGED_USER_ID) {
		// m.`notify_status`
		int unReadMessageCount = 0;
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `seen_status`=0 AND `target_user_id`=? AND `deleted`=0;";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, LOGGED_USER_ID);
//            System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				unReadMessageCount = Integer.parseInt(rs.getString(1));
			}
//            System.out.println("Unread: " + unReadMessageCount);
			String updateLdate = "UPDATE users_master SET last_seen=NOW() WHERE " + "id=" + LOGGED_USER_ID + ";";
			UpDateLastLoginDate(updateLdate);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return unReadMessageCount;
	}

	public int getPendingMessageCount() {
		// m.`notify_status`
		int pendingMessageCount = 0;
		String sql = "SELECT count(*) as total_messages FROM `messages` WHERE `deleted`=0 AND `status_id`=1;";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				pendingMessageCount = Integer.parseInt(rs.getString(1));
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return pendingMessageCount;
	}

	/**
	 * to delete a message
	 *
	 * @param messageID
	 * @return
	 */
	public int deleteMessage(String messageID) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `messages` SET `deleted`=1 WHERE `id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, messageID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	/**
	 * Change message status to read
	 *
	 * @param messageID
	 * @return
	 */
	public int setReadStatus(String messageID) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `messages` SET `seen_status`=1 WHERE `id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, messageID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	public int setReadStatus(String messageID, String USER_ID) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `messages` SET `seen_status`=1 WHERE `id`=? AND `target_user_id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, messageID);
			pstmt2.setString(2, USER_ID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	public int setStatusApproved(String messageID, String UserName) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `messages` SET `status_id`=2, `approval_user_id`=?, `approval_at`=NOW() WHERE `id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, UserName);
			pstmt2.setString(2, messageID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}

		return executeUpdate_preparedStmt;
	}

	public int updatePassword(String userId, String newPassword) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `users_master` SET `upass`=? WHERE `id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, newPassword);
			pstmt2.setString(2, userId);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} 
		closeConnection();
		return executeUpdate_preparedStmt;
	}

	public int setSetting(String key, String value) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `settings` SET `value`=? WHERE `key`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, value);
			pstmt2.setString(2, key);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	public String getSetting(String key) {
		String sql = "SELECT value FROM `settings` WHERE `key`=?;";
		String key_value = "";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);
			pstmt.setString(1, key);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				key_value = rs.getString(1);
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return key_value;
	}

	public String getMacAddress() {
		InetAddress ip;
		try {
			getConnection();
			ip = InetAddress.getLocalHost();
//            System.out.println("Current IP address : " + ip.getHostAddress());

			NetworkInterface network = NetworkInterface.getByInetAddress(ip);
			if (network != null) {
				byte[] mac = network.getHardwareAddress();

//                System.out.print("Current MAC address : ");

				StringBuilder sb = new StringBuilder();
				for (int i = 0; i < mac.length; i++) {
					sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
				}
//                System.out.println(sb.toString());
				closeConnection();
				return sb.toString();
			} else {
				String command = "ifconfig";
				Process p = Runtime.getRuntime().exec(command);
				BufferedReader inn = new BufferedReader(new InputStreamReader(p.getInputStream()));
				Pattern pattern = Pattern.compile(".*HWaddr (.*)");
				while (true) {
					String line = inn.readLine();
					if (line == null) {
						break;
					}
					Matcher mm = pattern.matcher(line);
					if (mm.matches()) {
						return mm.group(1);
					}
				}
				closeConnection();
				return "";
			}

		} catch (UnknownHostException e) {
			e.printStackTrace();
		} catch (SocketException e) {
			e.printStackTrace();
		} catch (IOException ex) {
			Logger.getLogger(DBConnectionAdmin.class.getName()).log(Level.SEVERE, null, ex);
		} finally {
			closeConnection();
		}
		return "";
	}

	public int setMAC(String messageID) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE `messages` SET `target_mac`=? WHERE `id`=?;";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, getMacAddress());
			pstmt2.setString(2, messageID);
			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}

	public void updateAuditLog(String user_id, String user_name, String activity, String item_id,
			String source_machine_user, String source_ip) {
		String sql = "INSERT INTO `audit_log`" + "(`user_id`, `user_name`, `activity`, `item_id`, "
				+ "`source_machine_user`, `source_ip`, `date_time`) VALUES (" + "?,?,?,?," + "?,?,?)";
		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, user_id);
			pstmt.setString(2, user_name);
			pstmt.setString(3, activity);
			pstmt.setString(4, item_id);
			pstmt.setString(5, source_machine_user);
			pstmt.setString(6, source_ip);
			pstmt.setDate(7, new java.sql.Date(System.currentTimeMillis()));

//            System.out.println(pstmt);
			executeUpdatePreparedStmt(pstmt);
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
	}

	public void updateNotification(String notif, String from_date, String to_date) {
		String sql = " insert into broadcast_notifications (date_from , message , date_to)" + " values (?, ?, ?)";
		try {
			getConnection();
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setString(1, from_date);
			pstmt2.setString(2, notif);
			pstmt2.setString(3, to_date);
			pstmt2.execute();
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
	}

	public void update(String name, Object[] s_name) {

		String sql = "INSERT INTO `user_server_map`" + "(`user_name`, `server_name`) VALUES (?,?)";
		getConnection();
		for (int i = 0; i < s_name.length; i++) {
			try {
				PreparedStatement pstmt = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				pstmt.setString(1, name);
				pstmt.setObject(2, s_name[i]);

//            System.out.println(pstmt);
				executeUpdatePreparedStmt(pstmt);
				closeConnection();
			} catch (SQLException sqle) {
				JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
			}
		}
		closeConnection();
	}

	public String[][] retrieveAll() {
		String sql = "SELECT count(*) as total_servers FROM `user_server_map`;";
		String total_servers = "";
		try {
			getConnection();
			PreparedStatement pstmt1 = connect.prepareStatement(sql);
			rs = pstmt1.executeQuery();
			while (rs.next()) {
				total_servers = rs.getString(1);
			}
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
		sql = "select * from user_server_map ORDER BY `user_name`;";
		String[][] server_details = new String[Integer.parseInt(total_servers)][2];
		int rowCount = 0;
		try {
			PreparedStatement pstmt = connect.prepareStatement(sql);
			// System.out.println(pstmt);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				server_details[rowCount][0] = rs.getString(1);
				server_details[rowCount][1] = rs.getString(2);

				rowCount++;
			}
			closeConnection();
		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return server_details;
	}

	public void delete(String name, String s_name) {
		String sql = "DELETE FROM user_server_map WHERE user_name = ? and server_name=?";

		try {
			getConnection();
			PreparedStatement pstmt = connect.prepareStatement(sql);

			// set the corresponding param
			pstmt.setString(1, name);
			pstmt.setString(2, s_name);
			// execute the delete statement
			pstmt.executeUpdate();
			closeConnection();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally {
			closeConnection();
		}
	}

	public int update_status(String Uname, String unit, int status, String depart) {
		String sql = "";
		int executeUpdate_preparedStmt = 0;
		try {
			getConnection();
			sql = "UPDATE users_master SET active=?,unit=?,Department=?  WHERE name='" + Uname + "'";
			PreparedStatement pstmt2 = connect.prepareStatement(sql);
			pstmt2.setInt(1, status);
			pstmt2.setString(2, unit);
			pstmt2.setString(3, depart);

			executeUpdate_preparedStmt = executeUpdate_preparedStmt(pstmt2);
			closeConnection();

		} catch (SQLException sqle) {
			JOptionPane.showMessageDialog(null, sqle.getMessage(), "ERROR", javax.swing.JOptionPane.ERROR_MESSAGE);
		} finally {
			closeConnection();
		}
		return executeUpdate_preparedStmt;
	}
}
