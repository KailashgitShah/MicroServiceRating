package com.rating_service.Service;

import com.rating_service.Entity.RatingEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface RatingService {

     RatingEntity crateRating(RatingEntity ratingEntity);

     List<RatingEntity> getAllRatings();

     List<RatingEntity> getSingleRating(String ratingId);

     List<RatingEntity>getRatingByHotelId(String hotelId);


}
