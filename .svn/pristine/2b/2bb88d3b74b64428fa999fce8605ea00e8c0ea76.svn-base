package com.credentek.fantailpm.dao;

import java.util.List;

import com.credentek.fantailpm.model.DashBoardModel;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public interface DashBoardDao {

	public JSONArray getList(DashBoardModel dash);
	public JSONObject EventViewer();
	public JSONObject agentDownEvents(String days,String noOfRecords);
	public JSONObject networkDownEvents(String noOfDays, String noOfRecords);
	public List<Object[]> EventViewerByDate(String noOfDays);
	public  List<Object[]> EventViewerByRequest(String request);
	public  JSONObject machineDownEvent1(String noOfDays);
	public JSONObject networkDownEventsByMonths(String noOfDays, String noOfRecords);
	public JSONObject networkDownEventsByAgent(String agentName, String noOfDays);
	public JSONObject agentDownBYMonth(String noOfDays, String noOfRecords);
}
