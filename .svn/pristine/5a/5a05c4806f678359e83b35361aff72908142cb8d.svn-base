package com.credentek.fantailpm.Entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AGENT_DOWN")
public class AGENT_DOWN 
{
	@Id
	@Column(name = "ID")
	int ID;
	
	@Column(name = "AGENT_NAME")
	String AGENT_NAME;
	
	@Column(name = "EVENT_COUNT")
	int EVENT_COUNT;
	
	@Column(name = "AGENT_IP_FQDN")
	String AGENT_IP_FQDN;
	
	@Column(name = "AGENT_PORT")
	int AGENT_PORT;
	
	@Column(name = "EVENT_DATE")
	Date EVENT_DATE;
	
	@Column(name = "MONTH")
	int MONTH; 

	@Column(name = "YEAR")
	int YEAR;

	
	
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getAGENT_NAME() {
		return AGENT_NAME;
	}

	public void setAGENT_NAME(String aGENT_NAME) {
		AGENT_NAME = aGENT_NAME;
	}

	public int getEVENT_COUNT() {
		return EVENT_COUNT;
	}

	public void setEVENT_COUNT(int eVENT_COUNT) {
		EVENT_COUNT = eVENT_COUNT;
	}

	public String getAGENT_IP_FQDN() {
		return AGENT_IP_FQDN;
	}

	public void setAGENT_IP_FQDN(String aGENT_IP_FQDN) {
		AGENT_IP_FQDN = aGENT_IP_FQDN;
	}

	public int getAGENT_PORT() {
		return AGENT_PORT;
	}

	public void setAGENT_PORT(int aGENT_PORT) {
		AGENT_PORT = aGENT_PORT;
	}

	public Date getEVENT_DATE() {
		return EVENT_DATE;
	}

	public void setEVENT_DATE(Date eVENT_DATE) {
		EVENT_DATE = eVENT_DATE;
	}

	public int getMONTH() {
		return MONTH;
	}

	public void setMONTH(int mONTH) {
		MONTH = mONTH;
	}

	public int getYEAR() {
		return YEAR;
	}

	public void setYEAR(int yEAR) {
		YEAR = yEAR;
	}

	public AGENT_DOWN(int iD, String aGENT_NAME, int eVENT_COUNT, String aGENT_IP_FQDN, int aGENT_PORT, Date eVENT_DATE,
			int mONTH, int yEAR) {
		super();
		ID = iD;
		AGENT_NAME = aGENT_NAME;
		EVENT_COUNT = eVENT_COUNT;
		AGENT_IP_FQDN = aGENT_IP_FQDN;
		AGENT_PORT = aGENT_PORT;
		EVENT_DATE = eVENT_DATE;
		MONTH = mONTH;
		YEAR = yEAR;
	}

	public AGENT_DOWN() {
		super();
	}

	@Override
	public String toString() {
		return "AGENT_DOWN [ID=" + ID + ", AGENT_NAME=" + AGENT_NAME + ", EVENT_COUNT=" + EVENT_COUNT
				+ ", AGENT_IP_FQDN=" + AGENT_IP_FQDN + ", AGENT_PORT=" + AGENT_PORT + ", EVENT_DATE=" + EVENT_DATE
				+ ", MONTH=" + MONTH + ", YEAR=" + YEAR + "]";
	} 
	
	
	
}
