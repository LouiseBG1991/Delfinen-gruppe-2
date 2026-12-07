import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

class AdministrationTest {

    Administration administration;


    @BeforeEach
    void setUp() {
       administration = new Administration();

    }

    @Test
    void testAddMemberFee() {
        MemberShip memberShip = new MemberShip(111, 2026);
        Member member = new Member(111, "Anna", "Skyttegade 19", "21212121","anna@gmail.com", LocalDate.of(1991, 9, 6));
        MemberFee memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026, 12, 30));
        administration.addMemberFee(memberFee);

        assertEquals(1, administration.getMemberFees().size());
    }

    @Test
    void testDoesMemberHaveAFee() {
        MemberShip memberShip = new MemberShip(111, 2026);
        Member member = new Member(111, "Anna", "Skyttegade 19", "21212121","anna@gmail.com", LocalDate.of(1991, 9, 6));
        MemberFee memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026, 12, 30));
        MemberFee memberFee2 = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026, 12, 30));
        administration.addMemberFee(memberFee);
        administration.addMemberFee(memberFee2);
        assertEquals(1, administration.getMemberFees().size());

    }

    @Test
    void testExpectedAnnualRevenue() {
        int currentYear = LocalDate.now().getYear();
        MemberShip memberShip = new MemberShip(111, currentYear);
        MemberShip memberShip2 = new MemberShip(222, currentYear);
        Member member2 = new Member(222, "Ole", "Elmegade", "23232323", "ole@gmail.com", LocalDate.of(1980, 10, 11));
        Member member = new Member(111, "Anna", "Skyttegade 19", "21212121","anna@gmail.com", LocalDate.of(1991, 9, 6));
        MemberFee memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026, 12, 30));
        MemberFee memberFee2 = new MemberFee(member2, memberShip2,PaymentResult.NOT_PAID, 1600, LocalDate.of(2026, 12, 30));
        administration.addMemberFee(memberFee);
        administration.addMemberFee(memberFee2);

        double expected = memberFee.getAmount() + memberFee2.getAmount();

        assertEquals(expected, administration.expectedAnnualRevenue());
    }

    @Test
    void testShowMembersWithOutstandingPayment() {
        MemberShip memberShip = new MemberShip(111, 2026);
        Member member = new Member(222, "Ole", "Elmegade", "23232323", "ole@gmail.com", LocalDate.of(1980, 10, 11));
        MemberFee memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026,12,1));
        administration.addMemberFee(memberFee);


       List<Member> outstanding = administration.showMembersWithOutstandingPayment();

       assertEquals(1, outstanding.size());
       assertTrue(outstanding.contains(member));


    }

    @Test
    void testRegisterPayment() {
        MemberShip memberShip = new MemberShip(222, 2026);
        Member member = new Member(222, "Ole", "Elmegade", "23232323", "ole@gmail.com", LocalDate.of(1980, 10, 11));
        MemberFee memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.of(2026,12,1));
        administration.addMemberFee(memberFee);


        assertTrue(administration.registerPayment(222));
        assertEquals(PaymentResult.PAID, memberFee.getPaymentResult());
    }



    @Test
    void testExpectedAnnualRevenueWithNoMembers() {
        assertEquals(0.0, administration.expectedAnnualRevenue());
    }
}
