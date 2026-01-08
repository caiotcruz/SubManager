package com.caiotcruz.submanager.repository;

import com.caiotcruz.submanager.model.User;
import com.caiotcruz.submanager.model.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {

    Optional<UserSubscription> findByUserAndStatus(User user, String status);

    List<UserSubscription> findAllByStatusAndEndDateBefore(String status, LocalDateTime date);
}