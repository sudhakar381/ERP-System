package com.example.ERP.G_DriverLogisticsManagement.DTO;

import com.example.ERP.G_DriverLogisticsManagement.Model.DeliveryStatus;
import lombok.Data;

@Data
public class DeliveryStatusUpdateRequest {
    private DeliveryStatus status;
}
