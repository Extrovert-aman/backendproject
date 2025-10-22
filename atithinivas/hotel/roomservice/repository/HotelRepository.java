package com.atithinivas.hotel.roomservice.repository;

import com.atithinivas.hotel.roomservice.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel ,Long> {

//    // Custom query to find hotels by location
//    List<Hotel> findByLocation(String location);
//
//    // Optional: find hotels by rating
//    List<Hotel> findByRating(String rating);
}
