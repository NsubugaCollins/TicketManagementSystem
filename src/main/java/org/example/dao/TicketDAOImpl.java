package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.entity.Ticket;
import org.example.enums.TicketCategory;
import org.example.enums.TicketStatus;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public class TicketDAOImpl extends GenericDAOImpl<Ticket, Long> implements TicketDAO{
    @Override
    public Optional<Ticket> findByTicketNumber(String ticketNumber) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Ticket ticket = session.createQuery("FROM Ticket t where t.ticketNumber = :num", Ticket.class)
                    .setParameter("num", ticketNumber).uniqueResult();
            return Optional.ofNullable(ticket);
        }
    }

    @Override
    public List<Ticket> findByStatus(TicketStatus status) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Ticket t WHERE t.status= :status", Ticket.class)
                    .setParameter("status", status).getResultList();
        }
    }

    @Override
    public List<Ticket> findByCategory(TicketCategory category) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Ticket t WHERE t.category = :category", Ticket.class)
                    .setParameter("category", category).getResultList();
        }
    }

    @Override
    public List<Ticket> search(String keyword) {
    try(Session session = HibernateUtil.getSessionFactory().openSession()){
        return session.createQuery("""
FROM Ticket t WHERE lower(t.customerName) LIKE lower(:kw) 
OR lower(t.ticketNumber) LIKE lower(:kw) 
OR lower(t.email) LIKE lower(:kw)""", Ticket.class)
                .setParameter("kw", "%" + keyword + "%").getResultList();
    }
    }
}
