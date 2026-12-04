//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ClubTest {
//    Club club;
//    Member member;
//    Member member1;
//
//    @BeforeEach
//    void setup(){
//        // Arrange
//
//        club = new Club();
//        member = new Member(111, "Louise", "Norgesgade 17", "21212121","louise@gmail.com", LocalDate.of(1991, 9, 6));
//        member1 = new Member(222, "Marie", "Skyttegade 10", "22222222", "marie@gmail.com", LocalDate.of(1995, 7, 9));
//    }
//    @Test
//    void addMemberTest() {
//        //Act
//        club.addMember(member);
//        club.addMember(member1);
//
//        //Assert
//        assertEquals(2,club.getMembers().size());
//
//    }
//
//    @Test
//    void duplicatedIdTest() {
//        //Arrange
//        Member duplicateMember = new Member(111,"Louise", "Norgesgade 17", "21212121","louise@gmail.com", LocalDate.of(1991, 9, 6));
//        Member duplicateMember1 = new Member(111, "Marie", "Skyttegade 10", "22222222", "marie@gmail.com", LocalDate.of(1995, 7, 9));
//
//        //Act
//        club.addMember(duplicateMember);
//
//        //Assert
//        assertThrows(IllegalArgumentException.class, () -> club.addMember(duplicateMember1));
//    }
//
//    @Test
//    void findMemberByMemberIdTest() {
//        //Arrange
//        club.addMember(member);
//
//        //Act
//        Member foundMember = club.findMemberByMemberId(111);
//
//        // Assert
//        assertEquals(member, foundMember);
//    }
//
//    @Test
//    void findMemberByMemberIdNotFoundTest() {
//        //Act
//        Member foundMember = club.findMemberByMemberId(99999);
//
//        //Assert
//        assertNull(foundMember);
//    }
//
//    @Test
//    void membersInTotalTest() {
//        // Arrange
//        club.addMember(member);
//        club.addMember(member1);
//
//        // Act
//        int total = club.membersInTotal();
//
//        // Assert
//        assertEquals(2, total);
//    }
//
//    @Test
//    void getMembershipHistoryTest() {
//        //Arrange
//        club.addMember(member);
//        club.addMember(member1);
//
//        // Act
//        List<MemberShip> history = club.getMemberShips();
//
//        //Assert
//        assertTrue(history.isEmpty());
//    }
//
//    @Test
//    void getCurrentMemberShipTest() {
//        // Arrange
//        club.addMember(member);
//
//        // Act
//        MemberShip current = club.getCurrentMemberShip(111);
//
//        //Assert
//        assertEquals(member.getCurrentMemberShip(), current);
//    }
//
//    @Test
//    void getCurrentMemberShipNotFoundTest() {
//        assertNull(club.getCurrentMemberShip(999));
//    }
//
//    @Test
//    void addMembershipTest() {
//        // Arrange
//        club.addMember(member);
//        MemberShip newMembership = new MemberShip(111, 2026);
//
//        // Act
//        club.addMembership(111, newMembership);
//
//        // Assert
//        assertTrue(member.getMemberShips().contains(newMembership));
//    }
//
//    @Test
//    void addMembershipMemberNotFoundTest() {
//        assertThrows(
//                IllegalArgumentException.class,
//                () -> club.addMembership(999, new MemberShip(111, 2026))
//        );
//    }
//
//    @Test
//    void getMembersWithOutstandingPaymentTest() {
//        // Arrange
//        club.addMember(member);
//        club.addMember(member1);
//
//        // Act
//        List<Member> outstanding = club.getMembersWithOutstandingPayment();
//
//        // Assert
//        assertEquals(2, outstanding.size());
//        assertTrue(outstanding.contains(member));
//        assertTrue(outstanding.contains(member1));
//    }
//
//    @Test
//    void registerPaymentTest() {
//        // Arrange
//        club.addMember(member);
//
//        // Act
//        boolean result = club.registerPayment(111);
//
//        // Assert
//        assertTrue(result);
//        assertTrue(club.getMembersWithOutstandingPayment().isEmpty());
//    }
//
//    @Test
//    void getExpectedAnnualRevenueTest() {
//        // Arrange
//        club.addMember(member);
//        club.addMember(member1);
//
//        // Act
//        double revenue = club.getExpectedAnnualRevenue();
//
//        // Assert
//        assertEquals(
//                new MemberFee(member).getAmount()
//                        + new MemberFee(member1).getAmount(),
//                revenue
//        );
//    }
//}
