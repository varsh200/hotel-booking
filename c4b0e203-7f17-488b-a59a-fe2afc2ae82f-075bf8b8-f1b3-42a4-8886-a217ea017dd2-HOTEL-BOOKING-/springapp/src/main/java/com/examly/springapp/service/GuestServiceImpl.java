package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {

    private final GuestRepo guestRepo;

    public GuestServiceImpl(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;
    }

    @Override
    public Guest addGuest(Guest guest) {
        return guestRepo.save(guest);
    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }

    @Override
    public Guest getGuestById(Long id) {
        return guestRepo.findById(id).orElse(null);
    }

    @Override
    public Guest updateGuest(Long id, Guest guest) {

        if (guestRepo.findById(id).isPresent()) {
            Guest g = guestRepo.findById(id).get();
            g.setName(guest.getName());
            g.setEmail(guest.getEmail());
            g.setPhone(guest.getPhone());
            return guestRepo.save(g);
        }
        return null;
    }
    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }
    @Override
public List<Guest> getGuestByEmail(String email) {
    return guestRepo.findByEmail(email);
}

}
