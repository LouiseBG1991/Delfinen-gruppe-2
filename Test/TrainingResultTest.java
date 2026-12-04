//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import java.time.LocalDate;
//import static org.junit.jupiter.api.Assertions.*;
//
//
//
//public class TrainingResultTest {
//    Member member;
//    TrainingResult trainingResult1;
//
//    @BeforeEach
//    void setup(){
//        member = new Member(111, "Louise", "Norgesgade 17", "21212121", "louise@gmail.com", LocalDate.of(1991, 9, 6));
//        trainingResult1 = new TrainingResult(member, Discipline.Crawl, 1.12, LocalDate.of(2026, 11, 8));
//    }
//    @Test
//    void gettersNSettersTest(){
//
//        assertEquals(member, trainingResult1.getMember());
//        assertEquals(1.12, trainingResult1.getFinishTime());
//        assertEquals(Discipline.Crawl, trainingResult1.getDiscipline());
//        assertEquals(LocalDate.of(2026, 11, 8), trainingResult1.getDate());
//
//
//     }
//}
