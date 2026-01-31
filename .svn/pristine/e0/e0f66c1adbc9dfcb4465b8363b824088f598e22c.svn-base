package com.credentek.fantailpm.util;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.credentek.fantailpm.Entity.GenParameterMst;
import com.credentek.fantailpm.Repository.GenParameterMstRepository;

@Component
public class DataLoader implements CommandLineRunner  {

	private final GenParameterMstRepository parameterRepository;

	private static final Map<String, String> parameterMap = new HashMap<>();

	@Autowired
	public DataLoader(GenParameterMstRepository parameterRepository) {
		this.parameterRepository = parameterRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		loadData();
	}

	@Scheduled(fixedRate = 3000) // Refresh every 30 seconds (adjust as needed)
	public void refreshData() throws IllegalArgumentException, IllegalAccessException {
		loadData();
	}

	private void loadData() throws IllegalArgumentException, IllegalAccessException {
		List<GenParameterMst> parameters = parameterRepository.findAll();
		for (GenParameterMst parameter : parameters) {
			String parameterName = parameter.getParameterName(); // Assuming you have a method to get parameter name
			String parameterValue = parameter.getParameterValue(); // Assuming you have a method to get parameter value
			parameterMap.put(parameterName, parameterValue);
		}
	}

	public static Map<String, String> getParameterMap() {
		return parameterMap;
	}
}
