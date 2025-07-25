package mdimessenger;

import java.sql.ResultSet;
import java.sql.SQLException;

import Db.DBConnection;
import jcifs.smb.NtlmPasswordAuthentication;

public class ServerAuthentication {
	static String user=null;
	static String pass=null;
	public static NtlmPasswordAuthentication FileServerAuthentication() {
		getAuthentication();
		NtlmPasswordAuthentication auth = new NtlmPasswordAuthentication(null,user,pass); 
		return auth;
	}
	public static void getAuthentication() {
		DBConnection db=new DBConnection();
		ResultSet rs=db.getAuthentication();
		try {
			while(rs.next()) {
				user=rs.getString(1);
				pass=rs.getString(2);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			db.closeConnection();
		}
	}
}
