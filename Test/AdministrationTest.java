//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.time.LocalDate;
//
//class AdministrationTest {
//
//    Administration administration;
//    Member member1;
//    Member member2;
//    MemberFee fee1;
//    MemberFee fee2;
//
//    @BeforeEach
//    void setUp() {
//        administration = new Administration();
//
//        MemberShip membership1 = new MemberShip(111, 2026);
//        MemberShip membership2 = new MemberShip(222, 2026);
//
//
//        member1 = new Member(1, "Anders", "Copenhagen", "12345678", "anders@gmail.com", LocalDate.of(2000, 1, 1));
//
//        member2 = new Member(2, "Peter", "Roskilde", "87654321", "peter@gmail.com", LocalDate.of(2005, 1, 1));
//
//        fee1 = new MemberFee(member1);
//        fee2 = new MemberFee(member2);
//    }
//
//    @Test
//    void testAddMemberFee() {
//        administration.addMemberFee(fee1);
//
//        assertEquals(fee1.getAmount(), administration.expectedAnnualRevenue());
//    }
//
//    @Test
//    void testExpectedAnnualRevenue() {
//        administration.addMemberFee(fee1);
//        administration.addMemberFee(fee2);
//
//        assertEquals(fee1.getAmount() + fee2.getAmount(), administration.expectedAnnualRevenue());
//    }
//
//    @Test
//    void testShowMembersWithOutstandingPayment() {
//        administration.addMemberFee(fee1);
//        administration.addMemberFee(fee2);
//
//        fee1.memberHasPaid();
//
//        assertEquals(1, administration.showMembersWithOutstandingPayment().size());
//
//        assertTrue(administration.showMembersWithOutstandingPayment().contains(member2));
//    }
//
//    @Test
//    void testRegisterPayment() {
//        administration.addMemberFee(fee1);
//
//        assertTrue(administration.registerPayment(1));
//        assertEquals(PaymentResult.PAID, fee1.getPaymentResult());
//    }
//
//    @Test
//    void testRegisterPaymentAlreadyPaid() {
//        administration.addMemberFee(fee1);
//        fee1.memberHasPaid();
//
//        assertFalse(administration.registerPayment(1));
//    }
//
//    @Test
//    void testRegisterPaymentMemberNotFound() {
//        administration.addMemberFee(fee1);
//
//        assertFalse(administration.registerPayment(9999));
//    }
//
//    @Test
//    void testExpectedAnnualRevenueWithNoMembers() {
//        assertEquals(0.0, administration.expectedAnnualRevenue());
//    }
//}
