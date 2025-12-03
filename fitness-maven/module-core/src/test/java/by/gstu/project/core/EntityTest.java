package by.gstu.project.core;

import org.junit.Test;
import static org.junit.Assert.*;
import java.time.LocalDateTime;

public class EntityTest {

    @Test
    public void testClientCreation() {
        Client client = new Client("Test User", Client.MembershipType.FULL);

        assertNotNull("ID должен быть сгенерирован", client.getId());
        assertEquals("Имя должно совпадать", "Test User", client.getName());
        assertEquals("Тип абонемента должен совпадать", Client.MembershipType.FULL, client.getMembershipType());
    }

    @Test
    public void testTrainerCreation() {
        Trainer trainer = new Trainer("Coach Steve", "Yoga");

        assertNotNull(trainer.getId());
        assertEquals("Coach Steve", trainer.getName());
        assertEquals("Yoga", trainer.getSpecialization());
    }

    @Test
    public void testTrainingSessionLinkage() {
        Trainer trainer = new Trainer("Coach Steve", "Yoga");
        LocalDateTime now = LocalDateTime.now();
        TrainingSession session = new TrainingSession("Morning Yoga", trainer, now);

        assertEquals("Morning Yoga", session.getName());
        assertEquals("Тренер в занятии должен совпадать с переданным", trainer, session.getTrainer());
        assertEquals("Имя тренера должно быть доступно через занятие", "Coach Steve", session.getTrainer().getName());
    }
}