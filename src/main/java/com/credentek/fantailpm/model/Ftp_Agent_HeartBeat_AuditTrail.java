package com.credentek.fantailpm.model;

import java.util.Date;

public class Ftp_Agent_HeartBeat_AuditTrail {

	int id;
	
	int hour;
	
	String day;
	
	String machineName;

	String AGENT_HEARTBEAT_STATUS;

	int AGENT_PORT_NO;

	int agentServerId;

	String agentVersion;

	String bankId;

	String lastActivedate;

	Date lastFailFileTranDate;

	String lastFailFileTranFlag;

	Date lastKeyUpdated;

	Date lastSuccessFileTransDate;

	String machineIp;

	String machineOS;

	String serviceStatus;

	String upgradeReqFlag;

	Date versionUpdateDate;

	Date startTime;

	String totalFreeRAM;

	int sendThreadCount;

	int RENV_THREAD;

	int SPL_CMD_THREAD;

	int CMD_THREAD;

	int SEND_USED_REC;

	int RECV_USED_REC;

	int SPL_CMD_USED_REC;

	int CMD_USED_REC;

	int loadAvg1;

	int loadAvg2;

	int loadAvg3;
	
	Date endDate;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getHour() {
		return hour;
	}

	public void setHour(int hour) {
		this.hour = hour;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getAGENT_HEARTBEAT_STATUS() {
		return AGENT_HEARTBEAT_STATUS;
	}

	public void setAGENT_HEARTBEAT_STATUS(String aGENT_HEARTBEAT_STATUS) {
		AGENT_HEARTBEAT_STATUS = aGENT_HEARTBEAT_STATUS;
	}

	public int getAGENT_PORT_NO() {
		return AGENT_PORT_NO;
	}

	public void setAGENT_PORT_NO(int aGENT_PORT_NO) {
		AGENT_PORT_NO = aGENT_PORT_NO;
	}

	public int getAgentServerId() {
		return agentServerId;
	}

	public void setAgentServerId(int agentServerId) {
		this.agentServerId = agentServerId;
	}

	public String getAgentVersion() {
		return agentVersion;
	}

	public void setAgentVersion(String agentVersion) {
		this.agentVersion = agentVersion;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public String getLastActivedate() {
		return lastActivedate;
	}

	public void setLastActivedate(String lastActivedate) {
		this.lastActivedate = lastActivedate;
	}

	public Date getLastFailFileTranDate() {
		return lastFailFileTranDate;
	}

	public void setLastFailFileTranDate(Date lastFailFileTranDate) {
		this.lastFailFileTranDate = lastFailFileTranDate;
	}

	public String getLastFailFileTranFlag() {
		return lastFailFileTranFlag;
	}

	public void setLastFailFileTranFlag(String lastFailFileTranFlag) {
		this.lastFailFileTranFlag = lastFailFileTranFlag;
	}

	public Date getLastKeyUpdated() {
		return lastKeyUpdated;
	}

	public void setLastKeyUpdated(Date lastKeyUpdated) {
		this.lastKeyUpdated = lastKeyUpdated;
	}

	public Date getLastSuccessFileTransDate() {
		return lastSuccessFileTransDate;
	}

	public void setLastSuccessFileTransDate(Date lastSuccessFileTransDate) {
		this.lastSuccessFileTransDate = lastSuccessFileTransDate;
	}

	public String getMachineIp() {
		return machineIp;
	}

	public void setMachineIp(String machineIp) {
		this.machineIp = machineIp;
	}

	public String getMachineOS() {
		return machineOS;
	}

	public void setMachineOS(String machineOS) {
		this.machineOS = machineOS;
	}

	public String getServiceStatus() {
		return serviceStatus;
	}

	public void setServiceStatus(String serviceStatus) {
		this.serviceStatus = serviceStatus;
	}

	public String getUpgradeReqFlag() {
		return upgradeReqFlag;
	}

	public void setUpgradeReqFlag(String upgradeReqFlag) {
		this.upgradeReqFlag = upgradeReqFlag;
	}

	public Date getVersionUpdateDate() {
		return versionUpdateDate;
	}

	public void setVersionUpdateDate(Date versionUpdateDate) {
		this.versionUpdateDate = versionUpdateDate;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public String getTotalFreeRAM() {
		return totalFreeRAM;
	}

	public void setTotalFreeRAM(String totalFreeRAM) {
		this.totalFreeRAM = totalFreeRAM;
	}

	public int getSendThreadCount() {
		return sendThreadCount;
	}

	public void setSendThreadCount(int sendThreadCount) {
		this.sendThreadCount = sendThreadCount;
	}

	public int getRENV_THREAD() {
		return RENV_THREAD;
	}

	public void setRENV_THREAD(int rENV_THREAD) {
		RENV_THREAD = rENV_THREAD;
	}

	public int getSPL_CMD_THREAD() {
		return SPL_CMD_THREAD;
	}

	public void setSPL_CMD_THREAD(int sPL_CMD_THREAD) {
		SPL_CMD_THREAD = sPL_CMD_THREAD;
	}

	public int getCMD_THREAD() {
		return CMD_THREAD;
	}

	public void setCMD_THREAD(int cMD_THREAD) {
		CMD_THREAD = cMD_THREAD;
	}

	public int getSEND_USED_REC() {
		return SEND_USED_REC;
	}

	public void setSEND_USED_REC(int sEND_USED_REC) {
		SEND_USED_REC = sEND_USED_REC;
	}

	public int getRECV_USED_REC() {
		return RECV_USED_REC;
	}

	public void setRECV_USED_REC(int rECV_USED_REC) {
		RECV_USED_REC = rECV_USED_REC;
	}

	public int getSPL_CMD_USED_REC() {
		return SPL_CMD_USED_REC;
	}

	public void setSPL_CMD_USED_REC(int sPL_CMD_USED_REC) {
		SPL_CMD_USED_REC = sPL_CMD_USED_REC;
	}

	public int getCMD_USED_REC() {
		return CMD_USED_REC;
	}

	public void setCMD_USED_REC(int cMD_USED_REC) {
		CMD_USED_REC = cMD_USED_REC;
	}

	public int getLoadAvg1() {
		return loadAvg1;
	}

	public void setLoadAvg1(int loadAvg1) {
		this.loadAvg1 = loadAvg1;
	}

	public int getLoadAvg2() {
		return loadAvg2;
	}

	public void setLoadAvg2(int loadAvg2) {
		this.loadAvg2 = loadAvg2;
	}

	public int getLoadAvg3() {
		return loadAvg3;
	}

	public void setLoadAvg3(int loadAvg3) {
		this.loadAvg3 = loadAvg3;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}






}
