import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MemberShipTest {

    @Test
    void testDefaultMembershipIsNone() {
        MemberShip memberShip = new MemberShip(111, 2026);

        assertEquals(111, memberShip.getMemberId());
        assertEquals(2026, memberShip.getSeasonYear());
        assertEquals(MemberShipStatus.NONE, memberShip.getStatus());
        assertEquals(SwimmerType.NONE, memberShip.getSwimmerType());
    }

    @Test
    void testActiveCasualMembership(){
        MemberShip memberShip = new MemberShip(111, SwimmerType.CASUAL);


        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
        assertEquals(SwimmerType.CASUAL, memberShip.getSwimmerType());
        assertTrue(memberShip.isActive());
    }

    @Test
    void testActiveCompetitiveMembership() {
        MemberShip memberShip = new MemberShip(111, SwimmerType.COMPETITIVE);

        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
        assertEquals(SwimmerType.COMPETITIVE, memberShip.getSwimmerType());
        assertTrue(memberShip.isActive());
    }

    @Test
    void testActiveMembershipThrowsExceptionWhenSwimmerTypeIsNone(){
        MemberShip memberShip = new MemberShip(111, 2026);

        assertThrows(IllegalArgumentException.class, () -> {
            memberShip.setActive(SwimmerType.NONE);
        });
    }

    @Test
    void testActiveMembershipThrowsExceptionWhenSwimmerTypeIsNull(){
        MemberShip memberShip = new MemberShip(111, 2026);

        assertThrows(IllegalArgumentException.class, () -> {
            memberShip.setActive(null);
        });
    }


    @Test
    void testSetStatusToActive(){
        MemberShip memberShip = new MemberShip(111, 2026);

        memberShip.setStatus(MemberShipStatus.ACTIVE);

        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
    }

    @Test
    void testSetStatusToPassive(){
        MemberShip memberShip = new MemberShip(111, SwimmerType.COMPETITIVE);

        memberShip.setPassive();

        assertEquals(MemberShipStatus.PASSIVE, memberShip.getStatus());
        assertEquals(SwimmerType.NONE, memberShip.getSwimmerType());
        assertFalse(memberShip.isActive());
    }

    @Test
    void testSetSwimmerType() {
        MemberShip memberShip = new MemberShip(111, SwimmerType.COMPETITIVE);

        memberShip.setSwimmerType(SwimmerType.CASUAL);

        assertEquals(SwimmerType.CASUAL, memberShip.getSwimmerType());
    }

    @Test
    void testSetStatusNullThrowsException(){
        MemberShip memberShip = new MemberShip(111, SwimmerType.COMPETITIVE);

        assertThrows(IllegalArgumentException.class, () -> {
            memberShip.setStatus(null);
        });
    }

    @Test
    void testSetSwimmerTypeWhenNotActiveThrowsException() {
        MemberShip memberShip = new MemberShip(111, 2026);

        assertThrows(IllegalStateException.class, () ->
                memberShip.setSwimmerType(SwimmerType.COMPETITIVE)
        );
    }

    @Test
    void testSetSwimmerTypeNoneWhenNotActive() {
        MemberShip memberShip = new MemberShip(111, 2026);

        memberShip.setSwimmerType(SwimmerType.NONE);

        assertEquals(SwimmerType.NONE, memberShip.getSwimmerType());
    }

    // --- Age tests ---

    @Test
    void testCalculateAge() {
        MemberShip memberShip = new MemberShip(111, 2026);
        LocalDate birthday = LocalDate.now().minusYears(20);

        assertEquals(20, memberShip.calculateAge(birthday));
    }

    @Test
    void testIsJunior() {
        MemberShip memberShip = new MemberShip(111, 2026);
        LocalDate birthday = LocalDate.now().minusYears(17);

        assertTrue(memberShip.isJunior(birthday));
    }

    @Test
    void testIsSenior() {
        MemberShip memberShip = new MemberShip(111, 2026);
        LocalDate birthday = LocalDate.now().minusYears(18);

        assertTrue(memberShip.isSenior(birthday));
    }

    @Test
    void testIsNotSenior() {
        MemberShip memberShip = new MemberShip(111, 2026);
        LocalDate birthday = LocalDate.now().minusYears(17);

        assertFalse(memberShip.isSenior(birthday));
    }

    @Test
    void testIsNotJunior() {
        MemberShip memberShip = new MemberShip(111, 2026);
        LocalDate birthday = LocalDate.now().minusYears(18);

        assertFalse(memberShip.isJunior(birthday));
    }
}