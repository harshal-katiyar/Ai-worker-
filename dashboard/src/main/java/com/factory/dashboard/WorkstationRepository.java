package com.factory.dashboard;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface WorkstationRepository extends MongoRepository<Workstation, String> {}