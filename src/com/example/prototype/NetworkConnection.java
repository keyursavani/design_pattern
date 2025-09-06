package com.example.prototype;

import java.util.ArrayList;
import java.util.List;

public class NetworkConnection implements Cloneable {
	
	private String ip;
	private String importantData;
	private List<String> domains = new ArrayList<String>();
	
	
	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}
	public String getImportantData() {
		return importantData;
	}
	public void setImportantData(String importantData) {
		this.importantData = importantData;
	}
	
	public void loadVeryImportantData() {
		 this.importantData =  "Very Important Data";
		 domains.add("www.xyz.com");
		 domains.add("www.abc.com");
		 domains.add("www.jkl.com");
		 domains.add("www.pqr.com");
	}
	
	public List<String> getDomains() {
		return this.domains;
	}
	
	public void setDomains(List<String> domains) {
		this.domains = domains;
	}
	
	
	@Override
	public String toString() {
		return "NetworkConnection [ip=" + ip + ", importantData=" + importantData + ", domains : " + this.domains + "]";
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException {
		// logic for cloning
		NetworkConnection networkConnection = new NetworkConnection();
		networkConnection.setIp(this.ip);
		networkConnection.setImportantData(this.importantData);
		for(String data : domains) {
			networkConnection.getDomains().add(data);
		}
		return networkConnection;
//		return super.clone();
	}
	
	
	
	

}
