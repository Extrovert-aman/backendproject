package com.atithinivas.hotel.roomservice.service;

import com.atithinivas.hotel.roomservice.dto.HotelDTO;
import com.atithinivas.hotel.roomservice.entity.Hotel;

import java.util.List;

public interface HotelService {
    HotelDTO createHotel(HotelDTO response);
    List<HotelDTO> getAllHotels();
    HotelDTO getHotelById(Long id);
    HotelDTO updateHotel(Long id, Hotel hotelDetails);
    void deleteHotel(Long id);

    // Custom queries
    List<HotelDTO> getHotelsByLocation(String location);
    List<HotelDTO> getHotelsByRating(String rating);
}
