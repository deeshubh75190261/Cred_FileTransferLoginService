package com.credentek.fantailpm.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailpm.Service.PendingFilesService;

import net.sf.json.JSONObject;

@RestController
public class PendingFilesController {

	public static final Logger log = LoggerFactory.getLogger(PendingFilesController.class);

	@Autowired
	PendingFilesService pendingFilesService;

	@PostMapping("/getAllAgentPendingFilesCountOnStatus")
	public ResponseEntity<JSONObject> getAgentPendingFilesDetails(@RequestBody Map<String,String> map) {
		log.info("Inside getAgentPendingFilesDetails :");
		JSONObject pendingFilesDatails = new JSONObject();
		String days = map.get("noOfDays");
		try {
			
			pendingFilesDatails = pendingFilesService.getPendingFilesCountOfAgentOnStatus(days);

		} catch (Exception ex) {
			log.error("Error in getAgentPendingFilesDetails : ", ex);
		}

		return new ResponseEntity<JSONObject>(pendingFilesDatails, HttpStatus.OK);
	}
	
	@PostMapping("/getAgentDetailsByDateAndStatus")
	public ResponseEntity<JSONObject> getAgentDetaisOnStatus(@RequestBody Map<String,String> map) {
		log.info("Inside getAgentPendingFilesDetails1 :");
		JSONObject pendingFilesDatails = new JSONObject();
		String days = map.get("noOfDays");
		String status = map.get("status");
		String agentName = map.get("agentName");
		try {
			
			pendingFilesDatails = pendingFilesService.getAgentDetaisOnStatus(days,status,agentName);

		} catch (Exception ex) {
			log.error("Error in getAgentPendingFilesDetails1 : ", ex);
		}

		return new ResponseEntity<JSONObject>(pendingFilesDatails, HttpStatus.OK);
	}
	
}
