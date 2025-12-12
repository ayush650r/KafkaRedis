package com.lwa.order.entity;

import lombok.*;

import java.io.Serializable;


@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orders implements Serializable {

    private String orderId;
    private String productName;
    private String customerName;

}
