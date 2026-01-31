package com.credentek.fantailpm.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailpm.Entity.FTP_AGENT_CONNECTIVITY_DTL;
import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.controller.UserLoginController;
import com.credentek.fantailpm.model.DashBoardModel;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Repository
@Transactional
public class DashBoardDaoImpl implements DashBoardDao {

	@PersistenceContext
	EntityManager entityManager;
	
	public static final Logger log = LoggerFactory.getLogger(DashBoardDaoImpl.class);	
	@Override
	public JSONArray getList(DashBoardModel dash) 
	{
		log.info(" Inside method of DashBoardDaoImpl : ");

		String year = "";
		year = dash.getYear();
		Session session = null;
		Query query = null;
		JSONArray mainObj = new JSONArray();

		try {

			session = entityManager.unwrap(Session.class);

			query = session.createQuery("SELECT SUM(ne.EVENT_COUNT) as totalCount, ne.AGENT_NAME as agentName, "
					+ "ne.AGENT_IP_FQDN as agentIpFqdn, ne.AGENT_PORT as agentPort, ne.YEAR as eventYear "
					+ "FROM NETWORK_DOWN_EVENT ne WHERE ne.YEAR = :year "
					+ "GROUP BY ne.YEAR , ne.AGENT_NAME, ne.AGENT_IP_FQDN, ne.AGENT_PORT");

			query.setParameter("year", Integer.valueOf(year));

			List<Object[]> resultList = query.getResultList();

			for (Object[] result : resultList) {

				Long totalCount = (Long) result[0];
				String agentName = (String) result[1];
				String agentIpFqdn = (String) result[2];
				Integer agentPort = (Integer) result[3];
				Integer eventYear = (Integer) result[4];
				mainObj.add(totalCount);
				mainObj.add(agentName);
				mainObj.add(agentIpFqdn);
				mainObj.add(agentPort);
				mainObj.add(eventYear);

			}

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from method of DashBoardDaoImpl : ");
		return mainObj;
	}



	@Override
	public JSONObject EventViewer() 
	{
		log.info(" Inside EventViewer method ");
		List<Object[]> resultList = new ArrayList<Object[]>();
		List<Object[]> resultList1 = new ArrayList<Object[]>();
		List<Object[]> resultList2 = new ArrayList<Object[]>();
		Session session = null;
		Query query = null;
		Query query1 = null;
		Query query2 = null;
		
		
		long activeAgentTotal = 0;
		long networkDownTotal = 0;
		long machineDownTotal = 0;
		long agentDownTotal = 0;
		long iactiveAgentTotal = 0;
		long totalAgentTotal = 0;
		
		
		long currentActiveEgentTotal = 0;
		long currentnetworkDownTotal = 0;
		long currentnmachineDownTotal=0;
		long currentnagentDownTotal=0;
		long currentniactiveAgentTotal=0;
		long currentntotalAgentTotal=0;
		
		JSONArray mainObj = new JSONArray();
		JSONArray ActiveAgent = new JSONArray(); 
		JSONArray product = new JSONArray();
		JSONArray NetworkDown = new JSONArray();
		JSONArray MachineDow = new JSONArray();
		JSONArray totalAgent = new JSONArray();
		JSONArray inactiveAgentArray = new JSONArray();
		JSONArray agentDownArray = new JSONArray();
		JSONObject currentDateObject = new JSONObject();
		JSONObject pieChartData = new JSONObject(); 
		JSONObject main1 = new JSONObject();
		
		 product.add("product");
		 ActiveAgent.add("Active Agent");
		 NetworkDown.add("Network Down");
		 MachineDow.add("Machine Down");
		 totalAgent.add("Total Agent");
		 inactiveAgentArray.add("Inactive Agent");
		 agentDownArray.add("Agent Down");
		 

		try
		{
			String format = "dd-MM-yy";
			String str = "";
			
			Date date = null;
			SimpleDateFormat simple = new SimpleDateFormat(format);
				str = simple.format(new Date());	
					
			DateFormat format1 = new SimpleDateFormat(format);
			
			date =format1.parse(str);
			
			session = entityManager.unwrap(Session.class);
			
			query1 = session.createQuery("select ev.YEAR,ev.ACTIVE_AGENT,ev.NETWORK_DOWN,ev.MACHINE_DOWN,ev.AGENT_DOWN,ev.INACTIVE_AGENT,ev.TOTAL_AGENT,ev.EVENT_DATE,ev.MONTH from EVENT_VIEWER ev where ev.EVENT_DATE=:EVENT_DATE order by ev.YEAR"); 
			query1.setParameter("EVENT_DATE", date);
		
			resultList1 = query1.getResultList();
		   
		   for (Object[] result : resultList1) 
		   {		
//			   currentDateObject.put("product",String.valueOf(result[0]));
//			   currentDateObject.put("ActiveAgent",String.valueOf(result[1]));
//			   currentDateObject.put("NetworkDown",String.valueOf(result[2]));
//			   currentDateObject.put("MachineDown",String.valueOf(result[3]));
//			   currentDateObject.put("AgentDown",String.valueOf(result[4]));
//			   currentDateObject.put("InactiveAgent",String.valueOf(result[5]));
//			   
//			   
//			   currentActiveEgentTotal += Integer.valueOf(String.valueOf(result[1]));
//			   currentnetworkDownTotal  += Integer.valueOf(String.valueOf(result[2]));
//			   currentnmachineDownTotal  += Integer.valueOf(String.valueOf(result[3]));
//			   currentnagentDownTotal  += Integer.valueOf(String.valueOf(result[4]));
//			   currentniactiveAgentTotal  += Integer.valueOf(String.valueOf(result[5]));
//			   currentntotalAgentTotal  += Integer.valueOf(String.valueOf(result[6]));
			   
			   currentDateObject.put("product", result[0] != null ? String.valueOf(result[0]) : "");
			    currentDateObject.put("ActiveAgent", result[1] != null ? String.valueOf(result[1]) : "");
			    currentDateObject.put("NetworkDown", result[2] != null ? String.valueOf(result[2]) : "");
			    currentDateObject.put("MachineDown", result[3] != null ? String.valueOf(result[3]) : "");
			    currentDateObject.put("AgentDown", result[4] != null ? String.valueOf(result[4]) : "");
			    currentDateObject.put("InactiveAgent", result[5] != null ? String.valueOf(result[5]) : "");
			   
			    currentActiveEgentTotal += result[1] != null ? Integer.valueOf(String.valueOf(result[1])) : 0;
			    currentnetworkDownTotal += result[2] != null ? Integer.valueOf(String.valueOf(result[2])) : 0;
			    currentnmachineDownTotal += result[3] != null ? Integer.valueOf(String.valueOf(result[3])) : 0;
			    currentnagentDownTotal += result[4] != null ? Integer.valueOf(String.valueOf(result[4])) : 0;
			    currentniactiveAgentTotal += result[5] != null ? Integer.valueOf(String.valueOf(result[5])) : 0;
			    currentntotalAgentTotal += result[6] != null ? Integer.valueOf(String.valueOf(result[6])) : 0;
		   }
		   	   currentDateObject.put("TotalAgent",currentActiveEgentTotal+currentnetworkDownTotal+currentnmachineDownTotal+currentnagentDownTotal+currentniactiveAgentTotal);
			
			query = session.createQuery("select ev.YEAR,ev.ACTIVE_AGENT,ev.NETWORK_DOWN,ev.MACHINE_DOWN,ev.AGENT_DOWN,ev.INACTIVE_AGENT,ev.TOTAL_AGENT,ev.EVENT_DATE,ev.MONTH from EVENT_VIEWER ev order by ev.YEAR"); 

		   resultList = query.getResultList();
		   
		   
		   for (Object[] result : resultList) 
		   {		
//			   activeAgentTotal += Integer.valueOf(String.valueOf(result[1]));
//			   networkDownTotal  += Integer.valueOf(String.valueOf(result[2]));
//			   machineDownTotal  += Integer.valueOf(String.valueOf(result[3]));
//			   agentDownTotal  += Integer.valueOf(String.valueOf(result[4]));
//			   iactiveAgentTotal  += Integer.valueOf(String.valueOf(result[5]));
//			   totalAgentTotal  += Integer.valueOf(String.valueOf(result[6]));
			   
			    activeAgentTotal += result[1] != null ? Integer.valueOf(String.valueOf(result[1])) : 0;
			    networkDownTotal += result[2] != null ? Integer.valueOf(String.valueOf(result[2])) : 0;
			    machineDownTotal += result[3] != null ? Integer.valueOf(String.valueOf(result[3])) : 0;
			    agentDownTotal += result[4] != null ? Integer.valueOf(String.valueOf(result[4])) : 0;
			    iactiveAgentTotal += result[5] != null ? Integer.valueOf(String.valueOf(result[5])) : 0;
			    totalAgentTotal += result[6] != null ? Integer.valueOf(String.valueOf(result[6])) : 0;
			 
		   }
		   		query2 = session.createQuery("SELECT YEAR,sum(ACTIVE_AGENT),sum(NETWORK_DOWN),sum(MACHINE_DOWN),sum(AGENT_DOWN), sum(INACTIVE_AGENT),sum(TOTAL_AGENT) FROM EVENT_VIEWER  group by YEAR order by YEAR ");
		   		resultList2= query2.getResultList();
		   		
		   		
		   	  for (Object[] result : resultList2) 
			   {
//		   		product.add(String.valueOf(result[0]));
//				ActiveAgent.add(String.valueOf(result[1]));
//				NetworkDown.add(String.valueOf(result[2]));
//				MachineDow.add(String.valueOf(result[3]));
//				agentDownArray.add(String.valueOf(result[4]));
//				inactiveAgentArray.add(String.valueOf(result[5]));
//				totalAgent.add(String.valueOf(result[6]));
		   		  
		   		product.add(result[0] != null ? String.valueOf(result[0]) : "");
		   	    ActiveAgent.add(result[1] != null ? String.valueOf(result[1]) : "");
		   	    NetworkDown.add(result[2] != null ? String.valueOf(result[2]) : "");
		   	    MachineDow.add(result[3] != null ? String.valueOf(result[3]) : "");
		   	    agentDownArray.add(result[4] != null ? String.valueOf(result[4]) : "");
		   	    inactiveAgentArray.add(result[5] != null ? String.valueOf(result[5]) : "");
		   	    totalAgent.add(result[6] != null ? String.valueOf(result[6]) : "");
			   }
		   
		   pieChartData.put("activeAgentTotal",activeAgentTotal);
		   pieChartData.put("networkDownTotal",networkDownTotal);
		   pieChartData.put("machineDownTotal",machineDownTotal);
		   pieChartData.put("agentDownTotal",agentDownTotal);
		   pieChartData.put("inactiveAgentTotal",iactiveAgentTotal);
		   pieChartData.put("totalAgentTotal", activeAgentTotal+networkDownTotal+machineDownTotal+agentDownTotal+iactiveAgentTotal);
		   
		   mainObj.add(product);
		   mainObj.add(ActiveAgent);
		   mainObj.add(NetworkDown);
		   mainObj.add(MachineDow);
		   mainObj.add(agentDownArray);
		   mainObj.add(inactiveAgentArray);
		   mainObj.add(totalAgent);
		   
		   main1.put("ToatalData", mainObj);
		   main1.put("currentDateData",currentDateObject);
		   main1.put("pieChartData",pieChartData);
		   
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		log.info(" Exit from EventViewer method ");
		 
		return main1;
	}



	@Override
	public JSONObject agentDownEvents(String noOfDays,String noOfRecords) 
	{
		log.info(" Inside agentDownEvents method ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		List<Object[]> resultList1 = new ArrayList<Object[]>();
		List<Object[]> resultList2 = new ArrayList<Object[]>();
		List<String> agentName = new ArrayList<String>();
		Session session = null;
		
		Query query = null; 
		Query query1=null;
		Query query2=null;
		Query query3=null;
		
		String sql="";
		String sql1="";
		String sql2="";
		String sql3="";
		JSONObject totalData = new JSONObject();
		JSONArray mainObj = new JSONArray();
		JSONArray AgentName = new JSONArray(); 
		JSONArray product = new JSONArray();
		JSONArray EventCount = new JSONArray();
		JSONObject main1 = new JSONObject();
		JSONObject ajent = new JSONObject();
		JSONArray main1Array = new JSONArray();
		
		int thisMuchRecords= Integer.valueOf(noOfRecords);

		Long days = Long.valueOf(noOfDays);
		
		String format = "d MMM yyyy";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		
		 product.add("Date");
		 AgentName.add("AgentName");
		 EventCount.add("EventCount");
		 
		try {

			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = newEndDate.minusDays(days-1);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql2="select AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN,sum(EVENT_COUNT) as totalEventCount from AGENT_DOWN where EVENT_DATE between :startDate and :endDate group by AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN order by totalEventCount desc"; // fetch first :thisMuchRecords rows only 
		
			query2 = session.createQuery(sql2);
			
			query2.setParameter("startDate", formattedStartDate);
			query2.setParameter("endDate", formattedEndDate);
			
			query2.setMaxResults(thisMuchRecords);
			
			resultList2 = query2.getResultList();

			for (Object[] obj2 : resultList2) 
			{
				JSONArray tableData = new JSONArray();

//				tableData.add(String.valueOf(obj2[0])); 
//				tableData.add(String.valueOf(obj2[3])); 
//				tableData.add(String.valueOf(obj2[1])); 
//				tableData.add(String.valueOf(obj2[2])); 
				
				tableData.add(obj2[0] != null ? String.valueOf(obj2[0]) : "");
			    tableData.add(obj2[3] != null ? String.valueOf(obj2[3]) : "");
			    tableData.add(obj2[1] != null ? String.valueOf(obj2[1]) : "");
			    tableData.add(obj2[2] != null ? String.valueOf(obj2[2]) : "");

				main1Array.add(tableData);
			}
			
			sql1 = "select AGENT_NAME,sum(EVENT_COUNT) as totalEventCount from AGENT_DOWN where EVENT_DATE between :startDate and :endDate group by AGENT_NAME order by totalEventCount desc ";//fetch first :thisMuchRecords rows only 

			query1 = session.createQuery(sql1);

			query1.setParameter("startDate", formattedStartDate);
			query1.setParameter("endDate", formattedEndDate);
			
			query1.setMaxResults(thisMuchRecords);
			
			resultList1 = query1.getResultList();

			for (Object[] o : resultList1) {
//				agentName.add(String.valueOf(o[0]));
				 agentName.add(o[0] != null ? String.valueOf(o[0]) : "");
			}

			sql = "select AGENT_NAME,EVENT_DATE,EVENT_COUNT from AGENT_DOWN where AGENT_NAME in (:agentName) and EVENT_DATE between :startDate and :endDate order by EVENT_DATE desc";
			
			query = session.createQuery(sql); 
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("agentName", agentName);

			resultList = query.getResultList();
			
			 List<Map<String, Object>> result3 = new ArrayList<>();
			for(Object[] obj : resultList) 
			{
				
//				Map<String, Object> row = new HashMap<>();
//				Date d = (Date) obj[1];
//                row.put("agent_name",String.valueOf(obj[0]));
//                row.put("event_date", simple.format(d));
//                row.put("event_count", String.valueOf(obj[2]));
//                result3.add(row);
				
			    Map<String, Object> row = new HashMap<>();
			    String agentName1 = obj[0] != null ? String.valueOf(obj[0]) : "";
			    Date d = obj[1] != null ? (Date) obj[1] : null;
			    String eventCount = obj[2] != null ? String.valueOf(obj[2]) : "";

			    row.put("agent_name", agentName1);
			    row.put("event_date", d != null ? simple.format(d) : "");
			    row.put("event_count", eventCount);
			    result3.add(row);
			}
			
		       Map<String, List<Map<String, Object>>> groupedResult = groupByAgentName(result3);

		       Map<String, Map<String, List<Object>>> formattedResult = formatResult(groupedResult);
		
			main1.put("GraphData", formattedResult);
			main1.put("TableData", main1Array);
			
			totalData.put("totalData","");
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		
		log.info(" Exit from agentDownEvents");
		return main1;
	}



	@Override
	public JSONObject networkDownEvents(String noOfDays, String noOfRecords) 
	{
		log.info(" Inside EventViewerByDate method ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		List<Object[]> resultList1 = new ArrayList<Object[]>();
		List<Object[]> resultList2 = new ArrayList<Object[]>();
		List<String> agentName = new ArrayList<String>();
		Session session = null;
		
		Query query = null; 
		Query query1=null;
		Query query2=null;
		Query query3=null;
		
		String sql="";
		String sql1="";
		String sql2="";
		String sql3="";
		JSONObject totalData = new JSONObject();
		JSONArray mainObj = new JSONArray();
		JSONArray AgentName = new JSONArray(); 
		JSONArray product = new JSONArray();
		JSONArray EventCount = new JSONArray();
		JSONObject main1 = new JSONObject();
		JSONObject ajent = new JSONObject();
		JSONArray main1Array = new JSONArray();
		
		int thisMuchRecords= Integer.valueOf(noOfRecords);

		Long days = Long.valueOf(noOfDays);
		
		String format = "d MMM yyyy";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		
		 product.add("Date");
		 AgentName.add("AgentName");
		 EventCount.add("EventCount");
		 
		try {

			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = newEndDate.minusDays(days-1);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql2="select AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN,sum(EVENT_COUNT) as totalEventCount from NETWORK_DOWN_EVENT where EVENT_DATE between :startDate and :endDate group by AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN order by totalEventCount desc"; // fetch first :thisMuchRecords rows only 
		
			query2 = session.createQuery(sql2);
			
			query2.setParameter("startDate", formattedStartDate);
			query2.setParameter("endDate", formattedEndDate);
			
			query2.setMaxResults(thisMuchRecords);
			
			resultList2 = query2.getResultList();

			for (Object[] obj2 : resultList2) 
			{
				JSONArray tableData = new JSONArray();

				tableData.add(obj2[0] != null ? String.valueOf(obj2[0]) : ""); // agentName
				tableData.add(obj2[1] != null ? String.valueOf(obj2[1]) : ""); // eventport
				tableData.add(obj2[2] != null ? String.valueOf(obj2[2]) : ""); // eventIp
				tableData.add(obj2[3] != null ? String.valueOf(obj2[3]) : ""); // sum of eventCount

				main1Array.add(tableData);
			}
			
			sql1 = "select AGENT_NAME,sum(EVENT_COUNT) as totalEventCount from NETWORK_DOWN_EVENT where EVENT_DATE between :startDate and :endDate group by AGENT_NAME order by totalEventCount desc ";//fetch first :thisMuchRecords rows only 

			query1 = session.createQuery(sql1);

			query1.setParameter("startDate", formattedStartDate);
			query1.setParameter("endDate", formattedEndDate);
			
			query1.setMaxResults(thisMuchRecords);
			
			resultList1 = query1.getResultList();

			for (Object[] o : resultList1) {
				agentName.add(o[0] != null ? String.valueOf(o[0]) : "");
			}

			sql = "select AGENT_NAME,EVENT_DATE,EVENT_COUNT from NETWORK_DOWN_EVENT where AGENT_NAME in (:agentName) and EVENT_DATE between :startDate and :endDate order by EVENT_DATE desc";
			
			query = session.createQuery(sql); // , EVENT_VIEWER.class);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("agentName", agentName);

			resultList = query.getResultList();
			
			 List<Map<String, Object>> result3 = new ArrayList<>();
			for(Object[] obj : resultList) 
			{
				
//				Map<String, Object> row = new HashMap<>();
//				Date d = (Date) obj[1];
//                row.put("agent_name",String.valueOf(obj[0]));
//                row.put("event_date", simple.format(d));
//                row.put("event_count", String.valueOf(obj[2]));
//                result3.add(row);
				  Map<String, Object> row = new HashMap<>();

				    String agentName1 = obj[0] != null ? String.valueOf(obj[0]) : "";
				    Date d = obj[1] != null ? (Date) obj[1] : null;
				    String eventDate = d != null ? simple.format(d) : "";
				    String eventCount = obj[2] != null ? String.valueOf(obj[2]) : "";

				    row.put("agent_name", agentName1);
				    row.put("event_date", eventDate);
				    row.put("event_count", eventCount);

				    result3.add(row);
			}
			
		       Map<String, List<Map<String, Object>>> groupedResult = groupByAgentName(result3);

		       Map<String, Map<String, List<Object>>> formattedResult = formatResult(groupedResult);
		
			main1.put("GraphData", formattedResult);
			main1.put("TableData", main1Array);
			
			totalData.put("totalData","");
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		log.info(" Exit from networkDownEvents method ");
		return main1;
	}

    
    private static Map<String, List<Map<String, Object>>> groupByAgentName(List<Map<String, Object>> dataList) {
        Map<String, List<Map<String, Object>>> groupedResult = new LinkedHashMap<>();

        for (Map<String, Object> row : dataList) {
            String agentName = (String) row.get("agent_name");
            groupedResult.computeIfAbsent(agentName, k -> new ArrayList<>()).add(row);
        }

        return groupedResult;
    }
    
    
    private static JSONObject formatResult(Map<String, List<Map<String, Object>>> groupedResult) {
        JSONObject formattedResult = new JSONObject();

        for (Map.Entry<String, List<Map<String, Object>>> entry : groupedResult.entrySet()) {
            String agentName = entry.getKey();
            List<Map<String, Object>> events = entry.getValue();

            JSONArray eventCountArray = new JSONArray();
            JSONArray eventDateArray = new JSONArray();

            for (Map<String, Object> event : events) {
                eventCountArray.add(event.get("event_count"));
                eventDateArray.add(event.get("event_date"));
            }

            JSONObject agentData = new JSONObject();
            agentData.put("eventCount", eventCountArray);
            agentData.put("eventDate", eventDateArray);

            formattedResult.put(agentName, agentData);
        }

        return formattedResult;
    }



	@SuppressWarnings("unchecked")
	@Override
	public List<Object[]> EventViewerByDate(String noOfDays) 
	{
		log.info(" Inside EventViewerByDate method : ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		Session session = null;
		Query query = null;

		Long days = Long.valueOf(noOfDays);

		try 
		{
			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();// .minusDays(1);
			LocalDate newStartDate = newEndDate.minusDays(days - 1);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			query = session.createQuery("SELECT ev.EVENT_DATE,ev.ACTIVE_AGENT,ev.NETWORK_DOWN,ev.MACHINE_DOWN,ev.AGENT_DOWN, ev.INACTIVE_AGENT,ev.TOTAL_AGENT,ev.EVENT_DATE,ev.MONTH FROM EVENT_VIEWER ev WHERE ev.EVENT_DATE BETWEEN :startDate AND :endDate order by ev.EVENT_DATE desc "); // ,
																																																																			// EVENT_VIEWER.class);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			
			resultList = query.getResultList();
			
		} catch (Exception e) 
		{
			log.info("Exception : " + e);
		}
		log.info(" Exit from EventViewerByDate method List size : [" + resultList.size() + "]");
		return resultList;

	}



	@Override
	public List<Object[]>  EventViewerByRequest(String request)
	{
		log.info(" Inside EventViewerByRequest method ");
		Session session = null;
		Query query = null; 
		
		session = entityManager.unwrap(Session.class);
		String sql = "";
		
		List<Object[]> resultList = new ArrayList<Object[]>();
		
		try {
			
			LocalDate newEndDate = LocalDate.now(); 
			LocalDate newStartDate = null;
			
			if("90".equals(request)) 
			{
				 newStartDate = newEndDate.minusMonths(2);
			}
			
			else if("180".equals(request))  
			{
				newStartDate = newEndDate.minusMonths(5);
			}
			else if("360".equals(request)) 
			{
				newStartDate = newEndDate.minusMonths(11);
			}
	         
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

	        String formattedStartDateString = formatter.format(newStartDate);
	        String formattedEndDateString = formatter.format(newEndDate);

	        Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
	        Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
	        
	        sql="select MONTH,YEAR,sum(ACTIVE_AGENT),sum(NETWORK_DOWN),sum(MACHINE_DOWN),sum(AGENT_DOWN), sum(INACTIVE_AGENT),sum(TOTAL_AGENT) from EVENT_VIEWER where EVENT_DATE BETWEEN :startdate AND :enddate group by MONTH,YEAR order by YEAR desc,MONTH desc ";
	        
	            query = session.createQuery(sql); 
				query.setParameter("startdate",formattedStartDate);
				query.setParameter("enddate", formattedEndDate);

				resultList = query.getResultList();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from EventViewerByRequest List size :["+resultList.size()+"]");
		return resultList;

	}



	@Override
	public JSONObject machineDownEvent1(String noOfDays) {
		log.info(" Inside machineDownEvent1 method ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		Session session = null;
		Query query = null; //<EVENT_VIEWER> 
		Date sDate = null;
		Date eDate = null;
		
		JSONArray mainObj = new JSONArray();
		JSONArray ActiveAgent = new JSONArray(); // product Network Down Machine Down'
		JSONArray product = new JSONArray();
		JSONArray NetworkDown = new JSONArray();
		JSONArray MachineDow = new JSONArray();
		JSONArray totalAgent = new JSONArray();
		JSONArray inactiveAgentArray = new JSONArray();
		JSONArray agentDownArray = new JSONArray();
		JSONObject currentDateObject = new JSONObject();
		JSONObject pieChartData = new JSONObject(); 
		JSONObject main1 = new JSONObject();
		
		long activeAgentTotal = 0;
		long networkDownTotal = 0;
		long machineDownTotal = 0;
		long agentDownTotal = 0;
		long iactiveAgentTotal = 0;
		long totalAgentTotal = 0;
		Long days = Long.valueOf(noOfDays);
		
		String format = "d MMM";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		
		 product.add("product");
		 ActiveAgent.add("Active Agent");
		 NetworkDown.add("Network Down");
		 MachineDow.add("Machine Down");
		 totalAgent.add("Total Agent");
		 inactiveAgentArray.add("Inactive Agent");
		 agentDownArray.add("Agent Down");
		 
		try {
				session = entityManager.unwrap(Session.class);
			
				LocalDate newEndDate = LocalDate.now().minusDays(1);
		        LocalDate newStartDate = newEndDate.minusDays(days-1);
		        
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

		        String formattedStartDateString = formatter.format(newStartDate);
		        String formattedEndDateString = formatter.format(newEndDate);

		        Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
		        Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());


			query = session.createQuery("SELECT EVENT_DATE,AGENT_NAME,EVENT_COUNT FROM NETWORK_DOWN_EVENT WHERE EVENT_DATE BETWEEN :startDate AND :endDate order by EVENT_DATE desc "); //,	EVENT_VIEWER.class);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();
			
			for(Object [] obj :resultList) 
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
//				   activeAgentTotal += Integer.valueOf(String.valueOf(obj[1]));
//				   networkDownTotal  += Integer.valueOf(String.valueOf(obj[2]));
//				   machineDownTotal  += Integer.valueOf(String.valueOf(obj[3]));
//				   agentDownTotal  += Integer.valueOf(String.valueOf(obj[4]));
//				   iactiveAgentTotal  += Integer.valueOf(String.valueOf(obj[5]));
				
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
			 //  totalAgent.add(activeAgentTotal+networkDownTotal+machineDownTotal+agentDownTotal+iactiveAgentTotal);
			   
			   pieChartData.put("activeAgentTotal",activeAgentTotal);
			   pieChartData.put("networkDownTotal",networkDownTotal);
			   pieChartData.put("machineDownTotal",machineDownTotal);
			   pieChartData.put("agentDownTotal",agentDownTotal);
			   pieChartData.put("inactiveAgentTotal",iactiveAgentTotal);
			   pieChartData.put("totalAgentTotal", activeAgentTotal+networkDownTotal+machineDownTotal+agentDownTotal+iactiveAgentTotal);
			   
			   mainObj.add(product);
			   mainObj.add(ActiveAgent);
			   mainObj.add(NetworkDown);
			   mainObj.add(MachineDow);
			   mainObj.add(agentDownArray);
			   mainObj.add(inactiveAgentArray);
			   mainObj.add(totalAgent);
			   
			   main1.put("ToatalData", mainObj);
			   main1.put("pieChartData",pieChartData);
			   
		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from EventViewerByDate method ");
		return main1;
	
	}



	@Override
	public JSONObject networkDownEventsByMonths(String noOfDays, String noOfRecords) 
	{
		log.info(" Inside networkDownEventsByMonths method ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		List<Object[]> resultList1 = new ArrayList<Object[]>();
		List<Object[]> resultList2 = new ArrayList<Object[]>();
		List<String> agentName = new ArrayList<String>();
		Session session = null;
		Query query = null;
		Query query1=null;
		Query query2=null;
		String sql="";
		String sql1="";
		String sql2="";
		JSONObject totalData = new JSONObject();
		JSONArray mainObj = new JSONArray();
		JSONArray AgentName = new JSONArray();
		JSONArray product = new JSONArray();
		JSONArray EventCount = new JSONArray();
		JSONObject main1 = new JSONObject();
		JSONObject ajent = new JSONObject();
		JSONArray main1Array = new JSONArray();
		
		int thisMuchRecords= Integer.valueOf(noOfRecords);

		Long days = Long.valueOf(noOfDays);
		
		String format = "d MMM yyyy";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		
		 product.add("Date");
		 AgentName.add("AgentName");
		 EventCount.add("EventCount");
		 
		try {

			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate=null;
			
			if("90".equals(noOfDays)) {
			 newStartDate = newEndDate.minusMonths(2);
			}
			else if("180".equals(noOfDays)) {
			 newStartDate = newEndDate.minusMonths(5);
			}
			else if("360".equals(noOfDays)) {
				 newStartDate = newEndDate.minusMonths(11);
			}
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql2="select AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN,sum(EVENT_COUNT) as totalEventCount from NETWORK_DOWN_EVENT where EVENT_DATE between :startDate and :endDate group by AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN order by totalEventCount desc "; //fetch first :thisMuchRecords rows only ";
		
			query2 = session.createQuery(sql2);
			
			query2.setParameter("startDate", formattedStartDate);
			query2.setParameter("endDate", formattedEndDate);
			query2.setMaxResults(thisMuchRecords);
			resultList2 = query2.getResultList();

			for (Object[] obj2 : resultList2)
			{
				JSONArray tableData = new JSONArray();

				tableData.add(obj2[0] != null ? String.valueOf(obj2[0]) : ""); 
				tableData.add(obj2[3] != null ? String.valueOf(obj2[3]) : ""); 
				tableData.add(obj2[1] != null ? String.valueOf(obj2[1]) : ""); 
				tableData.add(obj2[2] != null ? String.valueOf(obj2[2]) : ""); 

				main1Array.add(tableData);
			}
			
			sql1 = "select AGENT_NAME,sum(EVENT_COUNT) as totalEventCount from NETWORK_DOWN_EVENT where EVENT_DATE between :startDate and :endDate group by AGENT_NAME order by totalEventCount desc ";

			query1 = session.createQuery(sql1);

			query1.setParameter("startDate", formattedStartDate);
			query1.setParameter("endDate", formattedEndDate);
			query1.setMaxResults(thisMuchRecords);
			resultList1 = query1.getResultList();

			for (Object[] o : resultList1) {
				agentName.add(o[0] != null ? String.valueOf(o[0]) : "");
			}
			
			sql="select MONTH,YEAR,sum(EVENT_COUNT), AGENT_NAME from NETWORK_DOWN_EVENT where AGENT_NAME in :agentName and EVENT_DATE BETWEEN :startDate and :endDate group by MONTH,YEAR,AGENT_NAME order by YEAR desc,MONTH desc  ";
			query = session.createSQLQuery(sql);
			
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("agentName", agentName);
			
			resultList = query.getResultList();
			
			 List<Map<String, Object>> result3 = new ArrayList<>();
			 
			for(Object[] obj : resultList) 
			{
				
//				Map<String, Object> row = new HashMap<>();
//				
//                row.put("event_date", Utils.getNameOfMonth(String.valueOf(obj[0]))+" "+String.valueOf(obj[1]));
//                row.put("event_count", String.valueOf(obj[2]));
//                row.put("agent_name",String.valueOf(obj[3]));
//                result3.add(row);
				 Map<String, Object> row = new HashMap<>();

				    String monthName = obj[0] != null ? Utils.getNameOfMonth(String.valueOf(obj[0])) : "";
				    String dayOfMonth = obj[1] != null ? String.valueOf(obj[1]) : "";
				    String eventCount = obj[2] != null ? String.valueOf(obj[2]) : "";
				    String agentName1 = obj[3] != null ? String.valueOf(obj[3]) : "";

				    String eventDate = monthName + " " + dayOfMonth;

				    row.put("event_date", eventDate);
				    row.put("event_count", eventCount);
				    row.put("agent_name", agentName1);
				    result3.add(row);
			}
			
		       Map<String, List<Map<String, Object>>> groupedResult = groupByAgentName(result3);

		        Map<String, Map<String, List<Object>>> formattedResult = formatResult(groupedResult);
		        
		
			main1.put("GraphData", formattedResult);
			main1.put("TableData", main1Array);
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		log.info(" Exit from networkDownEventsByMonths method ");
		return main1;
	}



	@Override
	public JSONObject networkDownEventsByAgent(String agentName, String noOfDays) 
	{
		log.info(" Inside networkDownEventsByAgent method  : ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		List<FTP_AGENT_CONNECTIVITY_DTL> lst = new ArrayList<FTP_AGENT_CONNECTIVITY_DTL>();		
		Session session = null;

		Query query = null;
		String sql = "";
		Long days = Long.valueOf(noOfDays);

		String format = "d MMM yyyy";
		String format1 = "HH:mm:ss a";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		SimpleDateFormat simple1 = new SimpleDateFormat(format1);
		DashBoardDaoImpl dash = new DashBoardDaoImpl(); 
		JSONObject main= new JSONObject();
		
		try {
		
			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = newEndDate.minusDays(days - 1);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			sql = "SELECT name,event_date,event_type FROM ftp_agent_connectivity_dtl where name=:name and event_date between :startDate and :endDate group by event_date,name,event_type order by event_date desc";

			query = session.createSQLQuery(sql);
			query.setParameter("name", agentName);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList=query.getResultList();
			
			List<Map<String, Object>> result3 = new ArrayList<>();
			Map<Object, List<Map<String, Object>>> groupedResult = null;
			for(Object [] obj:resultList) 
			{
				Map<String, Object> row = new HashMap<>();
				Date d = (Date) obj[1];
                row.put("event_date",String.valueOf(simple.format(d)));
                row.put("eventType", String.valueOf(obj[2]));
                row.put("eventTime", String.valueOf(simple1.format(d)));
                row.put("agent_name", String.valueOf(obj[0]));
                result3.add(row);
			}
		        
		        main.put("Data",result3);
		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from networkDownEventsByAgent method ");
		
		return main;
	}



	@Override
	public JSONObject agentDownBYMonth(String noOfDays, String noOfRecords) 
	{
		log.info(" Inside agentDownBYMonth method  : ");
		
		Map<String, List<Object[]>> map = new HashMap<String,List<Object[]>>();
		
		List<Object[]> resultList = new ArrayList<Object[]>();
		List<Object[]> resultList1 = new ArrayList<Object[]>();
		List<Object[]> resultList2 = new ArrayList<Object[]>();
		List<String> agentName = new ArrayList<String>();
		Session session = null;
		Query query = null; //<EVENT_VIEWER> 
		Query query1=null;
		Query query2=null;
		String sql="";
		String sql1="";
		String sql2="";
		JSONObject totalData = new JSONObject();
		JSONArray mainObj = new JSONArray();
		JSONArray AgentName = new JSONArray(); // product Network Down Machine Down'
		JSONArray product = new JSONArray();
		JSONArray EventCount = new JSONArray();
		JSONObject main1 = new JSONObject();
		JSONObject ajent = new JSONObject();
		JSONArray main1Array = new JSONArray();
		
		int thisMuchRecords= Integer.valueOf(noOfRecords);

		Long days = Long.valueOf(noOfDays);
		
		String format = "d MMM yyyy";
		SimpleDateFormat simple = new SimpleDateFormat(format);
		
		 product.add("Date");
		 AgentName.add("AgentName");
		 EventCount.add("EventCount");
		 
		try {

			session = entityManager.unwrap(Session.class);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate=null;
			
			if("90".equals(noOfDays)) {
			 newStartDate = newEndDate.minusMonths(2);
			}
			else if("180".equals(noOfDays)) {
			 newStartDate = newEndDate.minusMonths(5);
			}
			else if("360".equals(noOfDays)) {
				 newStartDate = newEndDate.minusMonths(11);
			}
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql2="select AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN,sum(EVENT_COUNT) as totalEventCount from AGENT_DOWN where EVENT_DATE between :startDate and :endDate group by AGENT_NAME,AGENT_PORT,AGENT_IP_FQDN order by totalEventCount desc "; //fetch first :thisMuchRecords rows only ";
		
			query2 = session.createQuery(sql2);
			
			query2.setParameter("startDate", formattedStartDate);
			query2.setParameter("endDate", formattedEndDate);
			query2.setMaxResults(thisMuchRecords);
			resultList2 = query2.getResultList();

			for (Object[] obj2 : resultList2) {

				JSONArray tableData = new JSONArray();

				tableData.add(obj2[0] != null ? String.valueOf(obj2[0]) : ""); 
				tableData.add(obj2[3] != null ? String.valueOf(obj2[3]) : ""); 
				tableData.add(obj2[1] != null ? String.valueOf(obj2[1]) : ""); 
				tableData.add(obj2[2] != null ? String.valueOf(obj2[2]) : ""); 

				main1Array.add(tableData);
			}
			
			sql1 = "select AGENT_NAME,sum(EVENT_COUNT) as totalEventCount from AGENT_DOWN where EVENT_DATE between :startDate and :endDate group by AGENT_NAME order by totalEventCount desc ";

			query1 = session.createQuery(sql1);

			query1.setParameter("startDate", formattedStartDate);
			query1.setParameter("endDate", formattedEndDate);
			query1.setMaxResults(thisMuchRecords);
			resultList1 = query1.getResultList();

			for (Object[] o : resultList1) {
//				agentName.add(String.valueOf(o[0]));
			    agentName.add(o[0] != null ? String.valueOf(o[0]) : "");

			}
			
			sql="select MONTH,YEAR,sum(EVENT_COUNT), AGENT_NAME from AGENT_DOWN where AGENT_NAME in :agentName and EVENT_DATE BETWEEN :startDate and :endDate group by MONTH,YEAR,AGENT_NAME order by YEAR desc,MONTH desc  ";
			query = session.createSQLQuery(sql);
			
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("agentName", agentName);
			
			resultList = query.getResultList();
			
			 List<Map<String, Object>> result3 = new ArrayList<>();
			 
			for(Object[] obj : resultList) 
			{
				
//				Map<String, Object> row = new HashMap<>();
//				
//                row.put("event_date", Utils.getNameOfMonth(String.valueOf(obj[0]))+" "+String.valueOf(obj[1]));
//                row.put("event_count", String.valueOf(obj[2]));
//                row.put("agent_name",String.valueOf(obj[3]));
//                result3.add(row);
			    Map<String, Object> row = new HashMap<>();

			    String monthName = obj[0] != null ? Utils.getNameOfMonth(String.valueOf(obj[0])) : "";
			    String dayOfMonth = obj[1] != null ? String.valueOf(obj[1]) : "";
			    String eventCount = obj[2] != null ? String.valueOf(obj[2]) : "";
			    String agentName1 = obj[3] != null ? String.valueOf(obj[3]) : "";

			    String eventDate = monthName + " " + dayOfMonth;

			    row.put("event_date", eventDate);
			    row.put("event_count", eventCount);
			    row.put("agent_name", agentName1);
			    result3.add(row);
			}
			
		       Map<String, List<Map<String, Object>>> groupedResult = groupByAgentName(result3);

		        Map<String, Map<String, List<Object>>> formattedResult = formatResult(groupedResult);
		        
		
			main1.put("GraphData", formattedResult);
			main1.put("TableData", main1Array);
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		log.info(" Exit from agentDownBYMonth method ");
		return main1;
	}

}
