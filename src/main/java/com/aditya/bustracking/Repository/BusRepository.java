package com.aditya.bustracking.Repository;

import com.aditya.bustracking.Model.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends MongoRepository<Bus, String> {
    Optional<Bus> findByBusNumber(String busNumber);
    List<Bus> findByDriverId(String driverId);
    List<Bus> findByCurrentStatus(Bus.BusStatus status);

    @Query("{ 'currentLocation' : { $near : { $geometry : { type: 'Point', coordinates: [?0, ?1] }, $maxDistance: ?2 } } }")
    List<Bus> findNearbyBuses(Double longitude, Double latitude, Double maxDistance);

    List<Bus> findByDriverName(String username);
}