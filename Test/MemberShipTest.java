//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//class MemberShipTest {
//
//    @Test
//    void testDefaultMembershipIsNone() {
//        MemberShip memberShip = new MemberShip();
//
//        assertEquals(MemberShipStatus.NONE, memberShip.getStatus());
//        assertEquals(SwimmerType.NONE, memberShip.getSwimmerType());
//    }
//
//    @Test
//    void testActiveCasualMembership(){
//        MemberShip memberShip = new MemberShip(SwimmerType.CASUAL);
//
//        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
//        assertEquals(SwimmerType.CASUAL, memberShip.getSwimmerType());
//    }
//
//    @Test
//    void testActiveCompetitiveMembership() {
//        MemberShip memberShip = new MemberShip(SwimmerType.COMPETITIVE);
//
//        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
//        assertEquals(SwimmerType.COMPETITIVE, memberShip.getSwimmerType());
//    }
//
//    @Test
//    void testActiveMembershipThrowsExceptionWhenSwimmerTypeIsNone(){
//        assertThrows(IllegalArgumentException.class, () -> {
//            new MemberShip(SwimmerType.NONE);
//        });
//    }
//
//    @Test
//    void testSetStatusToActive(){
//        MemberShip memberShip = new MemberShip();
//
//        memberShip.setStatus(MemberShipStatus.ACTIVE);
//
//        assertEquals(MemberShipStatus.ACTIVE, memberShip.getStatus());
//    }
//
//    @Test
//    void testSetStatusToPassive(){
//        MemberShip memberShip = new MemberShip(SwimmerType.COMPETITIVE);
//
//        memberShip.setStatus(MemberShipStatus.PASSIVE);
//
//        assertEquals(MemberShipStatus.PASSIVE, memberShip.getStatus());
//        assertEquals(SwimmerType.NONE, memberShip.getSwimmerType());
//    }
//
//    @Test
//    void testSetStatusNullThrowsException(){
//        MemberShip memberShip = new MemberShip();
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            memberShip.setStatus(null);
//        });
//    }
//}