package com.caiotcruz.submanager.service;

import com.caiotcruz.submanager.dto.SubscriptionDTO;
import com.caiotcruz.submanager.model.SubscriptionPlan;
import com.caiotcruz.submanager.model.User;
import com.caiotcruz.submanager.model.UserSubscription;
import com.caiotcruz.submanager.repository.SubscriptionPlanRepository;
import com.caiotcruz.submanager.repository.UserRepository;
import com.caiotcruz.submanager.repository.UserSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SubscriptionService {

    @Autowired
    private UserSubscriptionRepository subscriptionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubscriptionPlanRepository planRepository;

    public UserSubscription createSubscription(SubscriptionDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        SubscriptionPlan plan = planRepository.findById(dto.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plano não encontrado!"));

        if (subscriptionRepository.findByUserAndStatus(user, "ACTIVE").isPresent()) {
            throw new RuntimeException("Esse usuário já possui uma assinatura ativa!");
        }

        UserSubscription sub = new UserSubscription();
        sub.setUser(user);
        sub.setPlan(plan);
        sub.setStartDate(LocalDateTime.now());
        sub.setEndDate(LocalDateTime.now().plusDays(30));
        sub.setStatus("ACTIVE");
       
        return subscriptionRepository.save(sub);
    }

    public java.util.List<UserSubscription> findAll() {
        return subscriptionRepository.findAll();
    }
}