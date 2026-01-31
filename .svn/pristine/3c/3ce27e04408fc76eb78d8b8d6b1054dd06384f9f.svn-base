package com.credentek.fantailpm.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailpm.dao.PendingFilesDao;

import net.sf.json.JSONObject;

@Service
public class PendingFilesService {

	protected Logger log = LoggerFactory.getLogger(PendingFilesService.class);

	@Autowired
	PendingFilesDao pendingFilesDao;

	public JSONObject getPendingFilesCountOfAgentOnStatus(String days) {

		log.info("Inside getPendingFilesOnAgent : ");
		JSONObject pendingFilesDatails = new JSONObject();
		try {

			pendingFilesDatails = pendingFilesDao.getPendingFilesOnAgentOnStatus(days);

		} catch (Exception e) {
			log.error("Error in getPendingFilesOnAgent : ", e);
		}

		return pendingFilesDatails;
	}

	public JSONObject getAgentDetaisOnStatus(String noOfDays, String status,String agentName) {

		log.info("Inside getPendingFilesOnAgent : ");
		JSONObject pendingFilesDatails = new JSONObject();
		try {

			pendingFilesDatails = pendingFilesDao.getAgentDetailsOnStatus(noOfDays, status, agentName);

		} catch (Exception e) {
			log.error("Error in getPendingFilesOnAgent : ", e);
		}

		return pendingFilesDatails;
	}

	
}
