package com.rating_service.ServiceImpl;

import com.rating_service.Entity.RatingEntity;
import com.rating_service.Repositories.RatingRepo;
import com.rating_service.Service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
     private RatingRepo ratingRepo;
    @Override
    public RatingEntity crateRating(RatingEntity ratingEntity) {
         return  this.ratingRepo.save(ratingEntity);

    }

    @Override
    public List<RatingEntity> getAllRatings() {
        return this.ratingRepo.findAll();
    }

    @Override
    public List<RatingEntity> getSingleRating(String ratingId) {
        return this.ratingRepo.findByUserId(ratingId);
    }

    @Override
    public List<RatingEntity> getRatingByHotelId(String hotelId) {
        return this.ratingRepo.findByHotelId(hotelId);
    }
}
