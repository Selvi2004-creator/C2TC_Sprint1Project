package com.mall.shoppingmall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shopowner")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService service;

  
    // Register
    @PostMapping("/register")
    public ShopOwner register(@RequestBody ShopOwner owner) {
        return service.register(owner);
    }

    // Get all
    @GetMapping
    public List<ShopOwner> getAll() {
        return service.getAllOwners();
    }

    // Get by id
    @GetMapping("/{id}")
    public ShopOwner getById(@PathVariable Long id) {
        return service.getOwnerById(id);
    }

    // Update
    @PutMapping("/{id}")
    public ShopOwner update(@PathVariable Long id,
                             @RequestBody ShopOwner owner) {
        return service.updateOwner(id, owner);
    }

    // Change password
    @PutMapping("/change-password/{id}")
    public String changePassword(@PathVariable Long id,
                                 @RequestParam String newPassword) {
        service.changePassword(id, newPassword);
        return "Password updated successfully";
    }
    
 // Delete shop owner by id 

    @DeleteMapping("/delete/{id}")
    public String deleteOwner(@PathVariable Long id) {
        service.deleteOwner(id);
        return "Shop owner deleted successfully";
    }


    
    // Login
    @PostMapping("/login")
    public Object login(@RequestBody ShopOwner request) {

        ShopOwner owner = service.login(
                request.getEmail(),
                request.getPassword()
        );

        if (owner == null) {
            return "Invalid email/password or account blocked";
        }

        return owner;
    }


    // Search by email
    @GetMapping("/search")
    public Object searchByEmail(@RequestParam String email) {
        ShopOwner owner = service.getByEmail(email);
        if (owner == null) {
            return "No owner found with email: " + email;
        }
        return owner;
    }
    // Soft delete (Deactivate)
    @PutMapping("/deactivate/{id}")
    public String deactivate(@PathVariable Long id) {
        service.deactivateOwner(id);
        return "Shop owner deactivated";
    }

    // Activate again
    @PutMapping("/activate/{id}")
    public String activate(@PathVariable Long id) {
        service.activateOwner(id);
        return "Shop owner activated";
    }

    // it Count the owners
    @GetMapping("/count")
    public long countOwners() {
        return service.countOwners();
    }

    // Dash board summary
    @GetMapping("/dashboard")
    public Dashboard dashboard() {
        return service.getDashboard();
    }
    
    
 // this mapping for add the revenue and orders
    @PutMapping("/add-revenue/{id}")
    public Object addRevenue(@PathVariable Long id,
                             @RequestParam double revenue,
                             @RequestParam int orders) {
        ShopOwner owner = service.addRevenueAndOrders(id, revenue, orders);
        if (owner == null) return "Owner not found";
        return owner;
    }

}



















//package com.mall.shoppingmall;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/shopowner")
//public class ShopOwnerController {
//
//    @Autowired
//    private ShopOwnerService service;
//
//    // Register
//    @PostMapping("/register")
//    public ShopOwner register(@RequestBody ShopOwner owner) {
//        return service.register(owner);
//    }
//
//    // Get all
//    @GetMapping
//    public List<ShopOwner> getAll() {
//        return service.getAllOwners();
//    }
//
//    // Get by id
//    @GetMapping("/{id}")
//    public ShopOwner getById(@PathVariable Long id) {
//        return service.getOwnerById(id);
//    }
//
//    // Update
//    @PutMapping("/{id}")
//    public ShopOwner update(@PathVariable Long id,
//                             @RequestBody ShopOwner owner) {
//        return service.updateOwner(id, owner);
//    }
//
//    // Change password
//    @PutMapping("/change-password/{id}")
//    public String changePassword(@PathVariable Long id,
//                                 @RequestParam String newPassword) {
//        service.changePassword(id, newPassword);
//        return "Password updated successfully";
//    }
//    
//    @PostMapping("/login")
//    public Object login(@RequestBody ShopOwner request) {
//
//        ShopOwner owner = service.login(
//                request.getEmail(),
//                request.getPassword()
//        );
//
//        if (owner == null) {
//            return "Invalid email/password or account blocked";
//        }
//
//        return owner;
//    }
//
//}
