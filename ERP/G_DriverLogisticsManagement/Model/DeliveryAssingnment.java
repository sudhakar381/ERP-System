package com.example.ERP.G_DriverLogisticsManagement.Model;

import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="delivery_assingment")
public class DeliveryAssingnment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private SalesOrder order; // Reference to Sales Order


    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;


    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;
}
