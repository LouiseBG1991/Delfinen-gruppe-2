import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class MemberFeeTest {
    MemberShip memberShip;
    MemberFee memberFee;
    Member member;

    @BeforeEach
    void setup(){
        memberShip = new MemberShip(111, 2026);
        memberShip.setActive(SwimmerType.COMPETITIVE);
        member = new Member(111, "Anders", "Hørkær 7F","51931177", "andersgraa@gmail.com", LocalDate.of(2004, 11, 7));
        memberFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID,
                MemberFee.calculateFeeByMemberShip(member, memberShip), LocalDate.now().plusDays(8));
    }
    @Test
    void gettersTest(){
        assertEquals(memberShip,memberFee.getMemberShip());
        assertEquals(memberFee.getMember(), member);
        assertEquals(PaymentResult.NOT_PAID, memberFee.getPaymentResult());
        assertEquals(1600, memberFee.getAmount());
    }

    @Test
    void CalculateMemberShipFeeTest(){
        var x18 = new Member(0, null, null, null, null, LocalDate.of(2008,11,20));

        var x17 = new Member(0, null, null, null, null, LocalDate.of(2009,11,21)); //Ændret år fra 2008 til 2009

        var x60 = new Member(0, null, null, null, null, LocalDate.of(1966,1,20));


        var x0 = new Member(0, null, null, null, null, LocalDate.of(2026,11,25));


        assertEquals(1600, MemberFee.calculateFeeByMemberShip(x18, memberShip)); // Medlem på 18 år betaler 1600 kr.
        assertEquals(1000, MemberFee.calculateFeeByMemberShip(x17, memberShip)); // Medlem under 18 år betaler 1000 kr.
        assertEquals(1200, MemberFee.calculateFeeByMemberShip(x60, memberShip)); // Medlem på 60 år betaler 1200 kr.
        assertEquals(1000, MemberFee.calculateFeeByMemberShip(x0, memberShip)); // Medlem på 0 år betaler 1000 kr.
    }

    @Test
    void memberHasPaidTest(){
        memberFee.memberHasPaid();

        assertEquals(PaymentResult.PAID, memberFee.getPaymentResult());
    }

    @Test
    void dueDateTest(){
        assertEquals(LocalDate.now().plusDays(8), memberFee.getDueDate());
    }

    @Test
    void isOverDueTest(){
        MemberFee overDueFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, 1600, LocalDate.now().minusDays(1));

        assertTrue(overDueFee.isOverDue());
    }


    @Test
    void isNotOverDueTest(){
        assertFalse(memberFee.isOverDue());
    }

    @Test
    void isNotOverDueWhenAlreadyPaidTest(){
        MemberFee paidFee = new MemberFee(member, memberShip, PaymentResult.PAID, 1600, LocalDate.now().minusDays(1));

        assertFalse(paidFee.isOverDue());
    }

    @Test
    void passiveMemberFeeTest(){
        memberShip.setPassive();

        MemberFee passiveFee = new MemberFee(member, memberShip, PaymentResult.NOT_PAID, MemberFee.calculateFeeByMemberShip(member,
                memberShip), LocalDate.now().plusDays(8));

        assertEquals(500, passiveFee.getAmount());
    }
}

