package com.credentek.fantailpm.Service;

import java.util.List;
import com.credentek.fantailpm.Entity.FTP_PRISM_DASHBOARD_DTL;
import com.credentek.fantailpm.model.Ftp_Agent_HeartBeat_AuditTrail;
import net.sf.json.JSONObject;

public interface DashService {

	List<FTP_PRISM_DASHBOARD_DTL> getAllData();

	List<String> getMachineNameList();

	JSONObject StackLine(Ftp_Agent_HeartBeat_AuditTrail faha);

	JSONObject sphereDataSet();

}
