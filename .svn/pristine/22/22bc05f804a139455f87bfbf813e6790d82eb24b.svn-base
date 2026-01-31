package com.credentek.fantailpm.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailpm.Entity.FTP_PRISM_DASHBOARD_DTL;
import com.credentek.fantailpm.Service.DashService;
import com.credentek.fantailpm.model.Ftp_Agent_HeartBeat_AuditTrail;

import net.sf.json.JSONObject;

@RestController
@CrossOrigin("*")
public class DashController {

	public static final Logger log = LoggerFactory.getLogger(DashController.class);
	
	@Autowired
	private DashService dashService;

	@PostMapping("/sphereDataSet")
	public ResponseEntity<JSONObject> sphereDataSet() {
		log.info("Inside method sphereDataSet");
		JSONObject mainObj = new JSONObject();
		try {
			mainObj = dashService.sphereDataSet();
		} catch (Exception e) {
			log.info("Exception :" + e);
		}
		log.info("Exit from method of sphereDataSet");
		return new ResponseEntity<JSONObject>(mainObj, HttpStatus.OK);
	}

	@PostMapping("/AllData")
	public ResponseEntity<List<FTP_PRISM_DASHBOARD_DTL>> getAllData() {
		log.info("Inside method getAllData:");
		List<FTP_PRISM_DASHBOARD_DTL> mainObj = new ArrayList<FTP_PRISM_DASHBOARD_DTL>();
		try {
			mainObj = dashService.getAllData();
		} catch (Exception e) {
			log.info("Exception :" + e);
		}
		log.info("Exit from method getAllData:");
		return new ResponseEntity<List<FTP_PRISM_DASHBOARD_DTL>>(mainObj, HttpStatus.OK);
	}

	@PostMapping("/getMachineNameLst")
	public ResponseEntity<List<String>> getMachineNameList() {
		log.info("Inside method getMachineNameList:");
		List<String> mainObj = new ArrayList<>();
		try {
			mainObj = dashService.getMachineNameList();
		} catch (Exception e) {
			log.info("Exception :" + e);
		}
		log.info("Exit from method getMachineNameList:");
		return new ResponseEntity<List<String>>(mainObj, HttpStatus.OK);
	}

	@PostMapping("/agentStackData")
	public ResponseEntity<JSONObject> StackLine(@RequestBody Ftp_Agent_HeartBeat_AuditTrail faha) {
		log.info("Inside method StackLine:");
		JSONObject mainObj = new JSONObject();
		try {
			mainObj = dashService.StackLine(faha);
		} catch (Exception e) {
			log.info("Exception :" + e);
		}
		log.info("Exit from method StackLine:");
		return new ResponseEntity<JSONObject>(mainObj, HttpStatus.OK);
	}

}
