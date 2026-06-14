
package com.example.ecommerce.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderCreateDTO {
    private Long userId;
    private String address;
    private String receiver;
    private String phone;
    private List<OrderItemDTO> items;

    @Data
    public static class OrderItemDTO {
        private Long productId;
        private Integer quantity;
    }
}
