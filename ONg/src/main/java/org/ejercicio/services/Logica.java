package org.ejercicio.services;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.ejercicio.dto.AsignarDonacionIN;
import org.ejercicio.dto.RecaudadoPorCategoriaYEstadoOUT;
import org.ejercicio.dto.RecaudadoPorTipoOUT;
import org.ejercicio.dto.RegistrarDonacionIN;
import org.ejercicio.enums.Status;
import org.ejercicio.models.Donation;
import org.ejercicio.models.DonationAssignment;
import org.ejercicio.utils.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class Logica {
    private static Logica instance;

    private Logica() {
    }

    public static Logica getInstance() {
        if (instance == null) {
            instance = new Logica();
        }
        return instance;
    }

    public boolean registrarDonacion (RegistrarDonacionIN dto){
        try(Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Donation donation = new Donation(
                    dto.getNombre(),
                    dto.getTipoDonante(),
                    dto.getMonto(),
                    dto.getFechaDonacion(),
                    dto.getCategoria(),
                    Status.RECEIVED
            );
            session.persist(donation);

            session.getTransaction().commit();
            return true;
        }
    }

    public boolean asignarDonacion (AsignarDonacionIN dto){
        try(Session session = HibernateUtil.getSession()){
            session.beginTransaction();
            Donation donation = session.get(Donation.class, dto.getIdDonacion());

            if(donation == null){
                return  false;
            }

            if(donation.getStatus() != Status.RECEIVED){
                return false;
            }

            DonationAssignment assignment = new DonationAssignment(
                    donation,
                    dto.getNotes(),
                    dto.getFechaAsignacion()
            );

            session.persist(assignment);
            donation.getAssignments().add(assignment);
            donation.setStatus(Status.ASSIGNED);
            session.merge(donation);

            session.getTransaction().commit();
        }
        return true;
    }

    public List<RecaudadoPorTipoOUT> recaudadoPorTipo (){
        try(Session session = HibernateUtil.getSession()){
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<RecaudadoPorTipoOUT> query = cb.createQuery(RecaudadoPorTipoOUT.class);
            Root<Donation> root = query.from(Donation.class);
            query.multiselect(
                    root.get("donorType"),
                    cb.count(root),
                    cb.sum(root.get("amount"))
            );
            query.groupBy(root.get("donorType"));
            query.orderBy(cb.desc(cb.sum(root.get("amount"))));
            return session.createQuery(query).getResultList();
        }
    }

    public List<RecaudadoPorCategoriaYEstadoOUT> recaudadoPorCategoriaYEstado (){
        try(Session session = HibernateUtil.getSession()){
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<RecaudadoPorCategoriaYEstadoOUT> query = cb.createQuery(RecaudadoPorCategoriaYEstadoOUT.class);
            Root<Donation> root = query.from(Donation.class);
            query.multiselect(
                    root.get("category"),
                    cb.sum(
                            cb.<Long>selectCase()
                                    .when(cb.equal(root.get("status"), Status.RECEIVED), 1L)
                                    .otherwise(0L)
                    ),
                    cb.sum(
                            cb.<Long>selectCase()
                                    .when(cb.equal(root.get("status"), Status.ASSIGNED), 1L)
                                    .otherwise(0L)
                    ),
                    cb.sum(root.get("amount"))
            );
            query.groupBy(root.get("category"));
            query.orderBy(cb.desc(cb.sum(root.get("amount"))));
            return session.createQuery(query).getResultList();
        }
    }
}
