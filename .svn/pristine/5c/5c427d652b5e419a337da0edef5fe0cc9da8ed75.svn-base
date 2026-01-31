package com.credentek.fantailpm.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailpm.Service.DashBoardService;
import com.credentek.fantailpm.model.DashBoardModel;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@RestController
@CrossOrigin("*")
public class DashBoardController {
	
	@Autowired 
	DashBoardService dashBaordService;
	
	public static final Logger log = LoggerFactory.getLogger(DashBoardController.class);	
	
	@PostMapping("/eventlist")
	public ResponseEntity<JSONArray> get(@RequestBody DashBoardModel dashBoar )
	{
		log.info("Inside method of DashboardController :");
		JSONArray mainObj = new JSONArray();
		try 
		{
			mainObj= dashBaordService.getList(dashBoar);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from method of DashboardController :");
		return new ResponseEntity<JSONArray>(mainObj,HttpStatus.OK);
	}
	
	@PostMapping("/eventViewer")
	public ResponseEntity<JSONObject> eventViewer()
	{
		log.info("Inside eventViewer method ");
		JSONObject mainObj = new JSONObject();
		try 
		{
			mainObj= dashBaordService.evetViewer();
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from eventViewer method ");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	}
	
	@PostMapping("/agentDownEvents")
	public ResponseEntity<JSONObject> agentDownEvents(@RequestBody Map<String,String> map)
	{
		log.info("Inside agentDownEvents method ");
		JSONObject mainObj = new JSONObject();
		String days = map.get("noOfDays");
		String noOfRecords = map.get("noOfRecords");
		try 
		{
			mainObj= dashBaordService.agentDownEvents(days,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from agentDownEvents method ");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	}
	
	@PostMapping("/networkDownEvents")
	public ResponseEntity<JSONObject> networkDownEvents(@RequestBody Map<String,String> map)
	{
		log.info("Inside networkDownEvents method ");
		JSONObject mainObj = new JSONObject();
		String days = map.get("noOfDays");
		String noOfRecords = map.get("noOfRecords");
		try 
		{
			mainObj= dashBaordService.networkDownEvents(days,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from networkDownEvents method ");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	}
	
	
	@PostMapping("/byDate")
	public ResponseEntity<JSONObject> byDate(@RequestBody Map<String,String> map)
	{
		String days = map.get("noOfDays");
		
		JSONObject k = dashBaordService.byDate(days);
		
		return new ResponseEntity<JSONObject>(k,HttpStatus.OK);
	}
	
	@PostMapping("/eventByRequest")
	public ResponseEntity<JSONObject> EventViewerByRequest(@RequestBody Map<String,String> map)
	{
		String days = map.get("noOfDays");
		
		JSONObject k = dashBaordService.EventViewerByRequest(days);
		
		return new ResponseEntity<JSONObject>(k,HttpStatus.OK);
	}
	
	@PostMapping("/machineDownEvent1")
	public ResponseEntity<JSONObject> machineDownEvent1(@RequestBody Map<String,String> map)
	{
		String days = map.get("noOfDays");
		
		JSONObject k = dashBaordService.machineDownEvent1(days);
		
		return new ResponseEntity<JSONObject>(k,HttpStatus.OK);
	}
	
	@PostMapping("/networkDownEventsByMonths")
	public ResponseEntity<JSONObject> networkDownEventsByMonths(@RequestBody Map<String,String> map)
	{
		log.info("Inside networkDownEventsByMonths method ");
		JSONObject mainObj = new JSONObject();
		String days = map.get("noOfDays");
		String noOfRecords = map.get("noOfRecords");
		try 
		{
			mainObj= dashBaordService.networkDownEventsByMonths(days,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from networkDownEventsByMonths method ");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	}
	
	@PostMapping("/networkDownEventsByAgent")
	public ResponseEntity<JSONObject> networkDownEventsByAgent(@RequestBody Map<String,String> map)
	{
		log.info("Inside networkDownEventsByAgent method :");
		JSONObject mainObj = new JSONObject();
		String days = map.get("noOfDays");
		String agentName = map.get("agentName");
		try 
		{
			mainObj= dashBaordService.networkDownEventsByAgent(agentName,days);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from networkDownEventsByAgent method :");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	}
	
	@PostMapping("/agentDownBYMonth")
	public ResponseEntity<JSONObject> agentDownBYMonth(@RequestBody Map<String,String> map)
	{
		log.info("Inside agentDownBYMonth method :");
		JSONObject mainObj = new JSONObject();
		String days = map.get("noOfDays");
		String noOfRecords = map.get("noOfRecords");
		try 
		{
			mainObj= dashBaordService.agentDownBYMonth(days,noOfRecords);
		}catch(Exception e) 
		{
			log.info("Exception :" + e);
		}
		log.info("Exit from agentDownBYMonth method :");
		return new ResponseEntity<JSONObject>(mainObj,HttpStatus.OK);
	
	}

}
