package com.swiftpass.app.service;



import com.swiftpass.app.model.Venue;
import com.swiftpass.app.repository.VenueRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {

    private final VenueRepo venueRepository;

    public VenueService(VenueRepo venueRepository) {
        this.venueRepository = venueRepository;
    }

    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }

    public Venue getVenueById(Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found with id " + id));
    }

    public Venue createVenue(Venue venue) {
        return venueRepository.save(venue);
    }

    public Venue updateVenue(Long id, Venue updatedVenue) {
        Venue venue = getVenueById(id);
        venue.setName(updatedVenue.getName());
        venue.setLocation(updatedVenue.getLocation());
        venue.setDescription(updatedVenue.getDescription());
        venue.setTotalTickets(updatedVenue.getTotalTickets());
        venue.setPrice(updatedVenue.getPrice());
        return venueRepository.save(venue);
    }

    public void deleteVenue(Long id) {
        venueRepository.deleteById(id);
    }
}
