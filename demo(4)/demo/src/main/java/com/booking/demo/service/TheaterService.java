package com.booking.demo.service;


import com.booking.demo.dto.TheaterDTO;
import com.booking.demo.entity.Theater;
import com.booking.demo.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    // Add Theater
    public Theater addTheater(TheaterDTO theaterDto) {
        Theater theater = new Theater();
        theater.setTheaterName(theaterDto.getTheaterName());
        theater.setLocation(theaterDto.getLocation());
        theater.setCapacity(theaterDto.getCapacity());
        theater.setScreenType(theaterDto.getScreenType());
        return theaterRepository.save(theater);
    }

    // Get Theater by Location
    public List<Theater> getTheatersByLocation(String location) {
        return theaterRepository.findByLocation(location)
                .orElseThrow(() -> new RuntimeException("No theaters found for location: " + location));
    }

    // Update Theater
    public Theater updateTheater(Long id, TheaterDTO theaterDto) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No theater found for id: " + id));

        theater.setTheaterName(theaterDto.getTheaterName());
        theater.setLocation(theaterDto.getLocation());
        theater.setCapacity(theaterDto.getCapacity());
        theater.setScreenType(theaterDto.getScreenType());

        return theaterRepository.save(theater);
    }

    // Delete Theater
    public void deleteTheater(Long id) {
        theaterRepository.deleteById(id);
    }
}
