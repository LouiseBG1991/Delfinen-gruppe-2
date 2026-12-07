import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TeamTest {
    private Team team;

    @BeforeEach
    void setup(){
        team = new Team();
    }


    @Test
    void addActiveCompetitiveJuniorTest() {
        // Arrange

        Member junior = new Member(111, "Anna", "Skyttegade 19", "21212121","anna@gmail.com", LocalDate.of(2010, 9, 6));
        MemberShip memberShip = new MemberShip(111, SwimmerType.COMPETITIVE);
        junior.addMemberShip(memberShip);


        // Act
        team.addMemberToTeam(junior);

        // Assert

        assertTrue(team.getJuniors().contains(junior));
    }

    @Test
    void addActiveCompetitiveSeniorTest() {
        // Arrange
        Member senior = new Member(222, "Ole", "Elmegade 20", "34343434", "ole@gmail.com", LocalDate.of(1970, 10, 11));
        MemberShip memberShip = new MemberShip(222, SwimmerType.COMPETITIVE);
        senior.addMemberShip(memberShip);

        // Act
        team.addMemberToTeam(senior);

        // Assert
        assertTrue(team.getSeniors().contains(senior));
    }

    @Test
    void doNotAddInactiveJuniorMemberTest(){
        // Arrange
        Member junior = new Member(111, "Anna", "Skyttegade 19", "21212121","anna@gmail.com", LocalDate.of(2010, 9, 6));
        MemberShip passiveMemberShip = new MemberShip(222, SwimmerType.COMPETITIVE);
        passiveMemberShip.setPassive();
        junior.addMemberShip(passiveMemberShip);



        // Act
        team.addMemberToTeam(junior);

        // Assert
        assertTrue(team.getJuniors().isEmpty());
        assertTrue(team.getSeniors().isEmpty());
    }

    @Test
    void doNotAddNonSeniorCompetitiveMemberTest(){
        // Arrange
        Member senior = new Member(222, "Ole", "Elmegade 20", "34343434", "ole@gmail.com", LocalDate.of(1970, 10, 11));
        MemberShip notCompetitive = new MemberShip(222, SwimmerType.CASUAL);
        notCompetitive.setSwimmerType(SwimmerType.CASUAL);
        senior.addMemberShip(notCompetitive);

        // Act
        team.addMemberToTeam(senior);

        // Assert
        assertTrue(team.getJuniors().isEmpty());
        assertTrue(team.getSeniors().isEmpty());
    }



}