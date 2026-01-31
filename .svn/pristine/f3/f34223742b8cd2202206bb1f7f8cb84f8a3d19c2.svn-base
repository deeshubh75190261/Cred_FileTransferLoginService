package com.credentek.fantailpm.common;

import java.util.Map;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.contrib.json.classic.JsonLayout;

public class CustomJsonLayout extends JsonLayout {
    @Override
    protected void addCustomDataToJsonMap( Map<String, Object> map,ILoggingEvent event) {
        super.addCustomDataToJsonMap(map,event);
        map.put("lineNumber", event.getCallerData()[0].getLineNumber());
    }
}
