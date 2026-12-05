void main(String[] args) {

    Club club = new Club();
    CsvMapper csvMapper = new CsvMapper(club);
    ClubSaver clubSaver = new ClubSaver(csvMapper);
    ClubLoader clubLoader = new ClubLoader(csvMapper);
//har rettet inden i loopet så hver gang den går igennem et member, at den kører en try/catch
    try {
        for (Member member : clubLoader.loadMembers("members.csv")) {
            try {
                club.addMember(member);
            } catch (IllegalArgumentException e) {
                IO.println("Medlemsnummer " + member.getMemberId() + " findes allerede - springer over.");
            }
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde members.csv");
    }

    try {
        for (MemberShip memberShip : clubLoader.loadMemberShips("memberships.csv")) {
            try {
                club.addMembership(memberShip.getMemberId(), memberShip);
            } catch (IllegalArgumentException e) {
                IO.println("Springer medlemskab over (ukendt medlem eller dublet): medlem " + memberShip.getMemberId());
            }
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde memberships.csv");
    }

    try {
        for (MemberFee memberFee : clubLoader.loadMemberFees("memberfees.csv")) {
            club.addMemberFee(memberFee);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde memberfees.csv");
    }

    try {
        for (TrainingResult trainingResult : clubLoader.loadTrainingResults("trainingresults.csv")) {
            club.addTrainingResult(trainingResult);
        }
    } catch (IOException e) {
        IO.println("Kunne ikke finde trainingresults.csv");
    }

    try {
        for (CompetitionResult competitionResult : clubLoader.loadCompetitionResults("competitionresults.csv")) {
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
