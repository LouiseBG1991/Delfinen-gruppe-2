void main(String[] args) {

    Club club = new Club();
    CsvMapper csvMapper = new CsvMapper(club);
    ClubSaver clubSaver = new ClubSaver(csvMapper);
    ClubLoader clubLoader = new ClubLoader(csvMapper);
//    String clubPath = args[0];





    try {
        List<Member> loadMembers = clubLoader.loadMembers("members.csv");
        for (Member member : loadMembers) {
            club.addMember(member);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde members.csv");
    }

    try {
        List<MemberShip> loadMemberShips = clubLoader.loadMemberShips("memberships.csv");
        for (MemberShip memberShip : loadMemberShips) {
            club.addMembership(memberShip.getMemberId(), memberShip);
        }
    } catch (Exception e) {
        IO.println("Kunne ikke finde memberships.csv");
    }

    try {
        List<MemberFee> loadMemberFees = clubLoader.loadMemberFees("memberfees.csv");
        for (MemberFee memberfee : loadMemberFees) {
            club.addMemberFee(memberfee);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde memberfees.csv");
    }

    try {
        List<TrainingResult> loadTrainingResults = clubLoader.loadTrainingResults("trainingresults.csv");
        for (TrainingResult trainingResult : loadTrainingResults) {
            club.addTrainingResult(trainingResult);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde trainingresults.csv");
    }

    try {
        List<CompetitionResult> loadCompetitionResults = clubLoader.loadCompetitionResults("competitionresults.csv");
        for (CompetitionResult competitionResult : loadCompetitionResults) {
            club.addCompetitionResult(competitionResult);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde competitionresults.csv");
    }

    UI ui = new UI(club);
    ui.Run();
    
    try {
        clubSaver.saveMembers(club.getMembers(), "members.csv");
        clubSaver.saveMemberships(club.getMemberShips(), "memberships.csv");
        clubSaver.saveMemberFees(club.getMemberFees(), "memberfees.csv");
        clubSaver.saveTrainingResults(club.getTrainingResults(), "trainingresults.csv");
        clubSaver.saveCompetitionResults(club.getCompetitionResults(), "competitionresults.csv");
        IO.println("Alle data blev gemt.");
    } catch (IOException e) {
        IO.println("Kunne ikke gemmes. ");

    }


}