
package com.backendengineering.kafka.producer;

import com.backendengineering.kafka.event.AppointmentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class AppointmentProducer {

    private static final String TOPIC = "appointments";

    private final KafkaTemplate<String, AppointmentEvent> kafkaTemplate;

    public AppointmentProducer(
            KafkaTemplate<String, AppointmentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAppointment(AppointmentEvent event) {

        String eventId = java.util.UUID.randomUUID().toString();

        AppointmentEvent eventWithId = new AppointmentEvent(
                eventId,
                event.appointmentId(),
                event.patientId(),
                event.doctorId(),
                event.status()
        );

        String key = eventWithId.appointmentId().toString();

        CompletableFuture<SendResult<String, AppointmentEvent>> future =
                kafkaTemplate.send(TOPIC, key, eventWithId);

        future.whenComplete((result, exception) -> {

            if (exception == null) {
                System.out.println("================================");
                System.out.println("KAFKA MESSAGE ACKNOWLEDGED");
                System.out.println("Event ID  : " + eventId);
                System.out.println("Topic     : "
                        + result.getRecordMetadata().topic());
                System.out.println("Partition : "
                        + result.getRecordMetadata().partition());
                System.out.println("Offset    : "
                        + result.getRecordMetadata().offset());
                System.out.println("Key       : " + key);
                System.out.println("================================");
            } else {
                System.err.println("Kafka message delivery failed!");
                exception.printStackTrace();
            }
        });
    }
}
