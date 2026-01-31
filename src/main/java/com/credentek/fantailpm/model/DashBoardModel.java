package com.credentek.fantailpm.model;

import java.util.Date;

public class DashBoardModel {
	
	String eventId;
	String activeAgent;
	String agentName;
	String networkDown;
	String machineDown;
	String totalAgent;
	String inactiveAgent;
	String eventDate;
	String eventCount;
	String agentIpFQDN;
	String year;
	String month;
	String startDate;
	String endDate;
	
	
	public String getEventId() {
		return eventId;
	}
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}
	public String getActiveAgent() {
		return activeAgent;
	}
	public void setActiveAgent(String activeAgent) {
		this.activeAgent = activeAgent;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getNetworkDown() {
		return networkDown;
	}
	public void setNetworkDown(String networkDown) {
		this.networkDown = networkDown;
	}
	public String getMachineDown() {
		return machineDown;
	}
	public void setMachineDown(String machineDown) {
		this.machineDown = machineDown;
	}
	public String getTotalAgent() {
		return totalAgent;
	}
	public void setTotalAgent(String totalAgent) {
		this.totalAgent = totalAgent;
	}
	public String getInactiveAgent() {
		return inactiveAgent;
	}
	public void setInactiveAgent(String inactiveAgent) {
		this.inactiveAgent = inactiveAgent;
	}
	public String getEventDate() {
		return eventDate;
	}
	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}
	public String getEventCount() {
		return eventCount;
	}
	public void setEventCount(String eventCount) {
		this.eventCount = eventCount;
	}
	public String getAgentIpFQDN() {
		return agentIpFQDN;
	}
	public void setAgentIpFQDN(String agentIpFQDN) {
		this.agentIpFQDN = agentIpFQDN;
	}
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public DashBoardModel() {
		super();
	}
	
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	
	
	@Override
	public String toString() {
		return "DashBoardModel [eventId=" + eventId + ", activeAgent=" + activeAgent + ", agentName=" + agentName
				+ ", networkDown=" + networkDown + ", machineDown=" + machineDown + ", totalAgent=" + totalAgent
				+ ", inactiveAgent=" + inactiveAgent + ", eventDate=" + eventDate + ", eventCount=" + eventCount
				+ ", agentIpFQDN=" + agentIpFQDN + ", year=" + year + ", month=" + month + "]";
	}
	
}
