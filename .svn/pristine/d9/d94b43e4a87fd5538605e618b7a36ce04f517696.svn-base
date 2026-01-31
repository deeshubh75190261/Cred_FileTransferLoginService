package com.credentek.fantailpm.dao;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailpm.Entity.FTP_AGENT_HEARTBEATS_AUDIT_TRIAL;
import com.credentek.fantailpm.Entity.FTP_AGENT_MST;
import com.credentek.fantailpm.Entity.FTP_PRISM_DASHBOARD_DTL;
import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.controller.UserLoginController;

@Service
@Transactional
public class DashDaoImpl implements DashDao {
	@PersistenceContext
	EntityManager entityManager;

	public static final Logger log = LoggerFactory.getLogger(DashDaoImpl.class);
	@SuppressWarnings("unchecked")
	@Override
	public List<FTP_PRISM_DASHBOARD_DTL> getsphereDataSetlst() {

		log.info("Inside getsphereDataSetlst Method: ");
		List<FTP_PRISM_DASHBOARD_DTL> resultList = new ArrayList<FTP_PRISM_DASHBOARD_DTL>();

		Session session = null;
		@SuppressWarnings("rawtypes")
		Query query = null;
		try {

			session = entityManager.unwrap(Session.class);

			query = session.createQuery("from FTP_PRISM_DASHBOARD_DTL where INSTRUCTION_ID='1'");
			// query.setParameter("instructionId", instructionId);

			resultList = query.getResultList();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info("Exit getsphereDataSetlst Method: ");

		return resultList;

	}

	public String getReliability(String reliability) {

		String value = "";
		try {
			Long reliabilityValue = Long.parseLong(reliability);
			if (reliabilityValue >= 1 && reliabilityValue <= 11) {
				value = "0.01";
				return value;
			} else if (reliabilityValue >= 12 && reliabilityValue <= 22) {

				value = "0.02";
				return value;
			}

			else if (reliabilityValue >= 23 && reliabilityValue <= 33) {

				value = "0.03";
				return value;
			} else if (reliabilityValue >= 34 && reliabilityValue <= 44) {

				value = "0.04";
				return value;
			} else if (reliabilityValue >= 45 && reliabilityValue <= 55) {

				value = "0.05";
				return value;
			} else if (reliabilityValue >= 56 && reliabilityValue <= 66) {

				value = "0.06";
				return value;
			} else if (reliabilityValue >= 67 && reliabilityValue <= 77) {

				value = "0.07";
				return value;
			} else if (reliabilityValue >= 78 && reliabilityValue <= 88) {

				value = "0.08";
				return value;
			} else if (reliabilityValue >= 89 && reliabilityValue <= 100) {

				value = "0.09";
				return value;
			}

		} catch (NumberFormatException e) {

			return "Data Not Found";
		}
		return value;

	}

	public String getVolume(String volume) {

		String value = "";
		try {
			Long volumeValues = Long.parseLong(volume);
			if (volumeValues >= 1 && volumeValues <= 10) {
				value = "0.1";

				return value;
			} else if (volumeValues >= 11 && volumeValues <= 20) {

				value = "0.2";
				return value;
			}

			else if (volumeValues >= 21 && volumeValues <= 30) {

				value = "0.3";
				return value;
			} else if (volumeValues >= 31 && volumeValues <= 40) {

				value = "0.4";
				return value;
			} else if (volumeValues >= 41 && volumeValues <= 50) {

				value = "0.5";
				return value;
			} else if (volumeValues >= 51 && volumeValues <= 60) {

				value = "0.6";
				return value;
			} else if (volumeValues >= 61 && volumeValues <= 70) {

				value = "0.7";
				return value;
			} else if (volumeValues >= 71 && volumeValues <= 80) {

				value = "0.8";
				return value;
			} else if (volumeValues >= 81 && volumeValues <= 90) {

				value = "0.9";
				return value;
			} else if (volumeValues >= 91 && volumeValues <= 100) {

				value = "1.0";
				return value;
			}
		} catch (NumberFormatException e) {

			return "Data Not Found";
		}
		return value;

	}

	public String getSrcDstVolume(String volume) {
		log.info("Inside method getSrcDstVolume");
		String value = "";
		try {
			Long volumeValues = Long.parseLong(volume);
			if (volumeValues >= 0 && volumeValues <= 100) {
				value = "0.1";

				return value;
			} else if (volumeValues >= 101 && volumeValues <= 200) {

				value = "0.2";
				return value;
			}

			else if (volumeValues >= 201 && volumeValues <= 300) {

				value = "0.3";
				return value;
			} else if (volumeValues >= 301 && volumeValues <= 400) {

				value = "0.4";
				return value;
			} else if (volumeValues >= 401 && volumeValues <= 500) {

				value = "0.5";
				return value;
			} else if (volumeValues >= 501 && volumeValues <= 600) {

				value = "0.6";
				return value;
			} else if (volumeValues >= 601 && volumeValues <= 700) {

				value = "0.7";
				return value;
			} else if (volumeValues >= 701 && volumeValues <= 800) {

				value = "0.8";
				return value;
			} else if (volumeValues >= 801 && volumeValues <= 900) {

				value = "0.9";
				return value;
			} else if (volumeValues >= 901 && volumeValues <= 1000) {

				value = "1.0";
				return value;
			}
		} catch (NumberFormatException e) {

			return "Data Not Found";
		}
		return value;

	}

	public String getColor(double size) {
		log.info("Inside method getColor");
		String color = "";
		try {

			String sizerel = Double.toString(size);

			if ("0.01".equals(sizerel) || "0.02".equals(sizerel)) {
				color = "#65B741";

				return color;
			} else if ("0.03".equals(sizerel) || "0.04".equals(sizerel)) {
				color = "#FFA732";

				return color;
			} else if ("0.05".equals(sizerel) || "0.06".equals(sizerel)) {
				color = "#E55807";

				return color;
			}

			else if ("0.07".equals(sizerel) || "0.08".equals(sizerel)) {
				color = "#FE0000";

				return color;
			} else if ("0.09".equals(sizerel)) {
				color = "#7D0A0A";

				return color;
			}
		} catch (NumberFormatException e) {

			return "Data Not Found";
		}
		return color;

	}

	@Override
	public List<FTP_PRISM_DASHBOARD_DTL> getAllData() {
		log.info("Inside method of getAllData:");

		Session session = null;
		@SuppressWarnings("rawtypes")
		Query query = null;
		List<FTP_PRISM_DASHBOARD_DTL> resultList = new ArrayList<FTP_PRISM_DASHBOARD_DTL>();

		try {
			session = entityManager.unwrap(Session.class);

			query = session.createQuery("FROM FTP_PRISM_DASHBOARD_DTL");

			resultList = query.getResultList();

		} catch (Exception e) {
			log.error("Exception:", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method getAllData:");

		return resultList;
	}

	@Override
	public List<String> getMachineNameList() {
		log.info("Inside method of getMachineNameList:");

		Session session = null;

		List<String> resultList = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);

			String hql = "SELECT MACHINE_NAME FROM FTP_AGENT_HEARTBEATS_AUDIT_TRIAL";
			Query query = session.createQuery(hql);

			Set<String> uniqueMachineNames = new HashSet<>(query.getResultList());

			resultList = new ArrayList<>(uniqueMachineNames);

		} catch (Exception e) {
			log.error("Exception:", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method getMachineNameList:");

		return resultList;
	}

	@Override
	public String[] getDstNametLst(String machineName, int hour) {
		Session session = null;

		log.info("Inside method getDstNametLst");

		List<Long> resultlst = new ArrayList<>();
		String[] strArr = new String[hour];
		LocalDateTime currentDate = LocalDateTime.now();
		LocalDateTime differenceDate = null;

		session = entityManager.unwrap(Session.class);
		try {

			String hql1 = "SELECT COUNT(*) FROM FTP_SERVICE_REQUEST WHERE DEST_MACHINE_NAME=:machineName AND REQUEST_EXECUTION_TIME BETWEEN:startDate AND :endDate";
			Query query1 = session.createQuery(hql1);

			for (int i = 0; i < hour; i++) {

				if (differenceDate == null) {
					differenceDate = currentDate.minusHours(1);
				} else {
					currentDate = differenceDate;
					differenceDate = currentDate.minusHours(1);
				}

				Date currDate = Date.from(currentDate.atZone(ZoneId.systemDefault()).toInstant());

				Date diffDate = Date.from(differenceDate.atZone(ZoneId.systemDefault()).toInstant());

				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy hh:mm:ss a");

				String curDate = sdf.format(currDate);
				String difDate = sdf.format(diffDate);

				Date currDate1 = sdf.parse(curDate);
				Date diffDate1 = sdf.parse(difDate);

				query1.setParameter("startDate", diffDate1);
				query1.setParameter("endDate", currDate1);
				query1.setParameter("machineName", machineName);

				resultlst = query1.getResultList();

				strArr[i] = Utils.safeString(resultlst.get(0));
			}

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method getDstNametLst");

		return strArr;
	}

	@Override
	public String[] getSrcNametLst(String machineName, int hour) {
		Session session = null;

		LocalDateTime currentDate = LocalDateTime.now();
		LocalDateTime differenceDate = null;

		String[] strArr = new String[hour];

		log.info("Inside method getSrcNametLst");

		List<Long> resultlst = new ArrayList<>();
		session = entityManager.unwrap(Session.class);
		try {

			String hql1 = "SELECT COUNT(*) FROM FTP_SERVICE_REQUEST WHERE SOURCE_MACHINE_NAME=:machineName AND REQUEST_EXECUTION_TIME BETWEEN:startDate AND :endDate";
			Query query1 = session.createQuery(hql1);

			for (int i = 0; i < hour; i++) {

				if (differenceDate == null) {
					differenceDate = currentDate.minusHours(1);
				} else {
					currentDate = differenceDate;
					differenceDate = currentDate.minusHours(1);
				}

				Date currDate = Date.from(currentDate.atZone(ZoneId.systemDefault()).toInstant());

				Date diffDate = Date.from(differenceDate.atZone(ZoneId.systemDefault()).toInstant());

				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy hh:mm:ss a");

				String curDate = sdf.format(currDate);
				String difDate = sdf.format(diffDate);

				Date currDate1 = sdf.parse(curDate);
				Date diffDate1 = sdf.parse(difDate);

				query1.setParameter("startDate", diffDate1);
				query1.setParameter("endDate", currDate1);
				query1.setParameter("machineName", machineName);

				resultlst = query1.getResultList();

				strArr[i] = Utils.safeString(resultlst.get(0));
			}

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method getSrcNametLst");

		return strArr;
	}

	@SuppressWarnings("finally")
	@Override
	public List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> getByMachineNamelst(String machineName) {
		Session session = null;

		log.info("Inside method getByMachineNamelst");
		List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> resultList1 = new ArrayList<>();

		session = entityManager.unwrap(Session.class);
		try {
			String hql3 = "FROM FTP_AGENT_HEARTBEATS_AUDIT_TRIAL where MACHINE_NAME=:machineName";

			Query query3 = session.createQuery(hql3);
			query3.setParameter("machineName", machineName);

			resultList1 = query3.getResultList();

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
			log.info("Exit from method getByMachineNamelst");
			return resultList1;
		}

	}

	@SuppressWarnings("finally")
	@Override
	public List<FTP_AGENT_MST> getftpAgentMstList(String machineName) {
		Session session = null;

		log.info("Inside method getftpAgentMstList");
		List<FTP_AGENT_MST> resultList1 = new ArrayList<>();

		session = entityManager.unwrap(Session.class);
		try {
			String hql = "FROM FTP_AGENT_MST where MACHINE_NAME=:machineName";

			Query query = session.createQuery(hql);
			query.setParameter("machineName", machineName);

			resultList1 = query.getResultList();

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
			log.info("Exit from method getftpAgentMstList");
			return resultList1;
		}

	}

	@Override
	public List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> getFtpAgentHeartBeatlst(String machineName, Date startCurrDate, Date endTimeDiffDate) {
		Session session = null;

		log.info("Inside method getFtpAgentHeartBeatlst");

		List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> resultList = new ArrayList<>();

		session = entityManager.unwrap(Session.class);

		try {

          String hql = "FROM FTP_AGENT_HEARTBEATS_AUDIT_TRIAL where LAST_ACTIVE_DATE between :startDate and :endDate AND MACHINE_NAME=:machineName";
			//String hql = "SELECT SUM(TOTAL_RAM),SUM(LOAD_AVG_1),SUM(LOAD_AVG_2),SUM(LOAD_AVG_3) FROM FTP_AGENT_HEARTBEATS_AUDIT_TRIAL where LAST_ACTIVE_DATE between :startDate and :endDate AND MACHINE_NAME=:machineName";
			Query query = session.createQuery(hql);
			query.setParameter("startDate", startCurrDate);
			query.setParameter("endDate", endTimeDiffDate);
			query.setParameter("machineName", machineName);

			resultList = query.getResultList();

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method getFtpAgentHeartBeatlst");

		return resultList;

	}

	@Override
	public List<Double> findMinFreeRAM(String machineName, Date startCurrDate, Date endTimeDiffDate) {
		Session session = null;

		log.info("Inside method findMinFreeRAM");

		List<Double> resultList = new ArrayList<>();

		session = entityManager.unwrap(Session.class);

		try {

			String hql = "SELECT AVG(FREE_RAM) AS avg_free_ram FROM FTP_AGENT_HEARTBEATS_AUDIT_TRIAL where LAST_ACTIVE_DATE between :startDate and :endDate AND MACHINE_NAME=:machineName";
			Query query = session.createQuery(hql);
			query.setParameter("startDate", startCurrDate);
			query.setParameter("endDate", endTimeDiffDate);
			query.setParameter("machineName", machineName);

			resultList = query.getResultList();

		} catch (Exception e) {
			log.error("Exception:", e);

		} finally {
			if (session != null) {
				session.close();
			}
		}

		log.info("Exit from method findMinFreeRAM");

		return resultList;

	}



}
