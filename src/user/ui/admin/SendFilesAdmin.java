package user.ui.admin;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.SwingWorker;
import jcifs.smb.SmbFile;
import jcifs.smb.SmbFileInputStream;
import mdimessenger.ServerAuthentication;
import mdimessenger.ServerIpConfig;
import user.ui.SendMessage;

/**
 *
 * @author Sukhpal Saini <dev.amit90@gmail.com>
 */
public class SendFilesAdmin {
	// private String DESTINATION_FOLDER = "//192.51.11.216/intramail/";
//    private String DESTINATION_FOLDER = "//192.51.11.216/intramail_protected/";

	private DashboardAdmin dashObjectGlobal;
//    private String DESTINATION_FOLDER = "smb://192.51.11.216/intramail_protected_final/";
	private String DESTINATION_FOLDER = "smb://"+new ServerIpConfig().getServerIP()+"/intramail_files/";
	public Vector filepath;
	private int message_id_global;
	private LoadingTask lTask;

	public SendFilesAdmin() {
	}

	public SendFilesAdmin(DashboardAdmin dashObject, Vector fileArray, int message_id) {
		dashObjectGlobal = dashObject;
		filepath = fileArray;
		message_id_global = message_id;
		lTask = new LoadingTask();
	}

	public void SendInBackround() {
		lTask.execute();
	}

	class LoadingTask extends SwingWorker<Void, Void> {
		/*
		 * Main task. Executed in background thread.
		 */

		@Override
		public Void doInBackground() {
			dashObjectGlobal.updateStatusBar("Sending messages...");
			// perform long task between these
			createFolderUploadFilesUsingAuth(message_id_global);
			// perform long task between these
			dashObjectGlobal.updateStatusBar("Message sent successfully!");
			dashObjectGlobal.autoRefresh();
//            System.out.println("Done !");
			return null;
		}

		/*
		 * Executed in event dispatch thread
		 */
		public void done() {
		}
	}

	private void createFolderUploadFilesUsingAuth(int message_id) {
		String messageDirString = DESTINATION_FOLDER + message_id;
		try {
			SmbFile messageDir = new SmbFile(messageDirString, ServerAuthentication.FileServerAuthentication());
			if (!messageDir.exists()) {
				messageDir.mkdir();
//                System.out.println("Directory is created! " + messageDirString);
			}
			try {
				copySmbFile(messageDirString);
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		} catch (Exception e1) {
			// TODO: handle exception
		}
	}

	public void copySmbFile(String targetLocation) {
		try {
			SmbFile targetFolder = new SmbFile(targetLocation + "/", ServerAuthentication.FileServerAuthentication());
			SmbFile fileToCopy, toCopyFile;
			int rate = 1;
			for (int i = 0; i < filepath.size(); i++) {
				File file = new File(filepath.get(i).toString());
				try {
//                    fileToCopy = new SmbFile(filepath[i].getPath());
//                    System.out.println(filepath[i].getPath() + " > " + targetFolder.getPath());
					toCopyFile = new SmbFile(targetFolder.getPath() + file.getName(),
							ServerAuthentication.FileServerAuthentication());

					if (file.toString().contains("smb:")) {

						fileToCopy = new SmbFile(filepath.get(i).toString(),
								ServerAuthentication.FileServerAuthentication());
						// System.out.println("PATH : " + files.get(i).toString());

						SmbFileInputStream in = new SmbFileInputStream(fileToCopy);
						OutputStream out = toCopyFile.getOutputStream();

						byte[] buf = new byte[1024 * rate];
						int len;
						while ((len = in.read(buf)) > 0) {
							out.write(buf, 0, len);
						}
						in.close();
						out.close();
					} else {
						InputStream in = new FileInputStream(file);
						OutputStream out = toCopyFile.getOutputStream();

						byte[] buf = new byte[1024 * rate];
						int len;
						while ((len = in.read(buf)) > 0) {
							out.write(buf, 0, len);
						}
						in.close();
						out.close();
					}

				} catch (Exception ex) {
					Logger.getLogger(SendMessage.class.getName()).log(Level.SEVERE, null, ex);
				}

			}
		} catch (Exception ex) {
			Logger.getLogger(SendMessageAdmin.class.getName()).log(Level.SEVERE, null, ex);
		}
	}
}
