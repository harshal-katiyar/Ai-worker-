package com.factory.dashboard;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface EventRepository extends MongoRepository<Event, String> {
    List<Event> findByWorkerIdOrderByTimestampAsc(String workerId);
    List<Event> findByWorkstationIdOrderByTimestampAsc(String workstationId);
}