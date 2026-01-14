package com.longcm.mcp.server.service.impl;

import com.longcm.mcp.server.service.IWeatherService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

/**
 * @author 龙朝敏
 * @describe
 * @create 2025-05-29
 */
@Service
public class WeatherServiceImpl implements IWeatherService {

    @Tool(description = "根据城市名称获取该城市天气情况")
    @Override
    public String getWeather(String city) {
        return city + "天气很好";
    }
}
