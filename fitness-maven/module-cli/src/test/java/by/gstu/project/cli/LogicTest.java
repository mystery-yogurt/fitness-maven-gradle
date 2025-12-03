package by.gstu.project.cli;

import by.gstu.project.core.Client;
import by.gstu.project.core.Trainer;
import by.gstu.project.core.TrainingSession;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogicTest {

    @Test
    public void testFindSessionsByTrainer() {
        Trainer t1 = new Trainer("Ivan", "Gym");
        Trainer t2 = new Trainer("Anna", "Yoga");

        TrainingSession s1 = new TrainingSession("Hard Lift", t1, LocalDateTime.now());
        TrainingSession s2 = new TrainingSession("Relax", t2, LocalDateTime.now());

        List<TrainingSession> sessions = new ArrayList<>();
        sessions.add(s1);
        sessions.add(s2);

        List<TrainingSession> resultIvan = Main.findSessionsByTrainer(sessions, "Ivan");
        assertEquals("Должно найтись 1 занятие", 1, resultIvan.size());
        assertEquals("Тренер должен быть Ivan", "Ivan", resultIvan.get(0).getTrainer().getName());

        List<TrainingSession> resultPart = Main.findSessionsByTrainer(sessions, "an"); // ivAN, ANna
        assertEquals("Должно найтись 2 занятия (Ivan и Anna)", 2, resultPart.size());

        List<TrainingSession> resultNone = Main.findSessionsByTrainer(sessions, "Oleg");
        assertTrue("Список должен быть пуст", resultNone.isEmpty());
    }

    @Test
    public void testFilterClientsByMembership() {
        Client c1 = new Client("A", Client.MembershipType.FULL);
        Client c2 = new Client("B", Client.MembershipType.DAY);
        Client c3 = new Client("C", Client.MembershipType.FULL);

        List<Client> clients = new ArrayList<>();
        clients.add(c1);
        clients.add(c2);
        clients.add(c3);

        List<Client> fullClients = Main.filterClientsByMembership(clients, Client.MembershipType.FULL);

        assertEquals("Должно быть 2 клиента с картой FULL", 2, fullClients.size());
        for (Client c : fullClients) {
            assertEquals(Client.MembershipType.FULL, c.getMembershipType());
        }
    }
}