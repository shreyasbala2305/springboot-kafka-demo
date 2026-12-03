package com.backendengineering.kafka.controller;

import com.backendengineering.kafka.event.AppointmentEvent;
import com.backendengineering.kafka.producer.AppointmentProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentProducer appointmentProducer;

    public AppointmentController(
            AppointmentProducer appointmentProducer) {
        this.appointmentProducer = appointmentProducer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishAppointment(
            @RequestBody AppointmentEvent event) {

        appointmentProducer.sendAppointment(event);

        return ResponseEntity.ok(
                "Appointment event published successfully"
        );
    }
}