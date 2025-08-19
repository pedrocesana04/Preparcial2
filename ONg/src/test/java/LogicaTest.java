import org.ejercicio.dto.RecaudadoPorCategoriaYEstadoOUT;
import org.ejercicio.dto.RecaudadoPorTipoOUT;
import org.ejercicio.enums.DonorTypes;
import org.ejercicio.enums.Status;
import org.ejercicio.models.Donation;
import org.ejercicio.models.DonationAssignment;
import org.hibernate.Session;
import org.junit.jupiter.api.*;
import org.ejercicio.services.Logica;
import org.ejercicio.utils.HibernateUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {

    private Logica logica;
    private Session session;
    private Donation donation1;
    private Donation donation2;
    private Donation donation3;
    private DonationAssignment assignment1;
    private DonationAssignment assignment2;

    @BeforeAll
    void setUp() {
        // Initialize Logica instance
        logica = Logica.getInstance();

        // Set up test data
        session = HibernateUtil.getSession();
        session.beginTransaction();

        donation1 = new Donation(
                "Pedro",
                DonorTypes.INDIVIDUAL,
                new BigDecimal(500000),
                LocalDate.parse("2025-08-17").atStartOfDay(),
                "Juventud Peronista",
                Status.ASSIGNED
        );

        donation2 = new Donation(
                "Juan",
                DonorTypes.INDIVIDUAL,
                new BigDecimal(1000000),
                LocalDate.parse("2025-05-17").atStartOfDay(),
                "Juventud Peronista",
                Status.ASSIGNED
        );

        donation3 = new Donation(
                "Jose.SA",
                DonorTypes.COMPANY,
                new BigDecimal(200000),
                LocalDate.parse("2025-08-19").atStartOfDay(),
                "Partido Justicialista",
                Status.RECEIVED
        );

        session.persist(donation1);
        session.persist(donation2);
        session.persist(donation3);

        assignment1 = new DonationAssignment(
                donation2,
                "Ayiyiyi",
                LocalDate.parse("2025-08-19").atStartOfDay()
        );

        assignment2 = new DonationAssignment(
                donation1,
                "Ayiyiyi",
                LocalDate.parse("2025-05-25").atStartOfDay()
        );

        session.persist(assignment1);
        session.persist(assignment2);

        session.getTransaction().commit();
    }

    @AfterAll
    void tearDown() {
        if (session != null && session.isOpen()) {
            session.beginTransaction();
            session.createQuery("delete from DonationAssignment").executeUpdate();
            session.createQuery("delete from Donation").executeUpdate();
            session.getTransaction().commit();
            session.close();
        }
    }

    @Test
    void recaudadoPorTipoOK(){
        List<RecaudadoPorTipoOUT> results = logica.recaudadoPorTipo();

        assertEquals(2, results.size());
    }

    @Test
    void recaudadoPorCategoriaYEstadoOK(){
        List<RecaudadoPorCategoriaYEstadoOUT> results = logica.recaudadoPorCategoriaYEstado();

        assertEquals(2, results.size());
    }
}