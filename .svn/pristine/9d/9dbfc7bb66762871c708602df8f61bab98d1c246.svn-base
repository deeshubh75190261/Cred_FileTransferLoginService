package com.credentek.fantailpm.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.dao.DashBoardDao;
import com.credentek.fantailpm.dao.DashBoardDaoImpl;
import com.credentek.fantailpm.model.DashBoardModel;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Service
public class DashBoardService {
	
	@Autowired 
	DashBoardDao dashBoardDao;
	
	public static final Logger log = LoggerFactory.getLogger(DashBoardService.class);	
	
	public JSONArray getList(DashBoardModel dash)
	{
		JSONArray mainObj = new JSONArray();
		try
		{
			mainObj= dashBoardDao.getList(dash);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	} 
	
	public JSONObject evetViewer()
	{
		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.EventViewer();
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	} 
	
	public JSONObject agentDownEvents(String days,String noOfRecords)
	{
		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.agentDownEvents(days,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
		
	}
	
	public JSONObject networkDownEvents(String noOfDays, String noOfRecords)
	{
		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.networkDownEvents(noOfDays,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
		
	}
	
	public JSONObject byDate(String noOfDays) 
	{
		
		log.info(" Inside ByDate method : ");
		
		JSONArray mainObj = new JSONArray();
		JSONArray ActiveAgent = new JSONArray(); // product Network Down Machine Down'
		JSONArray product = new JSONArray();
		JSONArray NetworkDown = new JSONArray();
		JSONArray MachineDow = new JSONArray();
		JSONArray totalAgent = new JSONArray();
		JSONArray inactiveAgentArray = new JSONArray();
		JSONArray agentDownArray = new JSONArray();
		JSONObject pieChartData = new JSONObject(); 
		JSONObject main1 = new JSONObject();
		
		List<Object[]> resultList = new ArrayList<Object[]>();
		
		long activeAgentTotal = 0;
		long networkDownTotal = 0;
		long machineDownTotal = 0;
		long agentDownTotal = 0;
		long iactiveAgentTotal = 0;
		
		 product.add("product");
		 ActiveAgent.add("Active Agent");
		 NetworkDown.add("Network Down");
		 MachineDow.add("Machine Down");
		 totalAgent.add("Total Agent");
		 inactiveAgentArray.add("Inactive Agent");
		 agentDownArray.add("Agent Down");
		
		
		try {
			
			String format = "d MMM yyyy";
			SimpleDateFormat simple = new SimpleDateFormat(format);
			
			resultList = dashBoardDao.EventViewerByDate(noOfDays);
			
			for (Object[] obj : resultList) 
			{
//				Date d = (Date) obj[0];
//				product.add(simple.format(d));
//				ActiveAgent.add(String.valueOf(obj[1]));
//				NetworkDown.add(String.valueOf(obj[2]));
//				MachineDow.add(String.valueOf(obj[3]));
//				agentDownArray.add(String.valueOf(obj[4]));
//				inactiveAgentArray.add(String.valueOf(obj[5]));
//				totalAgent.add(String.valueOf(obj[6]));
//
//				activeAgentTotal += Integer.valueOf(String.valueOf(obj[1]));
//				networkDownTotal += Integer.valueOf(String.valueOf(obj[2]));
//				machineDownTotal += Integer.valueOf(String.valueOf(obj[3]));
//				agentDownTotal += Integer.valueOf(String.valueOf(obj[4]));
//				iactiveAgentTotal += Integer.valueOf(String.valueOf(obj[5]));
				
				    Date d = obj[0] != null ? (Date) obj[0] : null;
				    String formattedDate = d != null ? simple.format(d) : "";
				    product.add(formattedDate);
				    ActiveAgent.add(obj[1] != null ? String.valueOf(obj[1]) : "");
				    NetworkDown.add(obj[2] != null ? String.valueOf(obj[2]) : "");
				    MachineDow.add(obj[3] != null ? String.valueOf(obj[3]) : "");
				    agentDownArray.add(obj[4] != null ? String.valueOf(obj[4]) : "");
				    inactiveAgentArray.add(obj[5] != null ? String.valueOf(obj[5]) : "");
				    totalAgent.add(obj[6] != null ? String.valueOf(obj[6]) : "");

				    activeAgentTotal += obj[1] != null ? Integer.valueOf(String.valueOf(obj[1])) : 0;
				    networkDownTotal += obj[2] != null ? Integer.valueOf(String.valueOf(obj[2])) : 0;
				    machineDownTotal += obj[3] != null ? Integer.valueOf(String.valueOf(obj[3])) : 0;
				    agentDownTotal += obj[4] != null ? Integer.valueOf(String.valueOf(obj[4])) : 0;
				    iactiveAgentTotal += obj[5] != null ? Integer.valueOf(String.valueOf(obj[5])) : 0;
			}

			pieChartData.put("activeAgentTotal", activeAgentTotal);
			pieChartData.put("networkDownTotal", networkDownTotal);
			pieChartData.put("machineDownTotal", machineDownTotal);
			pieChartData.put("agentDownTotal", agentDownTotal);
			pieChartData.put("inactiveAgentTotal", iactiveAgentTotal);
			pieChartData.put("totalAgentTotal",	activeAgentTotal + networkDownTotal + machineDownTotal + agentDownTotal + iactiveAgentTotal);

			mainObj.add(product);
			mainObj.add(ActiveAgent);
			mainObj.add(NetworkDown);
			mainObj.add(MachineDow);
			mainObj.add(agentDownArray);
			mainObj.add(inactiveAgentArray);
			mainObj.add(totalAgent);

			main1.put("ToatalData", mainObj);
			main1.put("pieChartData", pieChartData);

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from ByDate method ");
		return main1;

	}
	
	
	public JSONObject EventViewerByRequest(String request) 
	{
		
		log.info(" Inside EventViewerByRequest method ");
		
		JSONObject mainObj1 = new JSONObject();
		JSONArray mainObj = new JSONArray();
		JSONArray ActiveAgent = new JSONArray();
		JSONArray product = new JSONArray();
		JSONArray NetworkDown = new JSONArray();
		JSONArray MachineDow = new JSONArray();
		JSONArray totalAgent = new JSONArray();
		JSONArray inactiveAgentArray = new JSONArray();
		JSONArray agentDownArray = new JSONArray();
		JSONObject pieChartData = new JSONObject();

		int activeAgentTotal = 0;
		int networkDownTotal = 0;
		int machineDownTotal = 0;
		int agentDownTotal = 0;
		int iactiveAgentTotal = 0;
		
		List<Object[]> resultList = new ArrayList<Object[]>();
		
		product.add("product");
		ActiveAgent.add("Active Agent");
		NetworkDown.add("Network Down");
		MachineDow.add("Machine Down");
		totalAgent.add("Total Agent");
		inactiveAgentArray.add("Inactive Agent");
		agentDownArray.add("Agent Down"); 
		
		try
		{
			resultList = dashBoardDao.EventViewerByRequest(request);
			
		   for (Object[] obj : resultList)
			{

//				product.add(Utils.getNameOfMonth(String.valueOf(obj[0]))+" "+String.valueOf(obj[1]));
//				ActiveAgent.add(String.valueOf(obj[2]));
//				NetworkDown.add(String.valueOf(obj[3]));
//				MachineDow.add(String.valueOf(obj[4]));
//				agentDownArray.add(String.valueOf(obj[5]));
//				inactiveAgentArray.add(String.valueOf(obj[6]));
//				totalAgent.add(String.valueOf(obj[7]));
//
//				activeAgentTotal += Integer.valueOf(String.valueOf(obj[2]));
//				networkDownTotal += Integer.valueOf(String.valueOf(obj[3]));
//				machineDownTotal += Integer.valueOf(String.valueOf(obj[4]));
//				agentDownTotal += Integer.valueOf(String.valueOf(obj[5]));
//				iactiveAgentTotal += Integer.valueOf(String.valueOf(obj[6]));
			   
			    String monthName = obj[0] != null ? Utils.getNameOfMonth(String.valueOf(obj[0])) : "";
			    String dayOfMonth = obj[1] != null ? String.valueOf(obj[1]) : "";
			    product.add(monthName + " " + dayOfMonth);
			    ActiveAgent.add(obj[2] != null ? String.valueOf(obj[2]) : "");
			    NetworkDown.add(obj[3] != null ? String.valueOf(obj[3]) : "");
			    MachineDow.add(obj[4] != null ? String.valueOf(obj[4]) : "");
			    agentDownArray.add(obj[5] != null ? String.valueOf(obj[5]) : "");
			    inactiveAgentArray.add(obj[6] != null ? String.valueOf(obj[6]) : "");
			    totalAgent.add(obj[7] != null ? String.valueOf(obj[7]) : "");

			    activeAgentTotal += obj[2] != null ? Integer.valueOf(String.valueOf(obj[2])) : 0;
			    networkDownTotal += obj[3] != null ? Integer.valueOf(String.valueOf(obj[3])) : 0;
			    machineDownTotal += obj[4] != null ? Integer.valueOf(String.valueOf(obj[4])) : 0;
			    agentDownTotal += obj[5] != null ? Integer.valueOf(String.valueOf(obj[5])) : 0;
			    iactiveAgentTotal += obj[6] != null ? Integer.valueOf(String.valueOf(obj[6])) : 0;
			}

			pieChartData.put("activeAgentTotal", activeAgentTotal);
			pieChartData.put("networkDownTotal", networkDownTotal);
			pieChartData.put("machineDownTotal", machineDownTotal);
			pieChartData.put("agentDownTotal", agentDownTotal);
			pieChartData.put("inactiveAgentTotal", iactiveAgentTotal);
			pieChartData.put("totalAgentTotal",	activeAgentTotal + networkDownTotal + machineDownTotal + agentDownTotal + iactiveAgentTotal);

			mainObj.add(product);
			mainObj.add(ActiveAgent);
			mainObj.add(NetworkDown);
			mainObj.add(MachineDow);
			mainObj.add(agentDownArray);
			mainObj.add(inactiveAgentArray);
			mainObj.add(totalAgent);

			mainObj1.put("ToatalData", mainObj);
			mainObj1.put("pieChartData", pieChartData);
			
			log.info(" Exit from EventViewerByRequest method ");
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj1;
		
	}
	
	
	public JSONObject machineDownEvent1(String noOfDays) 
	{
		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.machineDownEvent1(noOfDays);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
		
	}
	
	
	public JSONObject networkDownEventsByMonths(String noOfDays, String noOfRecords) 
	{

		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.networkDownEventsByMonths(noOfDays,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
	}
	
	public JSONObject networkDownEventsByAgent(String agentName, String noOfDays) 
	{

		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.networkDownEventsByAgent(agentName,noOfDays);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
	}
	
	public JSONObject agentDownBYMonth(String agentName, String noOfDays) 
	{

		JSONObject mainObj = new JSONObject();
		try
		{
			mainObj= dashBoardDao.agentDownBYMonth(agentName,noOfDays);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return mainObj;
	
	}
	//networkDownEventsByAgent
}
