package com.kafka.consumer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kafka.consumer.ConversionModel;
@Service
public class CurrencyConversionConsumerService {
	
	Logger logger = LoggerFactory.getLogger(CurrencyConversionConsumerService.class);
	
	 @KafkaListener(topics = "currencyConversion", groupId = "currency-conversion-group")
		    public void consume(ConversionModel model) {
		 		logger.info("Message   Id: "+model.getId() +" From : "+model.getFrom()+" To: "+model.getTo()+" quantity: "
		         +model.getQuantity() +" rate  :"+model.getRate()+"  + totalAmount "+model.getTotalAmount());
		        System.out.println("✅ Received message from Kafka:");

		        // Business logic goes here
		        // e.g. save to DB, call another service, etc.
		    }
}
