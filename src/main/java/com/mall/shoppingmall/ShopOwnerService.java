package com.mall.shoppingmall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository repository;

  

    public ShopOwner register(ShopOwner owner) {
        return repository.save(owner);
    }

    public List<ShopOwner> getAllOwners() {
        return repository.findAll();
    }

    public ShopOwner getOwnerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ShopOwner updateOwner(Long id, ShopOwner updated) {
        ShopOwner owner = getOwnerById(id);
        owner.setName(updated.getName());
        owner.setEmail(updated.getEmail());
        return repository.save(owner);
    }

    public void changePassword(Long id, String newPassword) {
        ShopOwner owner = getOwnerById(id);
        owner.setPassword(newPassword);
        repository.save(owner);
    }
    
 // Delete shop owner
    public void deleteOwner(Long id) {
        repository.deleteById(id);
    }

    
    public ShopOwner login(String email, String password) {
        ShopOwner owner = repository.findByEmail(email);

        if (owner == null) {
            return null;
        }

        if (!owner.getPassword().equals(password)) {
            return null;
        }

        if (!owner.isActive()) {
            return null;
        }

        return owner;
    }

    // Search by email
    public ShopOwner getByEmail(String email) {
        return repository.findByEmail(email);
    }

    // Soft delete (Deactivate)
    public void deactivateOwner(Long id) {
        ShopOwner owner = getOwnerById(id);
        owner.setActive(false);
        repository.save(owner);
    }

    public void activateOwner(Long id) {
        ShopOwner owner = getOwnerById(id);
        owner.setActive(true);
        repository.save(owner);
    }

    // it return the total count shop owners
    public long countOwners() {
        return repository.count();
    }

   
    public Dashboard getDashboard() {
        List<ShopOwner> list = repository.findAll();

        long total = list.size();
        long active = list.stream().filter(ShopOwner::isActive).count();
        double revenue = list.stream().mapToDouble(ShopOwner::getTotalRevenue).sum();
        int orders = list.stream().mapToInt(ShopOwner::getTotalOrders).sum();

        return new Dashboard(total, active, revenue, orders);
    }
    
 // Add revenue and orders to a shop owner
    public ShopOwner addRevenueAndOrders(Long id, double revenue, int orders) {
        ShopOwner owner = getOwnerById(id);
        if (owner == null) return null;

        owner.setTotalRevenue(owner.getTotalRevenue() + revenue);
        owner.setTotalOrders(owner.getTotalOrders() + orders);
        return repository.save(owner);
    }

}





















//
//package com.mall.shoppingmall;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ShopOwnerService {
//
//    @Autowired
//    private ShopOwnerRepository repository;
//
//    public ShopOwner register(ShopOwner owner) {
//        return repository.save(owner);
//    }
//
//    public List<ShopOwner> getAllOwners() {
//        return repository.findAll();
//    }
//
//    public ShopOwner getOwnerById(Long id) {
//        return repository.findById(id).orElse(null);
//    }
//
//    public ShopOwner updateOwner(Long id, ShopOwner updated) {
//        ShopOwner owner = getOwnerById(id);
//        owner.setName(updated.getName());
//        owner.setEmail(updated.getEmail());
//        return repository.save(owner);
//    }
//
//    public void changePassword(Long id, String newPassword) {
//        ShopOwner owner = getOwnerById(id);
//        owner.setPassword(newPassword);
//        repository.save(owner);
//    }
//    
//    public ShopOwner login(String email, String password) {
//        ShopOwner owner = repository.findByEmail(email);
//
//        if (owner == null) {
//            return null;
//        }
//
//        if (!owner.getPassword().equals(password)) {
//            return null;
//        }
//
//        if (!owner.isActive()) {
//            return null;
//        }
//
//        return owner;
//    }
//
//}
