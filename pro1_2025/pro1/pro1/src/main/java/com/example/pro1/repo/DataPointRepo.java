package com.example.pro1.repo;

import com.example.pro1.model.DataPoint;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface DataPointRepo extends MongoRepository<DataPoint, String> {
    Optional<DataPoint> findByX(Integer x);
}