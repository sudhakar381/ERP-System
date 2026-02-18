package com.example.ERP.B_SalesProfitSystemOrderCreate.Service;

import com.example.ERP.B_SalesProfitSystemOrderCreate.DTO.SalesOrderItemRequestDTO;
import com.example.ERP.B_SalesProfitSystemOrderCreate.DTO.SalesOrderRequestDTO;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrder;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrderItem;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesProfit;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Repository.SalesOrderRepository;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Repository.SalesProfitRepository;
import com.example.ERP.C_DemandProducts.Model.Product;
import com.example.ERP.C_DemandProducts.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class SalesService {
    public final SalesOrderRepository orderRepo;
    private final SalesProfitRepository profitRepo;
    private final ProductRepository productRepo;
    @Transactional
    public SalesOrder createOrder(SalesOrderRequestDTO dto) {

        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new RuntimeException("Order items required");
        }

        SalesOrder order = new SalesOrder();
        order.setOrderNumber(dto.getOrderNumber());
        order.setCustomerId(dto.getCustomerId());
        order.setStatus(dto.getStatus());
        order.setOrderDate(LocalDate.now());

        List<SalesOrderItem> items = new ArrayList<>();
        double revenue = 0;

        for (SalesOrderItemRequestDTO itemDTO : dto.getItems()) {

            Product product = productRepo.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            SalesOrderItem item = new SalesOrderItem();
            item.setProductId(product.getId());
            item.setQuantity(itemDTO.getQuantity());
            item.setSellingPrice(product.getSellingPrice());
            item.setCostPrice(product.getCostPrice());
            item.setOrder(order);

            revenue += product.getSellingPrice() * itemDTO.getQuantity();
            items.add(item);
        }

        order.setItems(items);
        order.setTotalAmount(revenue);

        SalesOrder savedOrder = orderRepo.save(order);

        // profit
        double cost = revenue * 0.7;
        SalesProfit sp = new SalesProfit();
        sp.setOrder(savedOrder);
        sp.setRevenue(revenue);
        sp.setCost(cost);
        sp.setProfit(revenue - cost);
        profitRepo.save(sp);

        return savedOrder;
    }

    public List<SalesOrder> getAllOrders() {
        return orderRepo.findAll();
    }
}
