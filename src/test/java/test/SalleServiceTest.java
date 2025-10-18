package services;

import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

import static org.junit.Assert.*;

public class SalleServiceTest {

    private SalleService salleService;
    private Salle salle;

    @Before
    public void setup() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A101"); // Exemple de code pour la salle

        // Créer et persister la salle avant chaque test
        salleService.create(salle);
    }

    @After
    public void tearDown() {
        // Supprimer la salle après chaque test si elle existe
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }

    @Test
    public void testCreate() {
        Salle foundSalle = salleService.findById(salle.getId());
        assertNotNull(foundSalle);
        assertEquals("A101", foundSalle.getCode());
    }

    @Test
    public void testFindById() {
        Salle foundSalle = salleService.findById(salle.getId());
        assertNotNull(foundSalle);
        assertEquals(salle.getId(), foundSalle.getId());
    }

    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertTrue(salles.size() > 0);
    }

    @Test
    public void testUpdate() {
        salle.setCode("B202");
        salleService.update(salle);
        Salle updatedSalle = salleService.findById(salle.getId());
        assertEquals("B202", updatedSalle.getCode());
    }

    @Test
    public void testDelete() {
        salleService.delete(salle);
        Salle deletedSalle = salleService.findById(salle.getId());
        assertNull(deletedSalle);
    }
}
