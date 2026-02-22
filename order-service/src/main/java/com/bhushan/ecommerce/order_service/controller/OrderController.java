package com.bhushan.ecommerce.order_service.controller;

import com.bhushan.ecommerce.order_service.InventoryOpenFeignClient;
import com.bhushan.ecommerce.order_service.config.FeaturesEnableConfig;
import com.bhushan.ecommerce.order_service.dto.OrderRequestDto;
import com.bhushan.ecommerce.order_service.dto.OrderRequestItemDto;
import com.bhushan.ecommerce.order_service.service.OrdersService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
@Slf4j
@RefreshScope
public class OrderController {

    private final OrdersService ordersService;

    private final FeaturesEnableConfig featuresEnableConfig;

    @Value("${my.variable}")
    private String myVariable;

    @GetMapping("/helloOrders")
    public String helloOrders(){

        if(featuresEnableConfig.getIsUserTrackingEnabled()){
            return "Hello from Orders Service, user tracking enabled is "+myVariable;
        }
        else{
            return "Hello from Orders Service, user tracking disable is "+myVariable;
        }


    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderRequestDto> createOrder(@RequestHeader("X-User-Id") OrderRequestDto orderRequestDto){
        return ResponseEntity.ok(ordersService.createOrder(orderRequestDto));
    }

    @GetMapping
    public ResponseEntity<List<OrderRequestDto>> getAllOrders(){
        log.info("Fetching all orders via controller");
        return ResponseEntity.ok(ordersService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderRequestDto> getOrderById(@PathVariable Long id){
        log.info("Fetching order by id : {} via controller",id);
        return ResponseEntity.ok(ordersService.getOrderById(id));
    }
}
