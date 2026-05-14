package com.victory.hotel.app.repository;

import com.victory.hotel.app.entity.Reservation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableMongoRepositories
public interface ReservationRepo extends MongoRepository<Reservation, String> {

    @Query("{'_id': ?0}")
    Reservation findReservationById(String id);


    void deleteById(String id);

//    @Query("{'guestEmail': ?0}")
//    Reservation findReservationByGuestEmail(String email);


//    @Query("{'_id': ?0}")
//    @Update("{'$set':{'guestEmail':?1}}")
//    int updateReservationEmail(Long id, String guestEmail);
}
