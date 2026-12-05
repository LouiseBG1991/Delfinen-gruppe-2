import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Club {
    private List<Member> members = new ArrayList<>();
    private Administration administration = new Administration();
    private Team team = new Team();
    private TrainerAdministration trainerAdministration = new TrainerAdministration(team);


    public double getExpectedAnnualRevenue() {
        return administration.expectedAnnualRevenue();
    }

    public List<Member> getMembersWithOutstandingPayment() {
        return administration.showMembersWithOutstandingPayment();
    }

    public boolean registerPayment(int memberId) {
        return administration.registerPayment(memberId);
    }

    public void addMember(Member member) {
        doesMemberIdAlreadyExist(member.getMemberId());
        members.add(member);
    }
    public List<Member> getMembers() {
        return members;
    }

    public Member findMemberByMemberId(int memberId) {
        for (Member member : members) {
            if (memberId == member.getMemberId()) {
                return member;
            }
        }
        return null;
    }

    public void doesMemberIdAlreadyExist(int memberId) {
        if (findMemberByMemberId(memberId) != null) {
            throw new IllegalArgumentException();
        }
    }

    public int membersInTotal() {
        return members.size();
    }

    public List<MemberFee> getMemberFees() {
        return administration.getMemberFees();
    }

    public void addMemberFee(MemberFee memberFee) {
        administration.addMemberFee(memberFee);
    }


    //Henter historikken
    public List<MemberShip> getMemberShips() {
        List<MemberShip> memberShips = new ArrayList<>();
        for (Member member : members) {
            memberShips.addAll(member.getMemberShips());
        }
        return memberShips;
    }

    //Henter aktuelle medlemskab
    public MemberShip getCurrentMemberShip(int memberId) {
        Member member = findMemberByMemberId(memberId);

        if (member != null) {
            return member.getCurrentMemberShip();
        }
        return null;
    }

    //Tilføjer nyt medlemskab
    public void addMembership(int memberId, MemberShip memberShip) {
        Member member = findMemberByMemberId(memberId);

        if (member == null) {
            throw new IllegalArgumentException();
        }
        member.addMemberShip(memberShip);

        // Only this season's membership decides team placement
        if (memberShip.getSeasonYear() == LocalDate.now().getYear()) {
            team.addMemberToTeam(member);
        }
    }

    // Opdateret

    public void addTrainingResult(TrainingResult result) {
        trainerAdministration.addTrainingResults(result);
    }

    public void addCompetitionResult(CompetitionResult result) {
        trainerAdministration.addCompetitionResults(result);
    }

    public List<TrainingResult> getTrainingResults() {
        return trainerAdministration.getTrainingResults();
    }

    public List<CompetitionResult> getCompetitionResults() {
        return trainerAdministration.getCompetitionResults();
    }

    // Top 5 for en specifik disciplin
    public List<TrainingResult> getTop5(Discipline discipline) {
        return trainerAdministration.getTop5(discipline);
    }

    // Personlig top 5 for et specifikt medlem
    public List<TrainingResult> getTop5TrainingResultForMember(int memberId){
        return trainerAdministration.getTop5TrainingResultForMember(memberId);
    }

    public List<CompetitionResult> getTop5CompetitionResultForMember(int memberId){
        return trainerAdministration.getTop5CompetitionForMember(memberId);
    }

    public List<Member> getJuniorTeam() {
        return team.getJuniors();
    }

    public List<Member> getSeniorTeam() {
        return team.getSeniors();
    }

    // skifter hold for et medlem hvis medlemskabet ændres
    public void refreshTeam(Member member) {
        team.removeMemberFromTeam(member);
        team.addMemberToTeam(member);
    }

    public boolean removeUnpaidFee(MemberShip memberShip) {
        return administration.removeUnpaidFee(memberShip);
    }

    public boolean isOnTeam(Member member) {
        return team.isOnTeam(member);
    }


}