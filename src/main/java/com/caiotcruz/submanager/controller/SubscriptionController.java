package com.caiotcruz.submanager.controller;

import com.caiotcruz.submanager.dto.SubscriptionDTO;
import com.caiotcruz.submanager.model.UserSubscription;
import com.caiotcruz.submanager.service.SubscriptionService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @PostMapping
    public UserSubscription createSubscription(@Valid @RequestBody SubscriptionDTO dto) {
        return subscriptionService.createSubscription(dto);
    }

    @GetMapping
    public java.util.List<UserSubscription> findAllSubscriptions() {
        return subscriptionService.findAll();
    }
}