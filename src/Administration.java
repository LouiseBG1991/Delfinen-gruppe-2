import java.time.LocalDate;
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
            if (memberFee.getMemberShip().getMemberId() == memberShip.getMemberId() && memberFee.getMemberShip().getSeasonYear() == memberShip.getSeasonYear()) {
                return true;
            }
        }
        return false;
    }

    //if member is changing membership, removes unpaid fee
    public boolean removeUnpaidFee(MemberShip memberShip) {
        for (int index = 0; index < memberFees.size(); index++) {
            MemberFee fee = memberFees.get(index);

            boolean sameMember = fee.getMemberShip().getMemberId() == memberShip.getMemberId();
            boolean sameSeason = fee.getMemberShip().getSeasonYear() == memberShip.getSeasonYear();
            boolean notPaid = fee.getPaymentResult() == PaymentResult.NOT_PAID;

            if (sameMember && sameSeason && notPaid) {
                memberFees.remove(index);
                return true;
            }
        }
        return false;

    }
    public void setMemberFees(List<MemberFee> memberFees) {
        this.memberFees = memberFees;
    }

    public double expectedAnnualRevenue() {
        int year = LocalDate.now().getYear();
        double totalRevenue = 0;
        for (MemberFee memberFee : memberFees) {
            if (memberFee.getMemberShip().getSeasonYear() == year) {
                totalRevenue += memberFee.getAmount();
            }
        }
        return totalRevenue;
    }

    // Members whose fee is unpaid AND past its due date (each member listed once)
    public List<Member> showMembersWithOutstandingPayment() {
        List<Member> outstanding = new ArrayList<>();
        for (MemberFee memberFee : memberFees) {
            if (memberFee.isOverDue() && !outstanding.contains(memberFee.getMember())) {
                outstanding.add(memberFee.getMember());
            }
        }
        return outstanding;
    }

    // pays the members first unpaid fee
    public boolean registerPayment(int memberId) {
        for (MemberFee memberFee : memberFees) {
            if (memberFee.getMember().getMemberId() == memberId && memberFee.getPaymentResult() == PaymentResult.NOT_PAID) {
                memberFee.memberHasPaid();
                return true;
            }
        }
        return false;
    }
}
