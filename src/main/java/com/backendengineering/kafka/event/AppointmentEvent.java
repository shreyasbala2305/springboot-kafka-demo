package com.backendengineering.kafka.event;

public record AppointmentEvent(
        String eventId,
        Long appointmentId,
        Long patientId,
        Long doctorId,
        String status
) {
}