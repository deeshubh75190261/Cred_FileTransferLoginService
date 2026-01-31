package com.credentek.fantailpm.dao;

import net.sf.json.JSONObject;

public interface PendingFilesDao { 
	

	public JSONObject getPendingFilesOnAgentOnStatus(String days);
	
	public JSONObject getAgentDetailsOnStatus(String noOfDays,String status, String agentName);

}
