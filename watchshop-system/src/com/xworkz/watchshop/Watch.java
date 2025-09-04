package com.xworkz.watchshop;


public class Watch {


        WatchShop[] watchShops = new WatchShop[6];
        int index;

        public boolean addWatchShop(WatchShop watchShop){
            boolean isWatchShopAdded = false;
            if (watchShop !=null){
                watchShops[index++]=watchShop;
                isWatchShopAdded = true;

            }
            else{
                System.out.println("Invalid WatchShop");
            }
            return isWatchShopAdded;

        }
        public void getAllWatchShop(){
            System.out.println("List of watchShop are:");
            for(WatchShop watchShop:watchShops);

        }
    }






