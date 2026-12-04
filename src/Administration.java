import java.util.ArrayList;
import java.util.List;

public class Administration {

    private List<MemberFee> memberFees;

    public Administration() {
        this.memberFees = new ArrayList<>();
    }

    public void addMemberFee(MemberFee memberFee) {
        if (!doesMemberHaveAFee(memberFee.getMemberShip())) {
            memberFees.add(memberFee);
        }
    }

    public List<MemberFee> getMemberFees() {
        return memberFees;
    }



    public boolean doesMemberHaveAFee(MemberShip memberShip) {
        for (MemberFee memberFee : memberFees) {
            if(memberFee.getMemberShip().getMemberId() == memberShip.getMemberId() && memberFee.getMemberShip().getSeasonYear() == memberShip.getSeasonYear()) {
                return true;
            }
        }
        return false;
    }

    public void setMemberFees(List<MemberFee> memberFees) {
        this.memberFees = memberFees;
    }

    public double expectedAnnualRevenue() {
        double totalRevenue = 0;

        for (MemberFee memberFee : memberFees) {
            totalRevenue += memberFee.getAmount();
        }

        return totalRevenue;
    }

    public List<Member> showMembersWithOutstandingPayment() {
        List<Member> outstanding = new ArrayList<>();
        for (MemberFee memberFee : memberFees) {
            if (memberFee.getPaymentResult() == PaymentResult.NOT_PAID) {
                outstanding.add(memberFee.getMember());
            }
        }

        return outstanding;
    }

    public boolean registerPayment(int memberId) {
        for (MemberFee memberFee : memberFees) {
            if (memberFee.getMember().getMemberId() == memberId) {
                if (memberFee.getPaymentResult() == PaymentResult.PAID) {
                    return false;
                }

                memberFee.memberHasPaid();
                return true;
            }
        }

        return false;


    }

}
