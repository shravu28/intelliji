package com.xworkz.shopingmall;

public class Shop {


        ShoppingMall[] shoppingMalls = new ShoppingMall[6];
        int index;

        public boolean addShoppingMall(ShoppingMall shoppingMall){
            boolean isShoppingMallAdded = false;
            if (shoppingMall !=null){
                shoppingMalls[index++]=shoppingMall;
                isShoppingMallAdded = true;

            }
            else{
                System.out.println("Invalid ShoppingMall");
            }
            return isShoppingMallAdded;

        }
        public void getAllShoppingMall(){
            System.out.println("List of shoppingMall are:");
            for(ShoppingMall shoppingMall:shoppingMalls)
                System.out.println("The shoppingMall is:"+shoppingMall.getShoppingMallId());
        }
    }




