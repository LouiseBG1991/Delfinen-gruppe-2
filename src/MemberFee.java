import java.time.LocalDate;

public class MemberFee {
    private final Member member;
    private final MemberShip memberShip; // the membership (season) the fee belongs to
    private PaymentResult paymentResult;
    private final double amount;
    private final LocalDate dueDate;

    // den eneste constructor til memberfee
    public MemberFee(Member member, MemberShip memberShip, PaymentResult paymentResult, double amount, LocalDate dueDate) {
        this.member = member;
        this.memberShip = memberShip;
        this.paymentResult = paymentResult;
        this.amount = amount;
        this.dueDate = dueDate;
    }

    public static double calculateFeeByMemberShip(Member member, MemberShip memberShip) {
        if (memberShip.getStatus() == MemberShipStatus.PASSIVE) {
            return 500;
        }
        int age = memberShip.calculateAge(member.getBirthday());
        if (age < 18) {
            return 1000;
        }
        if (age >= 60) {
            return 1200;
        }
        return 1600;
    }

    public MemberShip getMemberShip() {
        return memberShip;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public PaymentResult getPaymentResult() {
        return paymentResult;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isOverDue() {
        return paymentResult == PaymentResult.NOT_PAID && LocalDate.now().isAfter(dueDate);
    }

    public void memberHasPaid() {
        this.paymentResult = PaymentResult.PAID;
    }
}
 