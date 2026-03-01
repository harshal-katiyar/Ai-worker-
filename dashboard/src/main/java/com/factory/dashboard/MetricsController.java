package com.factory.dashboard;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/metrics")
@CrossOrigin(origins = "*")
public class MetricsController {

    @GetMapping("/factory")
    public Map<String, Object> factoryMetrics() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalWorkers", 3);
        data.put("activeWorkstations", 3);
        data.put("totalProduction", 135);
        data.put("efficiency", "85%");
        return data;
    }

    @GetMapping("/worker")
    public List<Map<String, Object>> workerMetrics() {
        List<Map<String, Object>> workers = new ArrayList<>();

        Map<String, Object> w1 = new HashMap<>();
        w1.put("workerId", "W1");  // ✅ consistent string IDs
        w1.put("name", "Rahul");
        w1.put("tasksCompleted", 50);
        w1.put("efficiency", "90%");
        workers.add(w1);

        Map<String, Object> w2 = new HashMap<>();
        w2.put("workerId", "W2");
        w2.put("name", "Priya");
        w2.put("tasksCompleted", 45);
        w2.put("efficiency", "88%");
        workers.add(w2);

        Map<String, Object> w3 = new HashMap<>();
        w3.put("workerId", "W3");
        w3.put("name", "Amit");
        w3.put("tasksCompleted", 40);
        w3.put("efficiency", "80%");
        workers.add(w3);

        return workers;
    }

    @GetMapping("/workstation")
    public List<Map<String, Object>> workstationMetrics() {
        List<Map<String, Object>> stations = new ArrayList<>();

        Map<String, Object> s1 = new HashMap<>();
        s1.put("stationId", "S1");
        s1.put("stationName", "Station A");
        s1.put("status", "Active");
        s1.put("load", "75%");
        stations.add(s1);

        Map<String, Object> s2 = new HashMap<>();
        s2.put("stationId", "S2");
        s2.put("stationName", "Station B");
        s2.put("status", "Idle");
        s2.put("load", "0%");
        stations.add(s2);

        Map<String, Object> s3 = new HashMap<>();
        s3.put("stationId", "S3");
        s3.put("stationName", "Station C");
        s3.put("status", "Active");
        s3.put("load", "60%");
        stations.add(s3);

        return stations;
    }
}