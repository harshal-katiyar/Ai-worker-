package com.factory.dashboard;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/seed")
@CrossOrigin(origins = "*")
public class SeedController {

    private final WorkerRepository workerRepository;
    private final WorkstationRepository workstationRepository;
    private final EventRepository eventRepository;

    public SeedController(WorkerRepository workerRepository,
                          WorkstationRepository workstationRepository,
                          EventRepository eventRepository) {
        this.workerRepository = workerRepository;
        this.workstationRepository = workstationRepository;
        this.eventRepository = eventRepository;
    }

    @PostMapping
    public String seed() {

        workerRepository.deleteAll();
        workstationRepository.deleteAll();
        eventRepository.deleteAll();

        for (int i = 1; i <= 6; i++) {
            Worker w = new Worker();
            w.setWorkerId("W" + i);
            w.setName("Worker " + i);
            workerRepository.save(w);

            Workstation s = new Workstation();
            s.setStationId("S" + i);
            s.setName("Station " + i);
            workstationRepository.save(s);
        }

        List<Event> events = Arrays.asList(
            new Event() {{ setWorkerId("W1"); setWorkstationId("S1"); setEventType("working"); setConfidence(0.95); setCount(1); setTimestamp(LocalDateTime.parse("2026-03-01T09:00:00")); }},
            new Event() {{ setWorkerId("W1"); setWorkstationId("S1"); setEventType("product_count"); setConfidence(0.98); setCount(15); setTimestamp(LocalDateTime.parse("2026-03-01T09:30:00")); }},
            new Event() {{ setWorkerId("W2"); setWorkstationId("S2"); setEventType("working"); setConfidence(0.93); setCount(1); setTimestamp(LocalDateTime.parse("2026-03-01T09:05:00")); }}
            // 🔹 Add all remaining events here
        );

        eventRepository.saveAll(events);

        return "Seeded Workers, Workstations & Events Successfully!";
    }
}