package com.rating_service.Controller;

import com.rating_service.Entity.RatingEntity;
import com.rating_service.Service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Rating")
public class RatingController {

    @Autowired
    private RatingService ratingService;
    @PostMapping("/create")
    public ResponseEntity<RatingEntity>create(@RequestBody RatingEntity ratingEntity){
        RatingEntity rating=this.ratingService.crateRating(ratingEntity);
//        return   new ResponseEntity<>(rating, HttpStatus.CREATED);
//           ResponseEntity.ok(ratingService.crateRating(ratingEntity));
        return  ResponseEntity.status(HttpStatus.CREATED).body(rating);
    }

    @GetMapping("/")
    public ResponseEntity<List<RatingEntity>>getAll(){
//        List<RatingEntity> rating=this.ratingService.getAllRatings();
        return   ResponseEntity.ok(ratingService.getAllRatings());
    }

    @GetMapping("/hotels/{HotelId}")
    public ResponseEntity<List<RatingEntity>>getSingleRating(@PathVariable String HotelId){
        return   ResponseEntity.ok(ratingService.getRatingByHotelId(HotelId));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<RatingEntity>>getHotelRating(@PathVariable String userId){
        return   ResponseEntity.ok(ratingService.getSingleRating(userId));
    }
}
