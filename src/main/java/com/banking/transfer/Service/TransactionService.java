package com.banking.transfer.Service;

import com.banking.transfer.DTO.Response;
import com.banking.transfer.DTO.Transaction;
import com.banking.transfer.DTO.TransactionMapper;
import com.banking.transfer.Entity.TransactionEntity;
import com.banking.transfer.Entity.TransactionType;
import com.banking.transfer.Repository.TransactionRepo;
import com.google.cloud.spring.pubsub.core.subscriber.PubSubSubscriberTemplate;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Slf4j
public class TransactionService {



    private final PubSubSubscriberTemplate subscriberTemplate;
    private final ObjectMapper objectMapper;

    private final  DatabaseService databaseService;

    private final String subscription;

    public TransactionService(
            PubSubSubscriberTemplate subscriberTemplate,
            ObjectMapper objectMapper,
            DatabaseService databaseService,
            @Value("${app.pubsub.subscription}") String subscription) {
        this.subscriberTemplate = subscriberTemplate;
        this.objectMapper = objectMapper;
        this.subscription = subscription;

        this.databaseService = databaseService;
    }

    @PostConstruct
    public void subscribe() {
        subscriberTemplate.subscribe(subscription, message -> {
            try {
                String payload = message.getPubsubMessage().getData().toStringUtf8();
                Transaction tx = objectMapper.readValue(payload, Transaction.class);
                log.info("In consumer the transaction is: "+ tx);

                if(TransactionType.WITHDRAW.equals(tx.type())) databaseService.withDrawMoney(tx);
                else if (TransactionType.DEPOSIT.equals(tx.type())) databaseService.depositMoney(tx);
                message.ack();
            } catch (Exception e) {
                log.info("Error in processing subscribed template: "+ e.getMessage());
                message.nack();
            }
        });
    }




}
