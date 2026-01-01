package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository <Ticket, Long>{

   List <Ticket> findByProjectionId(Long projectionId);

   List<Ticket> findByProjectionIdAndSeatIdIn(Long projectionId, List<Long> seatIds);

}
