package com.caiotcruz.submanager.scheduler;

import com.caiotcruz.submanager.model.UserSubscription;
import com.caiotcruz.submanager.repository.UserSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class SubscriptionScheduler {

    @Autowired
    private UserSubscriptionRepository subscriptionRepository;

    @Scheduled(fixedDelay = 30000) 
    public void checkExpiredSubscriptions() {
        System.out.println("Bot: Verificando assinaturas vencidas...");

        List<UserSubscription> expired = subscriptionRepository.findAllByStatusAndEndDateBefore("ACTIVE", LocalDateTime.now());

        if (expired.isEmpty()) {
            System.out.println("Bot: Nenhuma assinatura vencida encontrada.");
        } else {
            for (UserSubscription sub : expired) {
                sub.setStatus("INACTIVE");
                subscriptionRepository.save(sub);
                System.out.println("Assinatura " + sub.getId() + " cancelada automaticamente.");
            }
        }
    }
}