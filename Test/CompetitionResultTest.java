//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//import java.time.LocalDate;
//class CompetitionResultTest {
//    CompetitionResult swimResult1;
//    CompetitionResult swimResult2;
//    Member member;
//
//    @BeforeEach
//    void setup(){
//        member = new Member(111, "Louise", "Norgesgade 17", "21212121", "louise@gmail.com", LocalDate.of(1991, 9, 6));
//        swimResult1 = new CompetitionResult(member, Discipline.Crawl,1.15, LocalDate.of(2026,11,8),"EK's Svøm", 1, "København");
//        swimResult2 = new CompetitionResult(member ,Discipline.Crawl,1.16, LocalDate.of(2026,11,8),"EK's Svøm", 1, "København");
//    }
//
//    @Test
//    void testOfGettersAndSetters(){
//        assertEquals(Discipline.Crawl, swimResult1.getDiscipline());
//        assertEquals(1.15, swimResult1.getFinishTime());
//        assertEquals(LocalDate.of(2026,11,8), swimResult1.getDate());
//        assertEquals("EK's Svøm", swimResult1.getCompetitionName());
//        assertEquals(1, swimResult1.getPlacement());
//    }
//}


