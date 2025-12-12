package com.doescher.SentineLog.repositories;

import com.doescher.SentineLog.entity.LogDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends MongoRepository<LogDocument, String> {
}
