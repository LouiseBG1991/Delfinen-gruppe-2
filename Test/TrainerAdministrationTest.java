//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.TreeMap;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class TrainerAdministrationTest {
//
//    private Team team;
//    private TrainerAdministration admin;
//    private Member senior1;
//    private Member senior2;
//    private Member junior1;
//    private Member junior2;
//
//    @BeforeEach
//    void setup(){
//        team = new Team();
//        admin = new TrainerAdministration(team);
//
//        MemberShip activeComp = new MemberShip(SwimmerType.COMPETITIVE);
//
//        senior1 = new Member(1, "", "", "", "", LocalDate.now().minusYears(20), activeComp);
//        senior2 = new Member(2, "", "", "", "", LocalDate.now().minusYears(25), activeComp);
//        junior1 = new Member(3, "", "", "", "", LocalDate.now().minusYears(16), activeComp);
//        junior2 = new Member(4, "", "", "", "", LocalDate.now().minusYears(15), activeComp);
//
//
//        team.addMemberToTeam(senior1);
//        team.addMemberToTeam(senior2);
//        team.addMemberToTeam(junior1);
//        team.addMemberToTeam(junior2);
//    }
//
//    @Test
//    void getBestSeniorResultInEachDisciplineTest(){
//        // Arrange
//        TrainingResult slowSeniorCrawl = new TrainingResult(senior1, Discipline.Crawl, 60.5, LocalDate.now());
//        TrainingResult fastSeniorCrawl = new TrainingResult(senior2, Discipline.Crawl, 55.2, LocalDate.now());
//        TrainingResult fasterJuniorCrawl = new TrainingResult(junior1, Discipline.Crawl, 50.0, LocalDate.now());
//        TrainingResult seniorButterfly = new TrainingResult(senior1, Discipline.Butterfly, 70.2, LocalDate.now());
//
//        admin.addTrainingResults(slowSeniorCrawl);
//        admin.addTrainingResults(fastSeniorCrawl);
//        admin.addTrainingResults(fasterJuniorCrawl);
//        admin.addTrainingResults(seniorButterfly);
//
//        // Act
//        List<TrainingResult> bestSeniorResults = admin.getBestSeniorResultInEachDiscipline();
//
//        // Assert
//        assertEquals(2, bestSeniorResults.size()); //Kun resultater i 2 discipliner for senior
//        assertTrue(bestSeniorResults.contains(fastSeniorCrawl)); // vælge den hurtigste senior i Crawl
//        assertTrue(bestSeniorResults.contains(seniorButterfly)); // vælger senior-resultatet i Butterfly
//        assertFalse(bestSeniorResults.contains(fasterJuniorCrawl)); // Junior-Resultater må ikke komme med i senior-listen = false
//
//    }
//
//    @Test
//    void getBestJuniorResultInEachDisciplineTest(){
//        // Arrange
//        TrainingResult slowJuniorCrawl = new TrainingResult(junior1, Discipline.Crawl, 60.5, LocalDate.now());
//        TrainingResult fastJuniorCrawl = new TrainingResult(junior2, Discipline.Crawl, 55.2, LocalDate.now());
//        TrainingResult fasterSeniorCrawl = new TrainingResult(senior1, Discipline.Crawl, 50.0, LocalDate.now());
//        TrainingResult juniorRygcrawl = new TrainingResult(junior1, Discipline.Rygcrawl, 70.2, LocalDate.now());
//
//
//        admin.addTrainingResults(slowJuniorCrawl);
//        admin.addTrainingResults(fastJuniorCrawl);
//        admin.addTrainingResults(fasterSeniorCrawl);
//        admin.addTrainingResults(juniorRygcrawl);
//
//        // Act
//        List<TrainingResult> bestJuniorResults = admin.getBestJuniorResultInEachDiscipline();
//
//        // Assert
//        assertEquals(2, bestJuniorResults.size());
//        assertTrue(bestJuniorResults.contains(fastJuniorCrawl));
//        assertTrue(bestJuniorResults.contains(juniorRygcrawl));
//        assertFalse(bestJuniorResults.contains(fasterSeniorCrawl));
//    }
//
//    @Test
//    void getBestResultWhenNoResultsExistTest(){
//        List<TrainingResult> seniorResults = admin.getBestSeniorResultInEachDiscipline();
//        assertTrue(seniorResults.isEmpty()); //Ingen resultater = true
//
//        List<TrainingResult> juniorResults = admin.getBestJuniorResultInEachDiscipline();
//        assertTrue(juniorResults.isEmpty());
//    }
//
//
//    @Test
//    void getBestCompetitionResultInEachDisciplineTest(){
//        // Arrange
//        CompetitionResult slowSeniorCrawl = new CompetitionResult(senior1, Discipline.Crawl, 59.0,LocalDate.now(), "", 3,"");
//        CompetitionResult fastSeniorCrawl = new CompetitionResult(senior2, Discipline.Crawl, 53.5,LocalDate.now(), "", 1,"");
//        CompetitionResult fasterJuniorCrawl = new CompetitionResult(junior1, Discipline.Crawl, 59.0,LocalDate.now(), "", 1,""); //Er med for at bevise at den kun tager getSeniors
//
//        admin.addCompetitionResults(slowSeniorCrawl);
//        admin.addCompetitionResults(fastSeniorCrawl);
//        admin.addCompetitionResults(fasterJuniorCrawl);
//
//        // Act
//        List<CompetitionResult> bestSeniorComp = admin.getBestCompetitionResultInEachDiscipline(team.getSeniors());
//
//        // Assert
//        assertEquals(1, bestSeniorComp.size()); // listen skal kun indeholde et resultat
//        assertEquals(fastSeniorCrawl, bestSeniorComp.get(0)); // indeks 0 er det bedste rekordtid (altså fastSenior 53,5 sek)
//    }
//
//    @Test
//    void getTop5InEachDisciplineLimitsTo5AndSortsFastestFirstTest(){
//        // Arrange
//        TrainingResult t1 = new TrainingResult(senior1, Discipline.Crawl, 60.0, LocalDate.now());
//        TrainingResult t2 = new TrainingResult(senior2, Discipline.Crawl, 52.0, LocalDate.now());
//        TrainingResult t3 = new TrainingResult(junior1, Discipline.Crawl, 58.0, LocalDate.now());
//        TrainingResult t4 = new TrainingResult(junior2, Discipline.Crawl, 50.0, LocalDate.now());
//        TrainingResult t5 = new TrainingResult(senior1, Discipline.Crawl, 55.0, LocalDate.now());
//        TrainingResult slowestCrawlT6 = new TrainingResult(senior2, Discipline.Crawl, 100, LocalDate.now());
//        TrainingResult butterFly = new TrainingResult(senior1, Discipline.Butterfly, 45.0, LocalDate.now());
//
//        admin.addTrainingResults(t1);
//        admin.addTrainingResults(t2);
//        admin.addTrainingResults(t3);
//        admin.addTrainingResults(t4);
//        admin.addTrainingResults(t5);
//        admin.addTrainingResults(slowestCrawlT6);
//        admin.addTrainingResults(butterFly);
//
//        // Act
//        List<TrainingResult> top5Crawl = admin.getTop5(Discipline.Crawl);
//
//        // Assert
//        assertEquals(5, top5Crawl.size());
//        assertEquals(t4,top5Crawl.get(0)); //Den hurtigste rekordtid i Crawl disciplin
//        assertEquals(t1, top5Crawl.get(4));
//        assertFalse(top5Crawl.contains(slowestCrawlT6)); //6. plads - skåret fra af .limit(5)
//        assertFalse(top5Crawl.contains(butterFly)); // Butterfly discipline er ikke med i Crawl-listen
//    }
//
//}