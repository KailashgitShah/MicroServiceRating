package com.rating_service.Repositories;

import com.rating_service.Entity.RatingEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepo extends MongoRepository<RatingEntity,String> {



    List<RatingEntity> findByUserId(String userId);

    List<RatingEntity> findByHotelId(String hotelId);
}
