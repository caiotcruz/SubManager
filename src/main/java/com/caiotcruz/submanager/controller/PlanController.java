package com.caiotcruz.submanager.controller;

import com.caiotcruz.submanager.model.SubscriptionPlan;
import com.caiotcruz.submanager.repository.SubscriptionPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

    @Autowired
    private SubscriptionPlanRepository planRepository;

    @PostMapping
    public SubscriptionPlan createPlan(@RequestBody SubscriptionPlan plan) {
        return planRepository.save(plan);
    }

    @GetMapping
    public List<SubscriptionPlan> getAllPlans() {
        return planRepository.findAll();
    }
}