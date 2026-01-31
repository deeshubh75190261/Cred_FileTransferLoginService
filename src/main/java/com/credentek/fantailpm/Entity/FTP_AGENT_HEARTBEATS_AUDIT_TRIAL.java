package com.credentek.fantailpm.Entity;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "FTP_AGENT_HEARTBEATS_AUDIT_TRIAL")
public class FTP_AGENT_HEARTBEATS_AUDIT_TRIAL {

	@Id
	@Column(name = "ID")
	private Integer ID;

	@Column(name = "AGENT_HEARTBEAT_STATUS")
	private String AGENT_HEARTBEAT_STATUS;

	@Column(name = "AGENT_PORT_NO")
	private Integer AGENT_PORT_NO;

	@Column(name = "AGENT_SERVER_ID")
	private Integer AGENT_SERVER_ID;

	@Column(name = "AGENT_VERSION")
	private String AGENT_VERSION;

	@Column(name = "BANK_ID")
	private String BANK_ID;

	@Column(name = "LAST_ACTIVE_DATE")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date LAST_ACTIVE_DATE;;

	@Column(name = "LAST_FAIL_FILE_TRF_DT")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date LAST_FAIL_FILE_TRF_DT;

	@Column(name = "LAST_FILE_TRF_FLAG")
	private String LAST_FILE_TRF_FLAG;

	@Column(name = "LAST_KEY_UPDATED")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date LAST_KEY_UPDATED;

	@Column(name = "LAST_SUCESS_FILE_TRF_DT")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date LAST_SUCESS_FILE_TRF_DT;

	@Column(name = "MACHINE_IP")
	private String MACHINE_IP;

	@Column(name = "MACHINE_NAME")
	private String MACHINE_NAME;

	@Column(name = "MACHINE_OS")
	private String MACHINE_OS;

	@Column(name = "SERVICE_STATUS")
	private String SERVICE_STATUS;

	@Column(name = "UPGRADE_REQUIRED_FLAG")
	private String UPGRADE_REQUIRED_FLAG;

	@Column(name = "VERSION_UPDATE_DATE")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date VERSION_UPDATE_DATE;

	@Column(name = "START_TIME")
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	@Temporal(TemporalType.TIMESTAMP)
	private Date START_TIME;

	@Column(name = "SEND_THREAD_COUNT")
	private Integer SEND_THREAD_COUNT;

	@Column(name = "RENV_THREAD_COUNT")
	private Integer RENV_THREAD_COUNT;

	@Column(name = "SPL_CMD_THREAD_COUNT")
	private Integer SPL_CMD_THREAD_COUNT;

	@Column(name = "CMD_THREAD_COUNT")
	private Integer CMD_THREAD_COUNT;

	@Column(name = "SEND_USED_REC")
	private Integer SEND_USED_REC;

	@Column(name = "RECV_USED_REC")
	private Integer RECV_USED_REC;

	@Column(name = "SPL_CMD_USED_REC")
	private Integer SPL_CMD_USED_REC;

	@Column(name = "CMD_USED_REC")
	private Integer CMD_USED_REC;

	@Column(name = "LOAD_AVG_1")
	private Integer LOAD_AVG_1;

	@Column(name = "LOAD_AVG_2")
	private Integer LOAD_AVG_2;

	@Column(name = "LOAD_AVG_3")
	private Integer LOAD_AVG_3;

	@Column(name = "END_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date END_DATE;

	@Column(name = "TOTAL_NUMBER_CPU")
	private Integer TOTAL_NUMBER_CPU;

	@Column(name = "UPTIME")
	private String UPTIME;

	@Column(name = "FREE_DISK")
	private Integer FREE_DISK;

	@Column(name = "TOTAL_RAM")
	private Double TOTAL_RAM;
	
	
	@Column(name = "FREE_RAM")
	private Double FREE_RAM;





	public Double getTOTAL_RAM() {
		return TOTAL_RAM;
	}

	public void setTOTAL_RAM(Double tOTAL_RAM) {
		TOTAL_RAM = tOTAL_RAM;
	}

	public Double getFREE_RAM() {
		return FREE_RAM;
	}

	public void setFREE_RAM(Double fREE_RAM) {
		FREE_RAM = fREE_RAM;
	}

	public Integer getID() {
		return ID;
	}

	public void setID(Integer iD) {
		ID = iD;
	}

	public String getAGENT_HEARTBEAT_STATUS() {
		return AGENT_HEARTBEAT_STATUS;
	}

	public void setAGENT_HEARTBEAT_STATUS(String aGENT_HEARTBEAT_STATUS) {
		AGENT_HEARTBEAT_STATUS = aGENT_HEARTBEAT_STATUS;
	}

	public Integer getAGENT_PORT_NO() {
		return AGENT_PORT_NO;
	}

	public void setAGENT_PORT_NO(Integer aGENT_PORT_NO) {
		AGENT_PORT_NO = aGENT_PORT_NO;
	}

	public Integer getAGENT_SERVER_ID() {
		return AGENT_SERVER_ID;
	}

	public void setAGENT_SERVER_ID(Integer aGENT_SERVER_ID) {
		AGENT_SERVER_ID = aGENT_SERVER_ID;
	}

	public String getAGENT_VERSION() {
		return AGENT_VERSION;
	}

	public void setAGENT_VERSION(String aGENT_VERSION) {
		AGENT_VERSION = aGENT_VERSION;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public Date getLAST_ACTIVE_DATE() {
		return LAST_ACTIVE_DATE;
	}

	public void setLAST_ACTIVE_DATE(Date lAST_ACTIVE_DATE) {
		LAST_ACTIVE_DATE = lAST_ACTIVE_DATE;
	}

	public Date getLAST_FAIL_FILE_TRF_DT() {
		return LAST_FAIL_FILE_TRF_DT;
	}

	public void setLAST_FAIL_FILE_TRF_DT(Date lAST_FAIL_FILE_TRF_DT) {
		LAST_FAIL_FILE_TRF_DT = lAST_FAIL_FILE_TRF_DT;
	}

	public String getLAST_FILE_TRF_FLAG() {
		return LAST_FILE_TRF_FLAG;
	}

	public void setLAST_FILE_TRF_FLAG(String lAST_FILE_TRF_FLAG) {
		LAST_FILE_TRF_FLAG = lAST_FILE_TRF_FLAG;
	}

	public Date getLAST_KEY_UPDATED() {
		return LAST_KEY_UPDATED;
	}

	public void setLAST_KEY_UPDATED(Date lAST_KEY_UPDATED) {
		LAST_KEY_UPDATED = lAST_KEY_UPDATED;
	}

	public Date getLAST_SUCESS_FILE_TRF_DT() {
		return LAST_SUCESS_FILE_TRF_DT;
	}

	public void setLAST_SUCESS_FILE_TRF_DT(Date lAST_SUCESS_FILE_TRF_DT) {
		LAST_SUCESS_FILE_TRF_DT = lAST_SUCESS_FILE_TRF_DT;
	}

	public String getMACHINE_IP() {
		return MACHINE_IP;
	}

	public void setMACHINE_IP(String mACHINE_IP) {
		MACHINE_IP = mACHINE_IP;
	}

	public String getMACHINE_NAME() {
		return MACHINE_NAME;
	}

	public void setMACHINE_NAME(String mACHINE_NAME) {
		MACHINE_NAME = mACHINE_NAME;
	}

	public String getMACHINE_OS() {
		return MACHINE_OS;
	}

	public void setMACHINE_OS(String mACHINE_OS) {
		MACHINE_OS = mACHINE_OS;
	}

	public String getSERVICE_STATUS() {
		return SERVICE_STATUS;
	}

	public void setSERVICE_STATUS(String sERVICE_STATUS) {
		SERVICE_STATUS = sERVICE_STATUS;
	}

	public String getUPGRADE_REQUIRED_FLAG() {
		return UPGRADE_REQUIRED_FLAG;
	}

	public void setUPGRADE_REQUIRED_FLAG(String uPGRADE_REQUIRED_FLAG) {
		UPGRADE_REQUIRED_FLAG = uPGRADE_REQUIRED_FLAG;
	}

	public Date getVERSION_UPDATE_DATE() {
		return VERSION_UPDATE_DATE;
	}

	public void setVERSION_UPDATE_DATE(Date vERSION_UPDATE_DATE) {
		VERSION_UPDATE_DATE = vERSION_UPDATE_DATE;
	}

	public Date getSTART_TIME() {
		return START_TIME;
	}

	public void setSTART_TIME(Date sTART_TIME) {
		START_TIME = sTART_TIME;
	}

	public Integer getSEND_THREAD_COUNT() {
		return SEND_THREAD_COUNT;
	}

	public void setSEND_THREAD_COUNT(Integer sEND_THREAD_COUNT) {
		SEND_THREAD_COUNT = sEND_THREAD_COUNT;
	}

	public Integer getRENV_THREAD_COUNT() {
		return RENV_THREAD_COUNT;
	}

	public void setRENV_THREAD_COUNT(Integer rENV_THREAD_COUNT) {
		RENV_THREAD_COUNT = rENV_THREAD_COUNT;
	}

	public Integer getSPL_CMD_THREAD_COUNT() {
		return SPL_CMD_THREAD_COUNT;
	}

	public void setSPL_CMD_THREAD_COUNT(Integer sPL_CMD_THREAD_COUNT) {
		SPL_CMD_THREAD_COUNT = sPL_CMD_THREAD_COUNT;
	}

	public Integer getCMD_THREAD_COUNT() {
		return CMD_THREAD_COUNT;
	}

	public void setCMD_THREAD_COUNT(Integer cMD_THREAD_COUNT) {
		CMD_THREAD_COUNT = cMD_THREAD_COUNT;
	}

	public Integer getSEND_USED_REC() {
		return SEND_USED_REC;
	}

	public void setSEND_USED_REC(Integer sEND_USED_REC) {
		SEND_USED_REC = sEND_USED_REC;
	}

	public Integer getRECV_USED_REC() {
		return RECV_USED_REC;
	}

	public void setRECV_USED_REC(Integer rECV_USED_REC) {
		RECV_USED_REC = rECV_USED_REC;
	}

	public Integer getSPL_CMD_USED_REC() {
		return SPL_CMD_USED_REC;
	}

	public void setSPL_CMD_USED_REC(Integer sPL_CMD_USED_REC) {
		SPL_CMD_USED_REC = sPL_CMD_USED_REC;
	}

	public Integer getCMD_USED_REC() {
		return CMD_USED_REC;
	}

	public void setCMD_USED_REC(Integer cMD_USED_REC) {
		CMD_USED_REC = cMD_USED_REC;
	}

	public Integer getLOAD_AVG_1() {
		return LOAD_AVG_1;
	}

	public void setLOAD_AVG_1(Integer lOAD_AVG_1) {
		LOAD_AVG_1 = lOAD_AVG_1;
	}

	public Integer getLOAD_AVG_2() {
		return LOAD_AVG_2;
	}

	public void setLOAD_AVG_2(Integer lOAD_AVG_2) {
		LOAD_AVG_2 = lOAD_AVG_2;
	}

	public Integer getLOAD_AVG_3() {
		return LOAD_AVG_3;
	}

	public void setLOAD_AVG_3(Integer lOAD_AVG_3) {
		LOAD_AVG_3 = lOAD_AVG_3;
	}

	public Date getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(Date eND_DATE) {
		END_DATE = eND_DATE;
	}

	public Integer getTOTAL_NUMBER_CPU() {
		return TOTAL_NUMBER_CPU;
	}

	public void setTOTAL_NUMBER_CPU(Integer tOTAL_NUMBER_CPU) {
		TOTAL_NUMBER_CPU = tOTAL_NUMBER_CPU;
	}

	public Integer getFREE_DISK() {
		return FREE_DISK;
	}

	public void setFREE_DISK(Integer fREE_DISK) {
		FREE_DISK = fREE_DISK;
	}

	public String getUPTIME() {
		return UPTIME;
	}

	public void setUPTIME(String uPTIME) {
		UPTIME = uPTIME;
	}

}
