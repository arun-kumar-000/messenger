package mdimessenger;

public class ServerIpConfig {
	public boolean development=new MdiMessenger().developmentVar;
	public String liveServerIp="192.51.11.3";
	public String devServerIp="192.51.11.206";
	
	public String getServerIP() {
		if(development)
			return devServerIp;
		else
			return liveServerIp;
	}
}
