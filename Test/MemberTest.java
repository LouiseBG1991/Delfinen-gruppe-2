//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.time.Period;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class MemberTest {
//Member member;
//
//@BeforeEach
//void Setup (){
//    member = new Member(111, "Louise", "Norgesgade 17", "21212121","louise@gmail.com", LocalDate.of(1991, 9, 6), new MemberShip());
//}
//
//
//    @Test
//    void addMemberShipTest(){
//        MemberShip memberShip = new MemberShip();
//
//        member.addMemberShip(memberShip);
//
//        assertEquals(1, member.getMemberShips().size());
//        assertEquals(memberShip, member.getMemberShips().get(0));
//
//    }
//
//    @Test
//    void createMemberTest() {
//        //Arrange
//
//
//        //Assert
//        assertEquals(111, member.getMemberId());
//        assertEquals("Louise", member.getName());
//        assertEquals("Norgesgade 17", member.getAddress());
//        assertEquals("21212121", member.getPhoneNumber());
//        assertEquals("louise@gmail.com", member.getEmail());
//        assertEquals(LocalDate.of(1991, 9, 6), member.getBirthday());
//
//    }
//
//
//    @Test
//    void editMemberTest (){
//        //arrange
//        MemberShip memberShip = new MemberShip();
//        Member memberEdgeCaseTester = new Member(1111111,
//        "","","","",LocalDate.of(2000,1,1),memberShip);
//
//        member.setEmail("ek@gmail.com");
//        member.setAddress("Guldberggade 3");
//        member.setName("EK");
//        member.setPhoneNumber("67676767");
//
//        //assert
//        assertEquals("ek@gmail.com", member.getEmail());
//        assertEquals("Guldberggade 3", member.getAddress());
//        assertEquals("EK",member.getName());
//        assertEquals("67676767", member.getPhoneNumber());
//
//        assertNotNull(memberEdgeCaseTester.getName());
//        assertNotNull(memberEdgeCaseTester.getEmail());
//        assertNotNull(memberEdgeCaseTester.getAddress());
//    }
//
//    @Test
//    void addNullMemberShipThrowsExceptionTest(){
//
//    assertThrows(IllegalArgumentException.class, () -> {
//        member.addMemberShip(null);
//    });
//    }
//
//    @Test
//    void addDuplicateMemberShipThrowsExceptionTest(){
//    var memberShip1 = new MemberShip();
//    var memberShip2 = new MemberShip();
//
//    member.addMemberShip(memberShip1);
//
//    assertThrows(IllegalArgumentException.class, () -> {
//        member.addMemberShip(memberShip2);
//    });
//
//    }
//
//    @Test
//    void getCurrentMemberShipTest(){
//    MemberShip memberShip = new MemberShip();
//
//    member.addMemberShip(memberShip);
//
//    assertEquals(memberShip, member.getCurrentMemberShip());
//    }
//
//    @Test
//    void getAgeTest(){
//    assertEquals(Period.between(LocalDate.of(1991, 9, 6), LocalDate.now()).getYears(), member.getAge());
//    }
//
//    @Test
//    void isJuniorTest(){
//    Member junior = new Member(1, "Test", "", "", "", LocalDate.now().minusYears(17), new MemberShip());
//
//    Member senior = new Member(2, "Test", "", "", "", LocalDate.now().minusYears(18), new MemberShip());
//
//    assertTrue(junior.isJunior()); // Medlem under 18 år er junior = true
//    assertFalse(senior.isJunior()); // Medlem på 18 år er ikke junior = false
//    }
//
//    @Test
//    void addDisciplineTest(){
//    member.addDiscipline(Discipline.Crawl);
//
//    assertTrue(member.getDisciplines().contains(Discipline.Crawl));
//    }
//
//    @Test
//    void addSameDisciplineOnlyOnceTest(){
//    member.addDiscipline(Discipline.Crawl);
//    member.addDiscipline(Discipline.Crawl);
//
//    assertEquals(1, member.getDisciplines().size());
//    }
//}
