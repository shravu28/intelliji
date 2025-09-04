package com.xworkz.shopingmall;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShoppingMall {
    private  int  shoppingMallId;
    private String shoppingMallName;
    private String closingHours;
    private String opingHours;
    private String address;
    private  String BrandName;


}
