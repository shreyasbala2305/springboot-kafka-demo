package com.backendengineering.kafka.consumer;

import com.backendengineering.kafka.event.AppointmentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AppointmentConsumer {

    @KafkaListener(
            topics = "appointments",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consumeAppointment(AppointmentEvent event) {

        System.out.println("================================");
        System.out.println("Appointment event received!");
        System.out.println("Appointment ID : " + event.appointmentId());
        System.out.println("Patient ID     : " + event.patientId());
        System.out.println("Doctor ID      : " + event.doctorId());
        System.out.println("Status         : " + event.status());
        System.out.println("================================");
    }
}