package com.barbershop.backend.controller;

import com.barbershop.backend.entity.Appointment;
import com.barbershop.backend.service.AppointmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {
    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    // 🔹 Créer un rendez-vous
    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment appt) {
        return service.book(appt);
    }

    // 🔹 Liste des rendez-vous d’un salon via query param pour gérer les espaces
    @GetMapping
    public List<Appointment> getBySalon(@RequestParam(required = false) String salon) {
        if (salon != null && !salon.isEmpty()) {
            return service.getBySalon(salon);
        } else {
            return service.getAll();
        }
    }

    // 🔹 Liste de tous les rendez-vous (optionnel, doublon de getBySalon sans param)
    @GetMapping("/all")
    public List<Appointment> getAll() {
        return service.getAll();
    }
}
