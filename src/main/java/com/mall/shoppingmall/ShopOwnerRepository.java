package com.mall.shoppingmall;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Long> {

   
    ShopOwner findByEmail(String email);
    long countByActiveTrue();
    long countByActiveFalse();
}














//package com.mall.shoppingmall;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Long> {
//    ShopOwner findByEmail(String email);
//}
