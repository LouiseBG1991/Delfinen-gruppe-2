//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import java.time.LocalDate;
//import static org.junit.jupiter.api.Assertions.*;
//
//class TeamTest {
//    private Team team;
//
//    @BeforeEach
//    void setup(){
//        team = new Team();
//    }
//    @Test
//    void addActiveCompetitiveJuniorTest() {
//        // Arrange: //Aktiv konkurrencesvømmer under 18 år (17 år)
//        MemberShip activeCompetitive = new MemberShip(SwimmerType.COMPETITIVE);
//        Member junior = new Member(1, "", "", "", "", LocalDate.now().minusYears(17), activeCompetitive);
//
//        // Act
//        team.addMemberToTeam(junior);
//
//        // Assert
//        assertEquals(1, team.getJuniors().size());
//        assertEquals(junior, team.getJuniors().getFirst());
//        assertTrue(team.getSeniors().isEmpty());
//    }
//
//    @Test
//    void addActiveCompetitiveSeniorTest() {
//        // Arrange: Aktiv konkurrencesvømmer på 18 år eller derover
//        MemberShip activeCompetitive = new MemberShip(SwimmerType.COMPETITIVE);
//        Member senior = new Member(2, "", "", "", "", LocalDate.now().minusYears(18), activeCompetitive);
//
//        // Act
//        team.addMemberToTeam(senior);
//
//        // Assert
//        assertEquals(1, team.getSeniors().size());
//        assertEquals(senior, team.getSeniors().get(0));
//        assertTrue(team.getJuniors().isEmpty());
//    }
//
//    @Test
//    void doNotAddInactiveMemberTest(){
//        // Arrange: Passivt / inaktivt medlemskab
//        MemberShip passiveMemberShip = new MemberShip();
//        passiveMemberShip.setPassive();
//
//        Member passiveMember = new Member(3, "", "", "", "", LocalDate.now().minusYears(16), passiveMemberShip);
//
//        // Act
//        team.addMemberToTeam(passiveMember);
//
//        // Assert
//        assertTrue(team.getJuniors().isEmpty());
//        assertTrue(team.getSeniors().isEmpty());
//    }
//
//    @Test
//    void doNotAddNonCompetitiveMemberTest(){
//        // Arrange: Aktivt medlemskab, men ikke konkurrencesvømmer (Motionist)
//        MemberShip activeNonCompetitive = new MemberShip(SwimmerType.CASUAL);
//        Member nonCompetitiveMember = new Member(4, "", "", "", "", LocalDate.now().minusYears(25), activeNonCompetitive);
//
//        // Act
//        team.addMemberToTeam(nonCompetitiveMember);
//
//        // Assert
//        assertTrue(team.getJuniors().isEmpty());
//        assertTrue(team.getSeniors().isEmpty());
//    }
//
//    @Test
//    void toStringTest(){
//        String result = team.toString();
//
//        assertTrue(result.contains("Juniorteam:"));
//        assertTrue(result.contains("Seniorteam:"));
//    }
//
//}