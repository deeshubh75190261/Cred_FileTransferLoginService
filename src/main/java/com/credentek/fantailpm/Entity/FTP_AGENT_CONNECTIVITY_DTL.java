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
@Table(name = "FTP_AGENT_CONNECTIVITY_DTL")
public class FTP_AGENT_CONNECTIVITY_DTL {
	
	@Id
	@Column(name = "ID")
	private int ID; 
	
	@Column(name = "NAME")
	private String NAME;
	
	@Column(name = "EVENT_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	@DateTimeFormat(pattern = "dd-MM-yy HH:mm:ss")
	private Date EVENT_DATE;
	
	@Column(name = "EVENT_TYPE")
	private String EVENT_TYPE;

	
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getNAME() {
		return NAME;
	}

	public void setNAME(String nAME) {
		NAME = nAME;
	}

	public Date getEVENT_DATE() {
		return EVENT_DATE;
	}

	public void setEVENT_DATE(Date eVENT_DATE) {
		EVENT_DATE = eVENT_DATE;
	}

	public String getEVENT_TYPE() {
		return EVENT_TYPE;
	}

	public void setEVENT_TYPE(String eVENT_TYPE) {
		EVENT_TYPE = eVENT_TYPE;
	}

	public FTP_AGENT_CONNECTIVITY_DTL() {
		super();
	}

	@Override
	public String toString() {
		return "FTP_AGENT_CONNECTIVITY_DTL [ID=" + ID + ", NAME=" + NAME + ", EVENT_DATE=" + EVENT_DATE
				+ ", EVENT_TYPE=" + EVENT_TYPE + "]";
	}

	public FTP_AGENT_CONNECTIVITY_DTL(int iD, String nAME, Date eVENT_DATE, String eVENT_TYPE) {
		super();
		ID = iD;
		NAME = nAME;
		EVENT_DATE = eVENT_DATE;
		EVENT_TYPE = eVENT_TYPE;
	}
	
	
	
}
