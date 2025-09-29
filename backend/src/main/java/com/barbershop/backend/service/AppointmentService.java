package com.barbershop.backend.service;

import com.barbershop.backend.entity.Appointment;
import com.barbershop.backend.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    public Appointment book(Appointment appt) {
        return repo.save(appt);
    }

    public List<Appointment> getBySalon(String salon) {
        return repo.findBySalon(salon);
    }

    public List<Appointment> getAll() {
        return repo.findAll();
    }
}
