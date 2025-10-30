package com.aditya.bustracking.Repository;

import com.aditya.bustracking.Model.LocationUpdate;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LocationUpdateRepository extends MongoRepository<LocationUpdate, String> {
    List<LocationUpdate> findByBusIdOrderByTimestampDesc(String busId);
    List<LocationUpdate> findByBusNumberOrderByTimestampDesc(String busNumber);
    LocationUpdate findFirstByBusIdOrderByTimestampDesc(String busId);
}