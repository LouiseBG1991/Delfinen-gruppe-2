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

        MemberFee memberfee = new MemberFee(member);
        administration.addMemberFee(memberfee);

        team.addMemberToTeam(member);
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

        int membersInTotal = 0;
        for (Member member : members) {
            membersInTotal++;
        }
        return membersInTotal;
    }

    //membersInTotal metode: Overvej at bruge members.size(); i stedet for til at returnerer antallet af elementer i listen


    //Henter historikken
    public List<MemberShip> getMemberShipHistory(int memberId) {
        Member member = findMemberByMemberId(memberId);
        if (member != null) {
            return member.getMemberShips();
        }
        return new ArrayList<>();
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

    //OBS: Skal lige kigges igennem

    // Bedste tid i hver disciplin for junior og senior
//    public List<TrainingResult> getBestJuniorResultInEachDiscipline(){
//        return trainerAdministration.getBestJuniorResultInEachDiscipline();
//    }
//
//    public List<TrainingResult> getBestSeniorResultInEachDiscipline(){
//        return trainerAdministration.getBestSeniorResultInEachDiscipline();
//    }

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


}