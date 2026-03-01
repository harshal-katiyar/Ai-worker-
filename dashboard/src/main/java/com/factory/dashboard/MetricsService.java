package com.factory.dashboard;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MetricsService {

    public Map<String, Object> calculateWorkerMetrics(String workerId, List<Event> events) {
        Map<String, Object> map = new HashMap<>();
        map.put("workerId", workerId);
        map.put("name", "Worker " + workerId);
        int totalProducts = events.stream()
                .filter(e -> "product_count".equals(e.getEventType()))
                .mapToInt(Event::getCount).sum();
        map.put("tasksCompleted", totalProducts);
        map.put("efficiency", "90%"); // mock value
        return map;
    }

    public Map<String, Object> calculateWorkstationMetrics(String stationId, List<Event> events) {
        Map<String, Object> map = new HashMap<>();
        map.put("stationId", stationId);
        map.put("stationName", "Station " + stationId);
        map.put("load", "80%"); // mock
        map.put("status", "Active");
        return map;
    }

    public Map<String, Object> calculateFactoryMetrics(List<Map<String, Object>> workerMetricsList) {
        Map<String, Object> map = new HashMap<>();
        map.put("totalWorkers", workerMetricsList.size());
        map.put("activeWorkstations", 6);
        int totalProduction = workerMetricsList.stream()
                .mapToInt(m -> (int) m.get("tasksCompleted")).sum();
        map.put("totalProduction", totalProduction);
        map.put("efficiency", "85%");
        return map;
    }
}