package com.example.ERP.H_Delivery.Service;

import com.example.ERP.H_Delivery.Model.Delivery;
import com.example.ERP.H_Delivery.Model.DeliveryStatus;
import com.example.ERP.H_Delivery.Repository.DeliveryRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor

public class ProductDeliveryService {

    private final DeliveryRepository deliveryRepository;

    public Delivery saveDelivery(Delivery delivery) {
        delivery.setStatus(DeliveryStatus.PENDING);
        return  deliveryRepository.save(delivery);
    }

    public List<Delivery> getDeliveriesByDateRange(LocalDate from, LocalDate to) {
        return deliveryRepository.findBydeliverydateBetween(from,to);
    }
    @Transactional
    public Delivery updateDeliveryStatus(Long id, DeliveryStatus status) {
         Delivery delivery = deliveryRepository.findById(id).orElseThrow(()->new RuntimeException("Delivery not found"));
         delivery.setStatus(status);
         return delivery;
    }

    //delivery verfication runsdaily

    @Scheduled(cron="0 0 0 * * ?")
    @Transactional
    public void autoverifydeliveries(){
        List<Delivery> deliveries = deliveryRepository.findAll();
        for(Delivery delivery:deliveries){
            if(delivery.getDeliverydate().isBefore(LocalDate.now())&&delivery.getStatus()==DeliveryStatus.IN_TRANSIT){
                delivery.setStatus(DeliveryStatus.FAILED);
            }
        }
    }
}
