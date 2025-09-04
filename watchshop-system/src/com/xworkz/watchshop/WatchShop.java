package com.xworkz.watchshop;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WatchShop {

    private  int  watchShopId;
    private String watchShopName;
    private String warrantyPeriod;
    private String address;
    private int stockQuantity;
    private  String BrandName;

}
