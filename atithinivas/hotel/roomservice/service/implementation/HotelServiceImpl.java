package com.atithinivas.hotel.roomservice.service.implementation;

import com.atithinivas.hotel.roomservice.dto.HotelDTO;
import com.atithinivas.hotel.roomservice.entity.Hotel;
import com.atithinivas.hotel.roomservice.repository.HotelRepository;
import com.atithinivas.hotel.roomservice.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {
    private final HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }


    @Override
    public HotelDTO createHotel(HotelDTO request) {
      Hotel hotelEntity = new Hotel();
      hotelEntity.setHotelId(request.getHotelId());
      hotelEntity.setName(request.getName());


      Hotel saved = hotelRepository.save(hotelEntity);
      return null;
    }

    @Override
    public List<HotelDTO> getAllHotels() {
        return List.of();
    }

    @Override
    public HotelDTO getHotelById(Long id) {
        return null;
    }

    @Override
    public HotelDTO updateHotel(Long id, Hotel hotelDetails) {
        return null;
    }

    @Override
    public void deleteHotel(Long id) {

    }

    @Override
    public List<HotelDTO> getHotelsByLocation(String location) {
        return List.of();
    }

    @Override
    public List<HotelDTO> getHotelsByRating(String rating) {
        return List.of();
    }

    public HotelRepository getHotelRepository() {
        return hotelRepository;
    }
}
