package com.codewithsamboudouc.backendhelpdeskai.repository;

import com.codewithsamboudouc.backendhelpdeskai.entity.TicketCommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketCommentRepository extends JpaRepository<TicketCommentEntity, Long> {
    List<TicketCommentEntity> findByTicketId(Long ticketId);
}
