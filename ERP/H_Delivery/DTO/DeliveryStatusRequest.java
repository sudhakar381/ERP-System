package com.example.ERP.H_Delivery.DTO;


import com.example.ERP.H_Delivery.Model.DeliveryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeliveryStatusRequest {
    private DeliveryStatus status;
}
