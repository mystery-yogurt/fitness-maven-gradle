package by.gstu.project;

import org.junit.Test;
import static org.junit.Assert.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FitnessServiceTest {
    @Test
    public void testFindSessionsByTrainer() {
        Trainer t1 = new Trainer("Ivan", "Gym");
        TrainingSession s1 = new TrainingSession("Lift", t1, LocalDateTime.now());
        List<TrainingSession> sessions = new ArrayList<>();
        sessions.add(s1);

        List<TrainingSession> result = Main.findSessionsByTrainer(sessions, "Ivan");
        assertEquals(1, result.size());
        assertEquals("Ivan", result.get(0).getTrainer().getName());
    }
}