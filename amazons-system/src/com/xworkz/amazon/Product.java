package com.xworkz.amazon;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Product {

        private  int  productId;
        private String productName;
        private String productDescription;
        private String category;
        private int stockQuantity;
        private  String BrandName;
    }


