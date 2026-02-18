package com.example.ERP.C_DemandProducts.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class HighDemandProductDTO {
    private Long productId;
  //  private String productname;
    private Long totalsold;

    public HighDemandProductDTO(Long productId, Long totalsold) {
        this.productId = productId;
        this.totalsold = totalsold;
    }
}
