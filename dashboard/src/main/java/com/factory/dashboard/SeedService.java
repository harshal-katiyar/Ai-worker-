package com.factory.dashboard;

import org.springframework.stereotype.Service;

@Service
public class SeedService {

    private final WorkerRepository workerRepository;
    private final WorkstationRepository workstationRepository;

    public SeedService(WorkerRepository workerRepository,
                       WorkstationRepository workstationRepository) {
        this.workerRepository = workerRepository;
        this.workstationRepository = workstationRepository;
    }

    public void seed() {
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
    }
}
