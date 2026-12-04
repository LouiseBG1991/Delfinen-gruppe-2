//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.io.TempDir;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class ClubLoaderTest {
//
//    private ClubLoader clubLoader;
//
//    @TempDir
//    Path tempDir; // Opretter en midlertidig mappe til tesktfiler, der slettes automatisk bagefter
//
//    @BeforeEach
//    void setup(){
//        CsvMapper stubMapper = new CsvMapper(new Club()) {
//            @Override // Override bruges til at lave en midlertidig test-udgave af CsvMapper, så man kan teste ClubLoader isoleret
//            // uden at være afhængig af CsvMapper
//            public Member memberFromCsv(String line) {
//                return new Member(Integer.parseInt(line.trim()), "Test", "", "", "", null);
//            }
//
//            @Override
//            public CompetitionResult competitionResultFromCsv(String line){
//                return new CompetitionResult(null, Discipline.Crawl, Double.parseDouble(line.trim()), null, "", 1, "");
//            }
//
//            @Override
//            public TrainingResult trainingResultsFromCsv(String line){
//                return new TrainingResult(null, Discipline.Crawl, Double.parseDouble(line.trim()), null);
//            }
//
//            @Override
//            public MemberShip memberShipFromCsv(String line){
//                return new MemberShip();
//            }
//        };
//
//        clubLoader = new ClubLoader(stubMapper);
//    }
//
//    @Test
//    void loadMembersIgnoresBlankLinesTest() throws IOException {
//        // Arrange: Opret en midlertidig fil med 2 linjer og en blank linje imellem
//        Path file = tempDir.resolve("members.csv");
//        Files.writeString(file, "1\n\n2\n   \n");
//
//        // Act
//        List<Member> members = clubLoader.loadMembers(file.toString());
//
//        // Assert
//        assertEquals(2, members.size()); //Blanke linjer springes over
//        assertEquals(1, members.get(0).getMemberId());
//        assertEquals(2, members.get(1).getMemberId());
//    }
//
//    @Test
//    void loadCompetitionResultsTest() throws IOException{
//        // Arrange
//        Path file = tempDir.resolve("competition.csv");
//        Files.writeString(file, "55.4\n\n60.1\n");
//
//        // Act
//        List<CompetitionResult> results = clubLoader.loadCompetitionResults(file.toString());
//
//        // Assert
//        assertEquals(2, results.size());
//        assertEquals(55.4, results.get(0).getFinishTime());
//        assertEquals(60.1, results.get(1).getFinishTime());
//    }
//
//    @Test
//    void loadTrainingResultsTest() throws IOException{
//        // Arrange
//        Path file = tempDir.resolve("training.csv");
//        Files.writeString(file, "48.2\n51.0\n");
//
//        // Act
//        List<TrainingResult> results = clubLoader.loadTrainingResults(file.toString());
//
//        // Assert
//        assertEquals(2, results.size());
//        assertEquals(48.2, results.get(0).getFinishTime());
//        assertEquals(51.0, results.get(1).getFinishTime());
//    }
//
//    @Test
//    void loadMemberShipsTest() throws IOException{
//        // Arrange
//        Path file = tempDir.resolve("memberships.csv");
//        Files.writeString(file, "line1\nline2\n");
//
//        // Act
//        List<MemberShip> memberShips = clubLoader.loadMemberShips(file.toString());
//
//        // Assert
//        assertEquals(2, memberShips.size());
//    }
//
//    @Test
//    void loadNonExistentFileThrowsIOExceptionTest(){
//        // Assert: tjekker at IOExeception kastes, hvis filen ikke findes
//        assertThrows(IOException.class, () -> {
//            clubLoader.loadMembers("denne_fil_findes_ikke.csv");
//        });
//    }
//
//}