package com.credentek.fantailpm.Service;

import java.text.DecimalFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.credentek.fantailpm.Entity.FTP_AGENT_HEARTBEATS_AUDIT_TRIAL;
import com.credentek.fantailpm.Entity.FTP_AGENT_MST;
import com.credentek.fantailpm.Entity.FTP_PRISM_DASHBOARD_DTL;
import com.credentek.fantailpm.dao.DashDao;
import com.credentek.fantailpm.model.Ftp_Agent_HeartBeat_AuditTrail;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Service
public class DashServiceImpl implements DashService {
	protected Logger log = LogManager.getLogger(DashServiceImpl.class);

	@Autowired
	private DashDao dashDao;

	@Override
	public List<FTP_PRISM_DASHBOARD_DTL> getAllData() {
		log.info(" Inside method getAllData : ");

		List<FTP_PRISM_DASHBOARD_DTL> resultlst = new ArrayList<FTP_PRISM_DASHBOARD_DTL>();

		try {
			resultlst = dashDao.getAllData();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from method getAllData : ");
		return resultlst;
	}

	@Override
	public List<String> getMachineNameList() {
		log.info(" Inside method getMachineNameList : ");
		List<String> resultlst = new ArrayList<>();

		try {
			resultlst = dashDao.getMachineNameList();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from method getMachineNameList : ");
		return resultlst;
	}

	@Override
	public JSONObject StackLine(Ftp_Agent_HeartBeat_AuditTrail faha) {

		log.info("Inside method StackLine [AgentName:" +faha.getMachineName()+"][Hours:" +faha.getHour()+"]");
		
		JSONObject maindata = new JSONObject();

		JSONArray arrayRAM = new JSONArray();

		String agentName = "";
		Integer agentPortNo = null;
		String networkType="";

		Double totalRAM = 0.0;
		Double freeRAM = 0.0;
		Integer totalNoCPU = 0;
		Long mobileNo = null;
		String outsideNetworkFlag = "";
		String agentID = "";
		String emailID = "";
		String emailCC = "";
		String fQDNName = "";
		String agentIpDR = "";
		String activeStatus = "";
		String agentOwner = "";
		String ipRegister = "";
		String agentMode = "";
		String machineIp = "";

		JSONObject sendjson = new JSONObject();
		JSONObject recievejson = new JSONObject();
		List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> resultList1 = new ArrayList<>();
		List<FTP_AGENT_MST> ftpAgentMstList = new ArrayList<>();
		List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> resullstdata = new ArrayList<>();
		List<Double> freeRAMlist = new ArrayList<>();
	

		JSONArray laodAvg1Array = new JSONArray();
		JSONArray laodAvg2Array = new JSONArray();
		JSONArray laodAvg3Array = new JSONArray();

		JSONObject dataRAM = new JSONObject();
		JSONObject dataAvg1load = new JSONObject();
		JSONObject dataAvg2load = new JSONObject();
		JSONObject dataAvg3load = new JSONObject();
		JSONObject freeRAMjson= new JSONObject();
		

		JSONObject data = new JSONObject();
		Integer loadAvg1 = 0;
		Integer loadAvg2 = 0;
		Integer loadAvg3 = 0;
		String noOfHour="";
		
		try {

			/*
			 * ........................................... Start for Data in
			 * Minutes,Hour,Day wise.................................................
			 */

			
			
			 noOfHour = String.valueOf(faha.getHour());
			
			if( (!"0".equals(noOfHour) && noOfHour!=null) && faha.getMachineName()!=null)
			{
				if ("1".equals(noOfHour)) {

					LocalDateTime currentDate = LocalDateTime.now();

					LocalDateTime startTime = currentDate.minusHours(1);
					
					
					Date startdt = Date.from(startTime.atZone(ZoneId.systemDefault()).toInstant());
					Date enddt = Date.from(currentDate.atZone(ZoneId.systemDefault()).toInstant());
					
					freeRAMlist = dashDao.findMinFreeRAM(faha.getMachineName(),startdt,enddt);

					for (Double result : freeRAMlist) {
						freeRAM = result != null ? result : 0.0;
					}

					LocalDateTime endTime = startTime.plusHours(1);

					Duration segmentDuration = Duration.between(startTime, endTime).dividedBy(7);

					for (int i = 0; i < 7; i++) {

						LocalDateTime segmentStart = startTime.minus(segmentDuration.multipliedBy(i + 1));
						LocalDateTime segmentEnd = endTime.minus(segmentDuration.multipliedBy(i));

						Date startDate = Date.from(segmentStart.atZone(ZoneId.systemDefault()).toInstant());
						Date endDate = Date.from(segmentEnd.atZone(ZoneId.systemDefault()).toInstant());
						
						resullstdata = dashDao.getFtpAgentHeartBeatlst(faha.getMachineName(),startDate,endDate);

						for (FTP_AGENT_HEARTBEATS_AUDIT_TRIAL ls : resullstdata) {

							totalRAM = ls.getTOTAL_RAM() != null ? ls.getTOTAL_RAM() : 0.0;
							loadAvg1 = ls.getLOAD_AVG_1() != null ? ls.getLOAD_AVG_1() : 0;
							loadAvg2 = ls.getLOAD_AVG_2() != null ? ls.getLOAD_AVG_2() : 0;
							loadAvg3 = ls.getLOAD_AVG_3() != null ? ls.getLOAD_AVG_3() : 0;

						}

						arrayRAM.add(totalRAM);
						dataRAM.put("dataDisplay", arrayRAM);
						dataRAM.put("x-axsis", "[1,5,10]");
						dataRAM.put("unit", "minutes");

						laodAvg1Array.add(loadAvg1);
						dataAvg1load.put("dataDisplay", laodAvg1Array);
						dataAvg1load.put("x-axsis", "[1,5,10]");
						dataAvg1load.put("unit", "minutes");

						laodAvg2Array.add(loadAvg2);
						dataAvg2load.put("dataDisplay", laodAvg2Array);
						dataAvg2load.put("x-axsis", "[1,5,10]");
						dataAvg2load.put("unit", "minutes");

						laodAvg3Array.add(loadAvg3);
						dataAvg3load.put("dataDisplay", laodAvg3Array);
						dataAvg3load.put("x-axsis", "[1,5,10]");
						dataAvg3load.put("unit", "minutes");

						data.put("RAM", dataRAM);
						data.put("LOAD1", dataAvg1load);
						data.put("LOAD2", dataAvg2load);
						data.put("LOAD3", dataAvg3load);

					}

				}

				else if ("6".equals(noOfHour) || "12".equals(noOfHour)) {

					LocalDateTime currentDate = LocalDateTime.now();

					LocalDateTime startTime = currentDate.minusHours(faha.getHour());
					
					Date startdt = Date.from(startTime.atZone(ZoneId.systemDefault()).toInstant());
					Date enddt = Date.from(currentDate.atZone(ZoneId.systemDefault()).toInstant());
					
					freeRAMlist = dashDao.findMinFreeRAM(faha.getMachineName(),startdt,enddt);

					for (Double result : freeRAMlist) {
						freeRAM = result != null ? result : 0.0;
					}
					
					LocalDateTime endTime = startTime.plusHours(faha.getHour());

					Duration segmentDuration = Duration.between(startTime, endTime).dividedBy(7);

					for (int i = 0; i < 7; i++) {

						LocalDateTime segmentStart = startTime.minus(segmentDuration.multipliedBy(i + 1));
						LocalDateTime segmentEnd = endTime.minus(segmentDuration.multipliedBy(i));

						Date startDate = Date.from(segmentStart.atZone(ZoneId.systemDefault()).toInstant());
						Date endDate = Date.from(segmentEnd.atZone(ZoneId.systemDefault()).toInstant());

		
						resullstdata = dashDao.getFtpAgentHeartBeatlst(faha.getMachineName(), startDate, endDate);

						for (FTP_AGENT_HEARTBEATS_AUDIT_TRIAL ls : resullstdata) {

							totalRAM = ls.getTOTAL_RAM() != null ? ls.getTOTAL_RAM() : 0.0;
							loadAvg1 = ls.getLOAD_AVG_1() != null ? ls.getLOAD_AVG_1() : 0;
							loadAvg2 = ls.getLOAD_AVG_2() != null ? ls.getLOAD_AVG_2() : 0;
							loadAvg3 = ls.getLOAD_AVG_3() != null ? ls.getLOAD_AVG_3() : 0;

						}

						arrayRAM.add(totalRAM);
						dataRAM.put("dataDisplay", arrayRAM);
						dataRAM.put("x-axsis", "[1,5,10]");
						dataRAM.put("unit", "hours");

						laodAvg1Array.add(loadAvg1);
						dataAvg1load.put("dataDisplay", laodAvg1Array);
						dataAvg1load.put("x-axsis", "[1,5,10]");
						dataAvg1load.put("unit", "hours");

						laodAvg2Array.add(loadAvg2);
						dataAvg2load.put("dataDisplay", laodAvg2Array);
						dataAvg2load.put("x-axsis", "[1,5,10]");
						dataAvg2load.put("unit", "hours");

						laodAvg3Array.add(loadAvg3);
						dataAvg3load.put("dataDisplay", laodAvg3Array);
						dataAvg3load.put("x-axsis", "[1,5,10]");
						dataAvg3load.put("unit", "hours");

						data.put("RAM", dataRAM);
						data.put("LOAD1", dataAvg1load);
						data.put("LOAD2", dataAvg2load);
						data.put("LOAD3", dataAvg3load);

					}

				}

				else if ("24".equals(noOfHour) || "168".equals(noOfHour) || "720".equals(noOfHour)) {

					LocalDateTime startTime = null;
					LocalDateTime endTime = null;

					LocalDateTime currentDate = LocalDateTime.now();

					if ("24".equals(noOfHour)) {
						startTime = currentDate.minusDays(1);

					} else if ("168".equals(noOfHour)) {
						startTime = currentDate.minusDays(7);

					} else if ("720".equals(noOfHour)) {
						startTime = currentDate.minusDays(30);

					}

					if ("24".equals(noOfHour)) {
						endTime = startTime.plusDays(1);

					} else if ("168".equals(noOfHour)) {
						endTime = startTime.plusDays(7);

					} else if ("720".equals(noOfHour)) {
						endTime = startTime.plusDays(30);

					}
					
					Date startdt = Date.from(startTime.atZone(ZoneId.systemDefault()).toInstant());
					Date enddt = Date.from(currentDate.atZone(ZoneId.systemDefault()).toInstant());
					
					freeRAMlist = dashDao.findMinFreeRAM(faha.getMachineName(),startdt,enddt);

					for (Double result : freeRAMlist) {
						freeRAM = result != null ? result : 0.0;
					}
					
					

					Duration segmentDuration = Duration.between(startTime, endTime).dividedBy(7);

					for (int i = 0; i < 7; i++) {

						LocalDateTime segmentStart = startTime.minus(segmentDuration.multipliedBy(i + 1));
						LocalDateTime segmentEnd = endTime.minus(segmentDuration.multipliedBy(i));

						Date startDate = Date.from(segmentStart.atZone(ZoneId.systemDefault()).toInstant());
						Date endDate = Date.from(segmentEnd.atZone(ZoneId.systemDefault()).toInstant());

		
						resullstdata = dashDao.getFtpAgentHeartBeatlst(faha.getMachineName(), startDate, endDate);

						for (FTP_AGENT_HEARTBEATS_AUDIT_TRIAL ls : resullstdata) {

							totalRAM = ls.getTOTAL_RAM() != null ? ls.getTOTAL_RAM() : 0.0;
							loadAvg1 = ls.getLOAD_AVG_1() != null ? ls.getLOAD_AVG_1() : 0;
							loadAvg2 = ls.getLOAD_AVG_2() != null ? ls.getLOAD_AVG_2() : 0;
							loadAvg3 = ls.getLOAD_AVG_3() != null ? ls.getLOAD_AVG_3() : 0;

						}

						arrayRAM.add(totalRAM);
						dataRAM.put("dataDisplay", arrayRAM);
						dataRAM.put("x-axsis", "[1,5,10]");
						dataRAM.put("unit", "day");

						laodAvg1Array.add(loadAvg1);
						dataAvg1load.put("dataDisplay", laodAvg1Array);
						dataAvg1load.put("x-axsis", "[1,5,10]");
						dataAvg1load.put("unit", "day");

						laodAvg2Array.add(loadAvg2);
						dataAvg2load.put("dataDisplay", laodAvg2Array);
						dataAvg2load.put("x-axsis", "[1,5,10]");
						dataAvg2load.put("unit", "day");

						laodAvg3Array.add(loadAvg3);
						dataAvg3load.put("dataDisplay", laodAvg3Array);
						dataAvg3load.put("x-axsis", "[1,5,10]");
						dataAvg3load.put("unit", "day");

						data.put("RAM", dataRAM);
						data.put("LOAD1", dataAvg1load);
						data.put("LOAD2", dataAvg2load);
						data.put("LOAD3", dataAvg3load);

					}

				}

			

			
			/*
			 * ................................................. Source AND Destination
			 * Record Count....................................................
			 */

			String[] sourceArray = dashDao.getSrcNametLst(faha.getMachineName(), faha.getHour());

			sendjson.put("dataDisplay", sourceArray);

			String[] destArray = dashDao.getDstNametLst(faha.getMachineName(), faha.getHour());

			recievejson.put("dataDisplay", destArray);

			
			
			/*
			 * ......................................................... Get All Agent
			 * Details.................................................
			 */

			resultList1 = dashDao.getByMachineNamelst(faha.getMachineName());

			for (FTP_AGENT_HEARTBEATS_AUDIT_TRIAL fh : resultList1) {

				agentPortNo = fh.getAGENT_PORT_NO() != null ? fh.getAGENT_PORT_NO() : null;
				agentName = fh.getMACHINE_NAME() != null ? fh.getMACHINE_NAME() : "";
				machineIp = fh.getMACHINE_IP() != null ? fh.getMACHINE_IP() : "";
				totalRAM = fh.getTOTAL_RAM() != null ? fh.getTOTAL_RAM() : 0.0;
				totalNoCPU = fh.getTOTAL_NUMBER_CPU() != null ? fh.getTOTAL_NUMBER_CPU() : null;

				maindata.put("agentPort", agentPortNo);
				maindata.put("machineName", agentName);
				maindata.put("machineIp", machineIp);
				maindata.put("totalNoCPU", totalNoCPU);

			}
			maindata.put("totalRAM", totalRAM);
		
			
			if (totalRAM != null && freeRAM != null) {
				Double utilizeRAM = ((totalRAM - freeRAM) / totalRAM) * 100;

				DecimalFormat df = new DecimalFormat("#.####");
				utilizeRAM = Double.parseDouble(df.format(utilizeRAM));

				dataRAM.put("freeRAM", utilizeRAM);
				data.put("RAM", dataRAM);
				
			}

			ftpAgentMstList = dashDao.getftpAgentMstList(faha.getMachineName());

			for (FTP_AGENT_MST fa : ftpAgentMstList) {

				mobileNo = fa.getMOBILE_NO() != null ? fa.getMOBILE_NO() : 0;
				agentID = fa.getAGENT_ID() != null ? fa.getAGENT_ID() : "";
				emailID = fa.getEMAIL_ID() != null ? fa.getEMAIL_ID() : "";
				emailCC = fa.getCC_EMAIL_ID() != null ? fa.getCC_EMAIL_ID() : "";
				fQDNName = fa.getFQDN_NAME() != null ? fa.getFQDN_NAME() : "";
				agentIpDR = fa.getMACHINE_IP_DR() != null ? fa.getMACHINE_IP_DR() : "";
				activeStatus = fa.getACTIVE_FLAG() != null ? fa.getACTIVE_FLAG() : "";
				agentOwner = fa.getMACHINE_NAME() != null ? fa.getMACHINE_NAME() : "";
				ipRegister = fa.getMACHINE_IP() != null ? fa.getMACHINE_IP() : "";
				agentMode = fa.getAP_FLAG() != null ? fa.getAP_FLAG() : "";
	
				networkType = String.valueOf(fa.getNETWORK_TYPE());
				String fqdnFlag=fa.getFQDN_FLAG();

				maindata.put("agentID", agentID);
				maindata.put("agentOwner", agentOwner);
				maindata.put("mobileNo", mobileNo);
				
				
				if("Y".equals(fqdnFlag))
				{
					maindata.put("fQDNName", fQDNName);
					maindata.put("fQDNRegister","YES");
					
				}
				else if("N".equals(fqdnFlag))
				{
					maindata.put("fQDNRegister","NO");
					maindata.put("ipRegister", ipRegister);
				}
				
				
				maindata.put("agentIpDR", agentIpDR);
				maindata.put("activeStatus", activeStatus);
				
				if("Y".equals(agentMode))
				{
					maindata.put("agentMode","Active");
				}
				else if("N".equals(agentMode))
				{
					maindata.put("agentMode","Passive");
				}
				else if("P".equals(agentMode))
				{
					maindata.put("agentMode","Pass Through");
				}
				
				
				if("101".equals(networkType))
				{
					maindata.put("networkType","Normal Agent");
				}
				else if("201".equals(networkType))
				{
					maindata.put("networkType","DMZ Agent");
				}
				else if("301".equals(networkType))
				{
					maindata.put("networkType","External Agent");
				}
				else if("401".equals(networkType))
				{
					maindata.put("networkType","");
				}
				
				maindata.put("emailID", emailID);
				maindata.put("emailCC", emailCC);

			}

			maindata.put("Data", data);
			maindata.put("sendRecordCount", sendjson);
			maindata.put("RecvRecordCount", recievejson);
			}	
		
		 } catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit from method StackLine : ");
		return maindata;
	}

	@Override
	public JSONObject sphereDataSet() {
		log.info("Inside method sphereDataSet");

		List<FTP_PRISM_DASHBOARD_DTL> resultList = new ArrayList<FTP_PRISM_DASHBOARD_DTL>();

		JSONObject mainObj = new JSONObject();

		String sourceAgentName = "";
		String dstvolume = "";
		String dstvolumesize = "";
		String constDstReliabSize = "";
		String contSrcReliabSize = "";
		String mgrSrcReliabSize = "";
		String mgrDstReliabSize = "";
		String mgrContReliabliSize = "";
		String DstSrcReliabSize = "";

		String contDstReliab = "";
		String contSrcReliab = "";
		String mgrDstReliab = "";
		String mgrSrcReliab = "";

		String srcCPULoad = "";
		String dstCPULoad = "";
		String contCPULoad = "";
		String mgrCPULoad = "";

		String srcFreeRam = "";
		String dstFreeRam = "";
		String contFreeRam = "";
		String mgrFreeRam = "";
		String mgrDstLatancy = "";

		String srcDiskSpace = "";
		String dstDiskSpace = "";
		String contDiskSpace = "";
		String mgrDiskSpace = "";

		String constDstLatancy = "";
		String constSrcDstLatancy = "";
		String mgrSrcLatancy = "";

		String constDstHop = "";
		String constSrcHop = "";
		String mgerDstHop = "";
		String mgrSrcHop = "";
		String destAgentName = "";

		String contDstBandwidth = "";
		String contSrcBandwidth = "";
		String mgrDstBandwidth = "";
		String mgrSrcBandwidth = "";

		String mgrContBandWidth = "";
		String mgrContHop = "";
		String mgrContLatency = "";
		String mgrContReliablity = "";

		String DstSrcBandWidth = "";
		String DstSrcHop = "";
		String DstSrcLatency = "";
		String DstSrcReliablity = "";
		String constSrctubeJsoncolor = "";
		String constDsttubeJsoncolor = "";
		String mgrDsttubeJsoncolor = "";
		String mgrSrctubeJsoncolor = "";
		String mgrContRelJsoncolor = "";
		String DstSrcJsoncolo = "";

		String srcVolume = "";
		String srcvolumesize = "";
		String contvolume = "";
		String contvolumesize = "";
		String mgrvolume = "";
		String mgrvolumesize = "";

		JSONArray sphereArray = new JSONArray();
		JSONObject mgrManagerJson = new JSONObject();
		JSONObject dstDestination = new JSONObject();
		JSONObject srcSource = new JSONObject();
		JSONObject contController = new JSONObject();

		JSONArray tubesArray = new JSONArray();
		JSONObject mgrDsttubeJson = new JSONObject();
		JSONObject mgrSrctubeJson = new JSONObject();
		JSONObject constDsttubeJson = new JSONObject();
		JSONObject constSrctubeJson = new JSONObject();

		JSONObject destSrc = new JSONObject();
		JSONObject mgrCont = new JSONObject();

		JSONArray textArray = new JSONArray();
		JSONObject textJson = new JSONObject();
		JSONObject mgrContText = new JSONObject();
		JSONObject destinationText = new JSONObject();
		JSONObject sourceText = new JSONObject();
		JSONObject contText = new JSONObject();
		JSONObject mgrDestText = new JSONObject();
		JSONObject mgrConttext = new JSONObject();
		JSONObject mgrSrcText = new JSONObject();
		JSONObject destSrcText = new JSONObject();
		JSONObject destContText = new JSONObject();
		JSONObject srcContText = new JSONObject();

		try {

			resultList = dashDao.getsphereDataSetlst();

			for (FTP_PRISM_DASHBOARD_DTL fd : resultList) {

				mgrManagerJson = new JSONObject();
				mgrManagerJson = new JSONObject();
				dstDestination = new JSONObject();
				srcSource = new JSONObject();
				contController = new JSONObject();

				mgrDsttubeJson = new JSONObject();
				mgrSrctubeJson = new JSONObject();
				constDsttubeJson = new JSONObject();
				constSrctubeJson = new JSONObject();
				destSrc = new JSONObject();
				mgrCont = new JSONObject();
				textJson = new JSONObject();

				mgrContText = new JSONObject();
				destinationText = new JSONObject();
				sourceText = new JSONObject();
				contText = new JSONObject();
				mgrDestText = new JSONObject();
				mgrConttext = new JSONObject();
				mgrSrcText = new JSONObject();
				destSrcText = new JSONObject();
				destContText = new JSONObject();
				srcContText = new JSONObject();

				sourceAgentName = fd.getSOURCE_AGENT() != null && !fd.getSOURCE_AGENT().isEmpty() ? fd.getSOURCE_AGENT()
						: "";
				destAgentName = fd.getDESTINATION_AGENT() != null && !fd.getDESTINATION_AGENT().isEmpty()
						? fd.getDESTINATION_AGENT()
						: "";

				dstvolume = fd.getDST_VOLUME() != null && !fd.getDST_VOLUME().isEmpty() ? fd.getDST_VOLUME() : "";
				dstvolumesize = dstvolume != null ? dashDao.getSrcDstVolume(dstvolume) : "";

				srcVolume = fd.getSRC_VOLUME() != null && !fd.getSRC_VOLUME().isEmpty() ? fd.getSRC_VOLUME() : "";
				srcvolumesize = srcVolume != null ? dashDao.getSrcDstVolume(srcVolume) : "";

				contvolume = fd.getCONT_VOLUME() != null && !fd.getCONT_VOLUME().isEmpty() ? fd.getCONT_VOLUME() : "";
				contvolumesize = contvolume != null ? dashDao.getVolume(contvolume) : "";

				mgrvolume = fd.getMGR_VOLUME() != null && !fd.getMGR_VOLUME().isEmpty() ? fd.getMGR_VOLUME() : "";
				mgrvolumesize = mgrvolume != null ? dashDao.getVolume(mgrvolume) : "";

				srcCPULoad = fd.getSRC_CPU_LOAD() != null ? fd.getSRC_CPU_LOAD() : "";
				dstCPULoad = fd.getDST_CPU_LOAD() != null ? fd.getDST_CPU_LOAD() : "";
				contCPULoad = fd.getCONT_CPU_LOAD() != null ? fd.getCONT_CPU_LOAD() : "";
				mgrCPULoad = fd.getMGR_CPU_LOAD() != null ? fd.getMGR_CPU_LOAD() : "";

				srcFreeRam = fd.getSRC_FREE_RAM() != null ? fd.getSRC_FREE_RAM() : "";
				dstFreeRam = fd.getDST_FREE_RAM() != null ? fd.getDST_FREE_RAM() : "";
				contFreeRam = fd.getCONT_FREE_RAM() != null ? fd.getCONT_FREE_RAM() : "";
				mgrFreeRam = fd.getMGR_FREE_RAM() != null ? fd.getMGR_FREE_RAM() : "";

				srcDiskSpace = fd.getSRC_DISK_SPACE() != null ? fd.getSRC_DISK_SPACE() : "";
				dstDiskSpace = fd.getDST_DISK_SPACE() != null ? fd.getDST_DISK_SPACE() : "";
				contDiskSpace = fd.getCONT_DISK_SPACE() != null ? fd.getCONT_DISK_SPACE() : "";
				mgrDiskSpace = fd.getMGR_DISK_SPACE() != null ? fd.getMGR_DISK_SPACE() : "";

				contDstReliab = fd.getCONT_DST_RELIABILITY() != null ? fd.getCONT_DST_RELIABILITY() : "";
				constDstReliabSize = contDstReliab != null ? dashDao.getReliability(contDstReliab) : "";
				double constDstReliabSiz = Double.parseDouble(constDstReliabSize);
				constDsttubeJsoncolor = dashDao.getColor(constDstReliabSiz);

				contSrcReliab = fd.getCONT_SRC_RELIABILITY() != null ? fd.getCONT_SRC_RELIABILITY() : "";
				contSrcReliabSize = contSrcReliab != null ? dashDao.getReliability(contSrcReliab) : "";
				double contSrcReliabSiz = Double.parseDouble(contSrcReliabSize);
				constSrctubeJsoncolor = dashDao.getColor(contSrcReliabSiz);

				mgrDstReliab = fd.getMGR_DST_RELIABILITY() != null ? fd.getMGR_DST_RELIABILITY() : "";
				mgrDstReliabSize = mgrDstReliab != null ? dashDao.getReliability(mgrDstReliab) : "";
				double mgrDstReliabSiz = Double.parseDouble(mgrDstReliabSize);
				mgrDsttubeJsoncolor = dashDao.getColor(mgrDstReliabSiz);

				mgrSrcReliab = fd.getMGR_SRC_RELIABILITY() != null ? fd.getMGR_SRC_RELIABILITY() : "";
				mgrSrcReliabSize = mgrSrcReliab != null ? dashDao.getReliability(mgrSrcReliab) : "";
				double mgrSrcReliabSiz = Double.parseDouble(mgrSrcReliabSize);
				mgrSrctubeJsoncolor = dashDao.getColor(mgrSrcReliabSiz);

				constDstLatancy = fd.getCONT_DST_LATENCY() != null ? fd.getCONT_DST_LATENCY() : "";
				constSrcDstLatancy = fd.getCONT_SRC_LATENCY() != null ? fd.getCONT_SRC_LATENCY() : "";
				mgrDstLatancy = fd.getMGR_DST_LATENCY() != null ? fd.getMGR_DST_LATENCY() : "";
				mgrSrcLatancy = fd.getMGR_SRC_LATENCY() != null ? fd.getMGR_SRC_LATENCY() : "";

				constDstHop = fd.getCONT_DST_HOP() != null ? fd.getCONT_DST_HOP() : "";
				constSrcHop = fd.getCONT_SRC_HOP() != null ? fd.getCONT_SRC_HOP() : "";
				mgerDstHop = fd.getMGR_DST_HOP() != null ? fd.getMGR_DST_HOP() : "";
				mgrSrcHop = fd.getMGR_SRC_HOP() != null ? fd.getMGR_SRC_HOP() : "";

				contDstBandwidth = fd.getCONT_DST_BANDWIDTH() != null ? fd.getCONT_DST_BANDWIDTH() : "";
				contSrcBandwidth = fd.getCONT_SRC_BANDWIDTH() != null ? fd.getCONT_SRC_BANDWIDTH() : "";
				mgrDstBandwidth = fd.getMGR_DST_BANDWIDTH() != null ? fd.getMGR_DST_BANDWIDTH() : "";
				mgrSrcBandwidth = fd.getMGR_SRC_BANDWIDTH() != null ? fd.getMGR_SRC_BANDWIDTH() : "";

				mgrContBandWidth = fd.getMGR_CONT_BANDWIDTH() != null ? fd.getMGR_CONT_BANDWIDTH() : "";
				mgrContHop = fd.getMGR_CONT_HOP() != null ? fd.getMGR_CONT_HOP() : "";
				mgrContLatency = fd.getMGR_CONT_LATENCY() != null ? fd.getMGR_CONT_LATENCY() : "";
				mgrContReliablity = fd.getMGR_CONT_RELIABILITY() != null ? fd.getMGR_CONT_RELIABILITY() : "";
				mgrContReliabliSize = mgrContReliablity != null ? dashDao.getReliability(mgrContReliablity) : "";
				double mgrContReliabliSiz = Double.parseDouble(mgrContReliabliSize);
				mgrContRelJsoncolor = dashDao.getColor(mgrContReliabliSiz);

				DstSrcBandWidth = fd.getDST_SRC_BANDWIDTH() != null ? fd.getDST_SRC_BANDWIDTH() : "";
				DstSrcHop = fd.getDST_SRC_HOP() != null ? fd.getDST_SRC_HOP() : "";
				DstSrcLatency = fd.getDST_SRC_LATENCY() != null ? fd.getDST_SRC_LATENCY() : "";
				DstSrcReliablity = fd.getDST_SRC_RELIABILITY() != null ? fd.getDST_SRC_RELIABILITY() : "";
				DstSrcReliabSize = DstSrcReliablity != null ? dashDao.getReliability(DstSrcReliablity) : "";
				double DstReliabSi = Double.parseDouble(DstSrcReliabSize);
				DstSrcJsoncolo = dashDao.getColor(DstReliabSi);

				// ******************* Sphere Data set*****************************//

				mgrManagerJson.put("AgentName", "Manager");
				mgrManagerJson.put("size", mgrvolumesize);
				mgrManagerJson.put("cpuLoad", mgrCPULoad);
				mgrManagerJson.put("freeRam", mgrFreeRam);
				mgrManagerJson.put("freeDisc", mgrDiskSpace);
				mgrManagerJson.put("volume", mgrvolume);
				mgrManagerJson.put("position", "[0, -1, 1.5]");
				mgrManagerJson.put("color", "transperant");

				dstDestination.put("AgentName", destAgentName);
				dstDestination.put("size", dstvolumesize);
				dstDestination.put("cpuLoad", dstCPULoad);
				dstDestination.put("freeRam", dstFreeRam);
				dstDestination.put("freeDisc", dstDiskSpace);
				dstDestination.put("volume", dstvolume);
				dstDestination.put("position", "[1.5, -1, -1]");
				dstDestination.put("color", "transperant");

				srcSource.put("AgentName", sourceAgentName);
				srcSource.put("size", srcvolumesize);
				srcSource.put("cpuLoad", srcCPULoad);
				srcSource.put("freeRam", srcFreeRam);
				srcSource.put("freeDisc", srcDiskSpace);
				srcSource.put("volume", srcVolume);
				srcSource.put("position", "[-1.5, -1, -1]");
				srcSource.put("color", "transperant");

				contController.put("AgentName", "Controller");
				contController.put("size", contvolumesize);
				contController.put("cpuLoad", contCPULoad);
				contController.put("freeRam", contFreeRam);
				contController.put("freeDisc", contDiskSpace);
				contController.put("volume", contvolume);
				contController.put("position", "[0, 2, 0]");
				contController.put("color", "transperant");

				// ***************** Tubes Data set *****************************//
				mgrDsttubeJson.put("name", "AB");
				mgrDsttubeJson.put("from", "Manager");
				mgrDsttubeJson.put("to", destAgentName);
				mgrDsttubeJson.put("size", mgrDstReliabSize);
				mgrDsttubeJson.put("color", mgrDsttubeJsoncolor);
				mgrDsttubeJson.put("bandWidth", mgrDstBandwidth);
				mgrDsttubeJson.put("latency", mgrDstLatancy);
				mgrDsttubeJson.put("reliability", mgrDstReliab);
				mgrDsttubeJson.put("hop", mgerDstHop);

				destSrc.put("name", "BC");
				destSrc.put("from", sourceAgentName);
				destSrc.put("to", destAgentName);
				destSrc.put("size", DstSrcReliabSize);
				destSrc.put("color", DstSrcJsoncolo);
				destSrc.put("bandWidth", DstSrcBandWidth);
				destSrc.put("latency", DstSrcLatency);
				destSrc.put("reliability", DstSrcReliablity);
				destSrc.put("hop", DstSrcHop);

				mgrSrctubeJson.put("name", "AC");
				mgrSrctubeJson.put("from", sourceAgentName);
				mgrSrctubeJson.put("to", "Manager");
				mgrSrctubeJson.put("size", mgrSrcReliabSize);
				mgrSrctubeJson.put("color", mgrSrctubeJsoncolor);
				mgrSrctubeJson.put("bandWidth", mgrSrcBandwidth);
				mgrSrctubeJson.put("latency", mgrSrcLatancy);
				mgrSrctubeJson.put("reliability", mgrSrcReliab);
				mgrSrctubeJson.put("hop", mgrSrcHop);

				mgrCont.put("name", "AD");
				mgrCont.put("from", "Controller");
				mgrCont.put("to", "Manager");
				mgrCont.put("size", mgrContReliabliSize);
				mgrCont.put("color", mgrContRelJsoncolor);
				mgrCont.put("bandWidth", mgrContBandWidth);
				mgrCont.put("latency", mgrContLatency);
				mgrCont.put("reliability", mgrContReliablity);
				mgrCont.put("hop", mgrContHop);

				constDsttubeJson.put("name", "BD");
				constDsttubeJson.put("from", "Controller");
				constDsttubeJson.put("to", destAgentName);
				constDsttubeJson.put("size", constDstReliabSize);
				constDsttubeJson.put("color", constDsttubeJsoncolor);
				constDsttubeJson.put("bandWidth", contDstBandwidth);
				constDsttubeJson.put("latency", constDstLatancy);
				constDsttubeJson.put("reliability", contDstReliab);
				constDsttubeJson.put("hop", constDstHop);

				constSrctubeJson.put("name", "CD");
				constSrctubeJson.put("from", sourceAgentName);
				constSrctubeJson.put("to", "Controller");
				constSrctubeJson.put("size", contSrcReliabSize);
				constSrctubeJson.put("color", constSrctubeJsoncolor);
				constSrctubeJson.put("bandWidth", contSrcBandwidth);
				constSrctubeJson.put("latency", constSrcDstLatancy);
				constSrctubeJson.put("reliability", contSrcReliab);
				constSrctubeJson.put("hop", constSrcHop);

				// ****************** Text Data set ************************//

				mgrConttext.put("name", "Manager");
				mgrConttext.put("text", "");
				mgrConttext.put("fontSize", "0.2");
				mgrConttext.put("color", "black");
				mgrConttext.put("position", "[0, -1.3, 2]");

				destinationText.put("name", destAgentName);
				destinationText.put("text", "");
				destinationText.put("fontSize", "0.2");
				destinationText.put("color", "black");
				destinationText.put("position", "[2.3, -1, -1]");

				sourceText.put("name", sourceAgentName);
				sourceText.put("text", "");
				sourceText.put("fontSize", "0.2");
				sourceText.put("color", "black");
				sourceText.put("position", "[-2.3, -1, -1]");

				contText.put("name", "Controller");
				contText.put("text", "");
				contText.put("fontSize", "0.2");
				contText.put("color", "black");
				contText.put("position", "[0, 2.6, 0]");

				// **************************** End*****************************//

				sphereArray.add(mgrManagerJson);
				sphereArray.add(dstDestination);
				sphereArray.add(srcSource);
				sphereArray.add(contController);

				tubesArray.add(mgrDsttubeJson);
				tubesArray.add(destSrc);
				tubesArray.add(mgrSrctubeJson);
				tubesArray.add(mgrCont);
				tubesArray.add(constDsttubeJson);
				tubesArray.add(constSrctubeJson);

				textArray.add(mgrConttext);
				textArray.add(destinationText);
				textArray.add(sourceText);
				textArray.add(contText);

			}

			mainObj.put("sphere", sphereArray);
			mainObj.put("tubes", tubesArray);
			mainObj.put("text", textArray);

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		log.info(" Exit sphereDataSet Method: ");
		return mainObj;
	}
}
