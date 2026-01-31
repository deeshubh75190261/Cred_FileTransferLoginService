package com.credentek.fantailpm.dao;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.credentek.fantailpm.common.Utils;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Repository
@Transactional
public class PendingFilesDaoImpl implements PendingFilesDao {

	protected Logger log = LoggerFactory.getLogger(PendingFilesDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public JSONObject getPendingFilesOnAgentOnStatus(String noOfDays) {

		log.info("Insidse getPendingFilesOnAgentOnStatus : " + noOfDays);

		JSONObject allTypeList = new JSONObject();
		List<Object[]> resultList = new ArrayList<Object[]>();

		Map<String, List<Map<String, Object>>> groupedResults = new LinkedHashMap<>();

		JSONObject statusWiseList = new JSONObject();

		Map<String, List<String>> statusDateWiseCount = new LinkedHashMap<>();
		Map<String, List<String>> statusDateWiseAgentCount = new LinkedHashMap<>();

		Set<String> commonDateArray = new LinkedHashSet<>();
		Set<String> commonMonthArray = new TreeSet<>();

		Map<String, Integer> pendingDateWiseCount = new LinkedHashMap<>();
		List pendingArrayList = new ArrayList<String>();
		Map<String, Integer> pendingMonthWiseCount = new TreeMap<>();

		Map<String, Integer> successDateWiseCount = new LinkedHashMap<>();
		List successArrayList = new ArrayList<String>();
		Map<String, Integer> successMonthWiseCount = new TreeMap<>();

		Map<String, Integer> errorDateWiseCount = new LinkedHashMap<>();
		List errorArrayList = new ArrayList<String>();
		Map<String, Integer> errorMonthWiseCount = new TreeMap<>();

		Map<String, Integer> inprogressDateWiseCount = new LinkedHashMap<>();
		List inprogressArrayList = new ArrayList<String>();
		Map<String, Integer> inprogressMonthWiseCount = new TreeMap<>();

		Map<String, Map<String, String>> mapSuccessAgentCount = new LinkedHashMap<String, Map<String, String>>();
		Map<String, Map<String, String>> mapPendingAgentCount = new LinkedHashMap<String, Map<String, String>>();
		Map<String, Map<String, String>> mapErrorAgentCount = new LinkedHashMap<String, Map<String, String>>();
		Map<String, Map<String, String>> mapInprogressAgentCount = new LinkedHashMap<String, Map<String, String>>();

		try {
			resultList = pendingFilesByDate(noOfDays);

			Map<String, Integer> statusCounts = new HashMap<>();

			for (Object[] result : resultList) {
				String status = (String) result[5];
				if (!groupedResults.containsKey(status)) {
					groupedResults.put(status, new ArrayList<>());
					statusCounts.put(status, 1);
				} else {
					statusCounts.put(status, statusCounts.get(status) + 1);
				}

				Map<String, Object> fileDetails = new LinkedHashMap<>();
				fileDetails.put("agentName", result[0]);
				fileDetails.put("date", result[1]);
				fileDetails.put("fileName", result[2]);
				fileDetails.put("fileSize", result[3]);
				fileDetails.put("authStatus", result[4]);
				fileDetails.put("status", result[5]);
				fileDetails.put("directoryPath", result[6]);

				groupedResults.get(status).add(fileDetails);
				commonDateArray.add(Utils.toDatedd__MMM_YYYY(result[1].toString()));
				commonMonthArray.add(Utils.toDateMMM_YYYY(result[1].toString()));
			}

			for (Map.Entry<String, List<Map<String, Object>>> entry : groupedResults.entrySet()) {

				List<Map<String, Object>> files = entry.getValue();

				for (Map<String, Object> file : files) {

					if (file.get("status").equals("SUCCESS")) {
						if (!successDateWiseCount.containsKey(Utils.toDatedd__MMM_YYYY(file.get("date").toString()))) {
							successDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), 1);
						} else {
							successDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), successDateWiseCount.get(Utils.toDatedd__MMM_YYYY(file.get("date").toString())) + 1);
						}

						if (!successMonthWiseCount.containsKey(Utils.toDateMMM_YYYY(file.get("date").toString()))) {
							successMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), 1);
						} else {
							successMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), successMonthWiseCount.get(Utils.toDateMMM_YYYY(file.get("date").toString())) + 1);
						}

						if (!mapSuccessAgentCount.containsKey(file.get("agentName").toString())) {
							Map mpTemp = new HashMap<String, String>();
							mpTemp.put("NAME", file.get("agentName").toString());
							mpTemp.put("COUNT", "1");
							mapSuccessAgentCount.put(file.get("agentName").toString(), mpTemp);
						} else {

							Map mpExist = mapSuccessAgentCount.get(file.get("agentName").toString());
							mpExist.put("COUNT", Integer.parseInt(mpExist.get("COUNT").toString()) + 1);
							mapSuccessAgentCount.put(file.get("agentName").toString(), mpExist);
						}
					}

					if (file.get("status").equals("PENDING")) {
						if (Integer.parseInt(noOfDays) < 32) {
							if (!pendingDateWiseCount.containsKey(Utils.toDatedd__MMM_YYYY(file.get("date").toString()))) {
								pendingDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), 1);
							} else {
								pendingDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), pendingDateWiseCount.get(Utils.toDatedd__MMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						else {
							if (!pendingMonthWiseCount.containsKey(Utils.toDateMMM_YYYY(file.get("date").toString()))) {
								pendingMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), 1);
							} else {
								pendingMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), pendingMonthWiseCount.get(Utils.toDateMMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						if (!mapPendingAgentCount.containsKey(file.get("agentName").toString())) {
							Map mpTemp = new HashMap<String, String>();
							mpTemp.put("NAME", file.get("agentName").toString());
							mpTemp.put("COUNT", "1");
							mapPendingAgentCount.put(file.get("agentName").toString(), mpTemp);
						} else {

							Map mpExist = mapPendingAgentCount.get(file.get("agentName").toString());
							mpExist.put("COUNT", Integer.parseInt(mpExist.get("COUNT").toString()) + 1);
							mapPendingAgentCount.put(file.get("agentName").toString(), mpExist);
						}
					}

					if (file.get("status").equals("ERROR")) {
						if (Integer.parseInt(noOfDays) < 32) {
							if (!errorDateWiseCount.containsKey(Utils.toDatedd__MMM_YYYY(file.get("date").toString()))) {
								errorDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), 1);
							} else {
								errorDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), errorDateWiseCount.get(Utils.toDatedd__MMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						else {
							if (!errorMonthWiseCount.containsKey(Utils.toDateMMM_YYYY(file.get("date").toString()))) {
								errorMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), 1);
							} else {
								errorMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), errorMonthWiseCount.get(Utils.toDateMMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						if (!mapErrorAgentCount.containsKey(file.get("agentName").toString())) {
							Map mpTemp = new HashMap<String, String>();
							mpTemp.put("NAME", file.get("agentName").toString());
							mpTemp.put("COUNT", "1");
							mapErrorAgentCount.put(file.get("agentName").toString(), mpTemp);
						} else {

							Map mpExist = mapErrorAgentCount.get(file.get("agentName").toString());
							mpExist.put("COUNT", Integer.parseInt(mpExist.get("COUNT").toString()) + 1);
							mapErrorAgentCount.put(file.get("agentName").toString(), mpExist);
						}
					}

					if (file.get("status").equals("INPROGRESS")) {
						if (Integer.parseInt(noOfDays) < 32) {
							if (!inprogressDateWiseCount.containsKey(Utils.toDatedd__MMM_YYYY(file.get("date").toString()))) {
								inprogressDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), 1);
							} else {
								inprogressDateWiseCount.put(Utils.toDatedd__MMM_YYYY(file.get("date").toString()), inprogressDateWiseCount .get(Utils.toDatedd__MMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						else {
							if (!inprogressMonthWiseCount.containsKey(Utils.toDateMMM_YYYY(file.get("date").toString()))) {
								inprogressMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), 1);
							} else {
								inprogressMonthWiseCount.put(Utils.toDateMMM_YYYY(file.get("date").toString()), inprogressMonthWiseCount.get(Utils.toDateMMM_YYYY(file.get("date").toString())) + 1);
							}
						}

						if (!mapInprogressAgentCount.containsKey(file.get("agentName").toString())) {
							Map mpTemp = new HashMap<String, String>();
							mpTemp.put("NAME", file.get("agentName").toString());
							mpTemp.put("COUNT", "1");
							mapInprogressAgentCount.put(file.get("agentName").toString(), mpTemp);
						} else {

							Map mpExist = mapInprogressAgentCount.get(file.get("agentName").toString());
							mpExist.put("COUNT", Integer.parseInt(mpExist.get("COUNT").toString()) + 1);
							mapInprogressAgentCount.put(file.get("agentName").toString(), mpExist);

						}
					}
				}
			}

			for (String tempDate : commonDateArray) {
				if (!pendingDateWiseCount.containsKey(tempDate)) {
					pendingDateWiseCount.put(tempDate, 0);
				}
				if (!successDateWiseCount.containsKey(tempDate)) {
					successDateWiseCount.put(tempDate, 0);
				}
				if (!errorDateWiseCount.containsKey(tempDate)) {
					errorDateWiseCount.put(tempDate, 0);
				}
				if (!inprogressDateWiseCount.containsKey(tempDate)) {
					inprogressDateWiseCount.put(tempDate, 0);
				}
			}
			for (String tempMonth : commonMonthArray) {
				if (!pendingMonthWiseCount.containsKey(tempMonth)) {
					pendingMonthWiseCount.put(tempMonth, 0);
				}

				if (!successMonthWiseCount.containsKey(tempMonth)) {
					successMonthWiseCount.put(tempMonth, 0);
				}

				if (!errorMonthWiseCount.containsKey(tempMonth)) {
					errorMonthWiseCount.put(tempMonth, 0);
				}

				if (!inprogressMonthWiseCount.containsKey(tempMonth)) {
					inprogressMonthWiseCount.put(tempMonth, 0);
				}
			}

			if (Integer.parseInt(noOfDays) < 32) {
				pendingArrayList.add(commonDateArray);
				pendingArrayList.add(pendingDateWiseCount.values());
			} else {

				pendingMonthWiseCount = Utils.sortMapByMonthDescending(pendingMonthWiseCount);
				pendingArrayList.add(pendingMonthWiseCount.keySet());
				pendingArrayList.add(pendingMonthWiseCount.values());
			}

			if (Integer.parseInt(noOfDays) < 32) {
				successArrayList.add(commonDateArray);
				successArrayList.add(successDateWiseCount.values());

			} else {

				successMonthWiseCount = Utils.sortMapByMonthDescending(successMonthWiseCount);
				successArrayList.add(successMonthWiseCount.keySet());
				successArrayList.add(successMonthWiseCount.values());
			}

			if (Integer.parseInt(noOfDays) < 32) {
				errorArrayList.add(commonDateArray);
				errorArrayList.add(errorDateWiseCount.values());

			} else {

				errorMonthWiseCount = Utils.sortMapByMonthDescending(errorMonthWiseCount);
				errorArrayList.add(errorMonthWiseCount.keySet());
				errorArrayList.add(errorMonthWiseCount.values());
			}

			if (Integer.parseInt(noOfDays) < 32) {
				inprogressArrayList.add(commonDateArray);
				inprogressArrayList.add(inprogressDateWiseCount.values());

			} else {

				inprogressMonthWiseCount = Utils.sortMapByMonthDescending(inprogressMonthWiseCount);
				inprogressArrayList.add(inprogressMonthWiseCount.keySet());
				inprogressArrayList.add(inprogressMonthWiseCount.values());
			}

			successArrayList.add(mapSuccessAgentCount.values());
			pendingArrayList.add(mapPendingAgentCount.values());
			errorArrayList.add(mapErrorAgentCount.values());
			inprogressArrayList.add(mapInprogressAgentCount.values());

			statusDateWiseCount.put("SUCCESS", successArrayList);
			statusDateWiseCount.put("PENDING", pendingArrayList);
			statusDateWiseCount.put("ERROR", errorArrayList);
			statusDateWiseCount.put("INPROGRESS", inprogressArrayList);

			List successArrayAgentList = new ArrayList<String>();
			successArrayAgentList.add(mapSuccessAgentCount.values());

			List penArrayAgentList = new ArrayList<String>();
			penArrayAgentList.add(mapPendingAgentCount.values());

			List erroArrayAgentList = new ArrayList<String>();
			erroArrayAgentList.add(mapErrorAgentCount.values());

			List inproArrayAgentList = new ArrayList<String>();
			inproArrayAgentList.add(mapInprogressAgentCount.values());

			statusDateWiseAgentCount.put("SUCCESS", successArrayAgentList);
			statusDateWiseAgentCount.put("PENDING", penArrayAgentList);
			statusDateWiseAgentCount.put("ERROR", erroArrayAgentList);
			statusDateWiseAgentCount.put("INPROGRESS", inproArrayAgentList);

			statusWiseList.put("STATUS", statusCounts.keySet());
			statusWiseList.put("STATUS_COUNT", statusCounts.values());
			statusWiseList.put("STATUS_DATEWISE_COUNT", statusDateWiseCount);
			statusWiseList.put("STATUS_DATEWISE_AGENT_COUNT", statusDateWiseAgentCount);

			allTypeList.put("statusWiseList", statusWiseList);
			allTypeList.put("SUCCESS_AGENT", mapSuccessAgentCount.values());
			allTypeList.put("PENDING_AGENT", mapPendingAgentCount.values());
			allTypeList.put("ERROR_AGENT", mapErrorAgentCount.values());
			allTypeList.put("INPROGRESS_AGENT", mapInprogressAgentCount.values());

		} catch (Exception e) {
			log.error("", e);
		}

		return allTypeList;
	}

	public List<Object[]> pendingFilesByDate(String noOfDays) {
		
		log.info(" Inside pendingFilesByDate method : ");

		List<Object[]> resultList = new ArrayList<Object[]>();
		Session session = null;
		Query query = null;

		Long days = Long.valueOf(noOfDays);

		try {
			session = entityManager.unwrap(Session.class);
			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = null;

			if ("90".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(2);
			} else if ("180".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(5);
			} else if ("360".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(11);
			} else {
				newEndDate = LocalDate.now();
				newStartDate = newEndDate.minusDays(days - 1);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter) .atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter) .atStartOfDay(ZoneId.systemDefault()).toInstant());
			query = session.createQuery( "SELECT agentName, date, fileName, fileSize, authStatus, status, directoryPath FROM Ftp_Pending_File_Dtl WHERE date between :startDate and :endDate order by date desc"); 
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();			
			log.info("List size on input : " + resultList.size());

		} catch (Exception e) {
			log.info("Exception in pendingFilesByDate : " + e);
		}
		log.info(" Exit from EventViewerByDate method List size : [" + resultList.size() + "]");
		return resultList;

	}

	@Override
	public JSONObject getAgentDetailsOnStatus(String noOfDays, String inputStatus, String agentName) {

		log.info("Insidse getAgentDetailsOnStatus : " + noOfDays + " " + inputStatus + "  " + agentName);
		
		JSONObject agentDetailsOnStatus = new JSONObject();
		JSONArray agentDetailsStatusData = new JSONArray();
		Map<String, List<Map<String, Object>>> groupedResults = new HashMap<>();
		try {

			Session session = null;
			session = entityManager.unwrap(Session.class);
			Query query = null;
			String sql = null;
			List<Object[]> list = new ArrayList<>();

			Long days = Long.valueOf(noOfDays);

			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = newEndDate.minusDays(days - 1);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);
			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter) .atStartOfDay(ZoneId.systemDefault()).toInstant()); 
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter) .atStartOfDay(ZoneId.systemDefault()).toInstant());

			sql = "SELECT agentName, date, fileName, fileSize, authStatus, status, directoryPath FROM Ftp_Pending_File_Dtl WHERE status=:status AND agentName=:agentName AND date between :startDate and :endDate order by date";
			query = session.createQuery(sql);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("status", inputStatus);
			query.setParameter("agentName", agentName);
			list = query.getResultList();
			log.info("List size on status : " + list.size());


			for (Object[] result : list) {

				Map<String, Object> fileDetails = new LinkedHashMap<>();
				fileDetails.put("agentName", result[0]);
				fileDetails.put("date", Utils.toDatedd_MMM_YYYY(result[1].toString()));
				fileDetails.put("fileName", result[2]);
				fileDetails.put("fileSize", result[3]);
				fileDetails.put("authStatus", result[4]);
				fileDetails.put("status", result[5]);
				fileDetails.put("directoryPath", result[6]);

				agentDetailsStatusData.add(fileDetails);

			}
			agentDetailsOnStatus.put("AgentDetailsStatus", agentDetailsStatusData);

		} catch (Exception e) {
			log.error("Error in getAgentDetailsOnStatus : ", e);
		}

		return agentDetailsOnStatus;
	}

}
