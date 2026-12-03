package com.backendengineering.kafka.producer;

import com.backendengineering.kafka.event.AppointmentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AppointmentProducer {

    private static final String TOPIC = "appointments";

    private final KafkaTemplate<String, AppointmentEvent> kafkaTemplate;

    public AppointmentProducer(
            KafkaTemplate<String, AppointmentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointment(AppointmentEvent event) {

        kafkaTemplate.send(TOPIC, event);

        System.out.println("Appointment event sent: " + event);
    }
}