import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TrainerAdministrationTest {

    private TrainerAdministration admin;
    private Member member1;
    private Member member2;
    private Member member3;

    @BeforeEach
    void setup() {
        admin = new TrainerAdministration(new Team());

        member1 = new Member(1, "Anders", "dksdk", "67676767", "mail@mail.com", LocalDate.now().minusYears(20));
        member2 = new Member(2, "Noah", "dksdk", "67676767", "mail@mail.com", LocalDate.now().minusYears(25));
        member3 = new Member(3, "Isaac", "dksdk", "67676767", "mail@mail.com", LocalDate.now().minusYears(16));
    }

    @Test
    void addTrainingResultsTets() {
        TrainingResult trainingResult = new TrainingResult(member1, Discipline.Crawl, 60.0, LocalDate.now());

        admin.addTrainingResults(trainingResult);

        assertEquals(1, admin.getTrainingResults().size());
        assertTrue(admin.getTrainingResults().contains(trainingResult));
    }

    @Test
    void addCompetitionResultsTest() {

        CompetitionResult competitionResult = new CompetitionResult(member1, Discipline.Crawl, 60.0, LocalDate.now(),"Test",1,"Test");

        admin.addCompetitionResults(competitionResult);

        assertEquals(1, admin.getCompetitionResults().size());
        assertTrue(admin.getCompetitionResults().contains(competitionResult));
    }

    @Test
    void bestCompetitionResultTest() {
        CompetitionResult competitionResult1 = new CompetitionResult(member1, Discipline.Crawl, 55.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult2 = new CompetitionResult(member1, Discipline.Crawl, 60.0, LocalDate.now(),"Test",2,"Test");
        admin.addCompetitionResults(competitionResult1);
        admin.addCompetitionResults(competitionResult2);

        List<CompetitionResult> best = admin.getBestCompetitionResultInEachDiscipline(List.of(member1, member2));

        assertEquals(1, best.size());
        assertEquals(competitionResult1, best.get(0));
    }

    @Test
    void bestCompetitionResultEmptyTest() {
        assertTrue(admin.getBestCompetitionResultInEachDiscipline(List.of(member1)).isEmpty());
    }

    @Test
    void bestCompetitionResultIsEmptyTest() {
        CompetitionResult competitionResult = new CompetitionResult(member1, Discipline.Crawl, 59.0, LocalDate.now(),"Test",1,"Test");

        admin.addCompetitionResults(competitionResult);

        assertTrue(admin.getBestCompetitionResultInEachDiscipline(List.of()).isEmpty());
    }


    @Test
    void getTop5ReturnsAllWhenFewerThanFive() {
        TrainingResult trainingResult = new TrainingResult(member2, Discipline.Crawl, 55.0, LocalDate.now());

        TrainingResult trainingResult1 = new TrainingResult(member1, Discipline.Crawl, 60.0,LocalDate.now());
        admin.addTrainingResults(trainingResult1);
        admin.addTrainingResults(trainingResult);
        List<TrainingResult> top5List = List.of(trainingResult, trainingResult1);
        assertEquals(top5List, admin.getTop5(Discipline.Crawl));
    }

    @Test
    void getTop5IsEmptyWhenNoResultsInDiscipline() {
        TrainingResult trainingResult = new TrainingResult(member1, Discipline.Crawl, 60.0, LocalDate.now());
        admin.addTrainingResults(trainingResult);

        assertTrue(admin.getTop5(Discipline.Butterfly).isEmpty());
    }

    @Test
    void top5CompetitionForMemberOnlyIncludesThatMemberSortedAndLimited() {
        CompetitionResult competitionResult1 = new CompetitionResult(member1, Discipline.Crawl, 60.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult2 = new CompetitionResult(member1, Discipline.Rygcrawl, 55.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult3 = new CompetitionResult(member1, Discipline.Butterfly, 58.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult4 = new CompetitionResult(member1, Discipline.Crawl, 52.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult5 = new CompetitionResult(member1, Discipline.Brystsvømning, 57.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult competitionResult6 = new CompetitionResult(member1, Discipline.Crawl, 99.0, LocalDate.now(),"Test",1,"Test");
        CompetitionResult other = new CompetitionResult(member2, Discipline.Crawl, 40.0, LocalDate.now(),"Test",1,"Test");
        List<CompetitionResult> competitionResultList = List.of(competitionResult1, competitionResult2, competitionResult3, competitionResult4, competitionResult5, competitionResult6, other);

        for (CompetitionResult competitionResult :competitionResultList ) {
            admin.addCompetitionResults(competitionResult);
        }

        List<CompetitionResult> top5 = admin.getTop5CompetitionForMember(member1.getMemberId());
        List<CompetitionResult> equalsList = List.of(competitionResult4, competitionResult2, competitionResult5, competitionResult3, competitionResult1);
        assertEquals(equalsList, top5);

        assertFalse(top5.contains(competitionResult6));
        assertFalse(top5.contains(other));
    }

    @Test
    void top5TrainingForMemberOnlyIncludesThatMemberSortedAndLimited() {
        TrainingResult trainingResult = new TrainingResult(member1, Discipline.Crawl, 60.0, LocalDate.now());
        TrainingResult trainingResult1 = new TrainingResult(member1, Discipline.Rygcrawl, 55.0, LocalDate.now());
        TrainingResult trainingResult2 = new TrainingResult(member1, Discipline.Butterfly, 58.0, LocalDate.now());
        TrainingResult trainingResult3 = new TrainingResult(member1, Discipline.Crawl, 52.0, LocalDate.now());
        TrainingResult trainingResult4 = new TrainingResult(member1, Discipline.Brystsvømning, 57.0, LocalDate.now());
        TrainingResult trainingResult5 = new TrainingResult(member1, Discipline.Crawl, 99.0, LocalDate.now());
        TrainingResult other = new TrainingResult(member2, Discipline.Crawl, 40.0, LocalDate.now());


        List<TrainingResult> triningresultList = List.of(trainingResult, trainingResult1, trainingResult2, trainingResult3, trainingResult4, trainingResult5, other);
        for (TrainingResult trainingResult6 : triningresultList) {
            admin.addTrainingResults(trainingResult6);
        }

        List<TrainingResult> top5 = admin.getTop5TrainingResultForMember(member1.getMemberId());
        List <TrainingResult> knownTop5 = List.of(trainingResult3, trainingResult1, trainingResult4, trainingResult2, trainingResult);


        assertEquals(knownTop5, top5);
        assertFalse(top5.contains(trainingResult5));
        assertFalse(top5.contains(other));
    }

    @Test
    void top5TrainingForMemberIsEmptyForUnknownId() {
        TrainingResult trainingResult = new TrainingResult(member1, Discipline.Crawl, 60.0, LocalDate.now());
        admin.addTrainingResults(trainingResult);

        assertTrue(admin.getTop5TrainingResultForMember(999).isEmpty());
    }
}
