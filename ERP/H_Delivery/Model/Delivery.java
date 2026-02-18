package com.example.ERP.H_Delivery.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="deliveries")
@Data
@NoArgsConstructor
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String ordernumber;
    private String customername;
    @Column(name="delivery_date")
    @JsonProperty("delivery_date")
    @JsonFormat(shape=JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd")
    private LocalDate deliverydate;
    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;
    private String trackingnumber;
}
