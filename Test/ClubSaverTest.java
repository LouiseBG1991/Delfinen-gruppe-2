//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ClubSaverTest {
//
//
//    @Test
//    void testSaveMembers() throws IOException {
//        //Arrange
//        List<Member> members = new ArrayList<>(List.of(
//                new Member(111, "Anna", "Nørrebrogade", "21212121", "anna@gmail.com", LocalDate.of(2000, 6, 10))));
//
//        Club club = new Club();
//        CsvMapper csvMapper = new CsvMapper(club);
//        ClubSaver clubSaver = new ClubSaver(csvMapper);
//
//        //Act
//
//        clubSaver.saveMembers(members, "test-saveMembers.csv");
//
//        //Assert
//
//        String expected = csvMapper.memberToCsv(members.getFirst());
//        String actual = Files.readString(Path.of("test-saveMembers.csv")).trim();
//        assertEquals(expected, actual);
//
//    }
//
//    @Test
//    void testSaveCompetitionResults() throws IOException {
//        //Arrange
//        Club club = new Club();
//
//        Member member = new Member(111, "Anna", "Nørrebrogade", "21212121", "anna@gmail.com", LocalDate.of(2000, 6, 10));
//
//        club.addMember(member);
//
//        List<CompetitionResult> competitionResults = new ArrayList<>(List.of(
//                new CompetitionResult(member, Discipline.Crawl, 45.00, LocalDate.of(2026, 11, 30), "DK", 2, "København")));
//
//
//        CsvMapper csvMapper = new CsvMapper(club);
//        ClubSaver clubSaver = new ClubSaver(csvMapper);
//
//
//        //Act
//
//        clubSaver.saveCompetitionResults(competitionResults, "test-saveCompetitionResults.csv");
//
//
//        //Assert
//        String expected = csvMapper.competitionResultsToCsv(competitionResults.getFirst());
//        String actual = Files.readString(Path.of("test-saveCompetitionResults.csv")).trim();
//        assertEquals(expected, actual);
//    }
//
//    @Test
//    void testSaveTrainingResults() throws IOException {
//        //Arrange
//
//        Club club = new Club();
//
//        Member member = new Member(111, "Anna", "Nørrebrogade", "21212121", "anna@gmail.com", LocalDate.of(2000, 6, 10));
//
//        club.addMember(member);
//
//        List<TrainingResult> trainingResults = new ArrayList<>(List.of(
//                new TrainingResult(member, Discipline.Crawl, 47.00, LocalDate.of(2026, 12, 1))));
//
//
//        CsvMapper csvMapper = new CsvMapper(club);
//        ClubSaver clubSaver = new ClubSaver(csvMapper);
//
//        //Act
//
//        clubSaver.saveTrainingResults(trainingResults, "test-saveTrainingResults.csv");
//
//
//        //Assert
//        String expected = csvMapper.trainingResultsToCsv(trainingResults.getFirst());
//
//        String actual = Files.readString(Path.of("test-saveTrainingResults.csv")).trim();
//        assertEquals(expected, actual);
//    }
//}