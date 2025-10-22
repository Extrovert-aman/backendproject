package com.atithinivas.hotel.roomservice.controller;

import com.atithinivas.hotel.roomservice.dto.HotelDTO;
import com.atithinivas.hotel.roomservice.entity.Hotel;
import com.atithinivas.hotel.roomservice.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // ✅ Create Hotel
    @PostMapping
    public ResponseEntity<HotelDTO> createHotel(@RequestBody HotelDTO hotel) {
        return ResponseEntity.ok(hotelService.createHotel(hotel));
    }

    // ✅ Get All Hotels
    @GetMapping
    public ResponseEntity<List<HotelDTO>> getAllHotels() {
        return ResponseEntity.ok(hotelService.getAllHotels());
    }

    // ✅ Get Hotel by ID
    @GetMapping("/{id}")
    public ResponseEntity<HotelDTO> getHotelById(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getHotelById(id));
    }

    // ✅ Update Hotel
    @PutMapping("/{id}")
    public ResponseEntity<HotelDTO> updateHotel(@PathVariable Long id, @RequestBody Hotel hotel) {
        return ResponseEntity.ok(hotelService.updateHotel(id, hotel));
    }

    // ✅ Delete Hotel
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.ok("Hotel deleted successfully");
    }

    // ✅ Get Hotels by Location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<HotelDTO>> getHotelsByLocation(@PathVariable String location) {
        return ResponseEntity.ok(hotelService.getHotelsByLocation(location));
    }

    // ✅ Get Hotels by Rating
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<HotelDTO>> getHotelsByRating(@PathVariable String rating) {
        return ResponseEntity.ok(hotelService.getHotelsByRating(rating));
    }
}