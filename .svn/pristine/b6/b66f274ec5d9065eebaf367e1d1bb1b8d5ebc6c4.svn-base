package com.credentek.fantailpm.dao;

import java.util.Date;
import java.util.List;
import com.credentek.fantailpm.Entity.FTP_AGENT_HEARTBEATS_AUDIT_TRIAL;
import com.credentek.fantailpm.Entity.FTP_AGENT_MST;
import com.credentek.fantailpm.Entity.FTP_PRISM_DASHBOARD_DTL;

public interface DashDao {

	List<FTP_PRISM_DASHBOARD_DTL> getAllData();

	List<String> getMachineNameList();

	String[] getDstNametLst(String machineName, int hour);

	String[] getSrcNametLst(String machineName, int hour);

	List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> getByMachineNamelst(String machineName);

	List<FTP_PRISM_DASHBOARD_DTL> getsphereDataSetlst();

	String getVolume(String contvolume);

	String getSrcDstVolume(String srcVolume);

	String getReliability(String mgrSrcReliab);

	String getColor(double mgrSrcReliabSiz);

	List<FTP_AGENT_MST> getftpAgentMstList(String machineName);

	List<FTP_AGENT_HEARTBEATS_AUDIT_TRIAL> getFtpAgentHeartBeatlst(String machineName, Date startCurrDate, Date endTimeDiffDate);

	List<Double> findMinFreeRAM(String machineName, Date startCurrDate, Date endTimeDiffDate);



}
