package com.backendengineering.kafka.event;

public record AppointmentEvent(
        Long appointmentId,
        Long patientId,
        Long doctorId,
        String status
) {
}