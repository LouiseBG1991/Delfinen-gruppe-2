import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TrainerAdministration {

    private Club club;
    private Team team;
    private List<TrainingResult> trainingResults;
    private List<CompetitionResult> competitionResults;

    public TrainerAdministration(Team team) {
        this.team = team;
        this.trainingResults = new ArrayList<>();
        this.competitionResults = new ArrayList<>();

    }

    public void addTrainingResults(TrainingResult result) {
        trainingResults.add(result);
    }

    public void addCompetitionResults(CompetitionResult result) {
        competitionResults.add(result);
    }

    public List<TrainingResult> getTrainingResults() {
        return trainingResults;
    }

    public List<CompetitionResult> getCompetitionResults() {
        return competitionResults;
    }
    public List getSeniorTeam(){
        return team.getSeniors();
    }

    public List getJuniorTeam(){
        return team.getJuniors();
    }



    public List<TrainingResult> getBestJuniorResultInEachDiscipline() {
        return getBestResultInEachDiscipline(team.getJuniors());
    }

    public List<TrainingResult> getBestSeniorResultInEachDiscipline() {
        return getBestResultInEachDiscipline(team.getSeniors());
    }


    public List<TrainingResult> getBestResultInEachDiscipline(List<Member> competitionSwimmers) {
        List<TrainingResult> bestResults = new ArrayList<>();

        List<Discipline> disciplines = List.of(
                Discipline.Crawl,
                Discipline.Rygcrawl,
                Discipline.Brystsvømning,
                Discipline.Butterfly
        );

        for (Discipline discipline : disciplines) {

            TrainingResult bestResult = null;

            for (TrainingResult result : trainingResults) {
                if (competitionSwimmers.contains(result.getMember()) && result.getDiscipline() == discipline) {
                    if (bestResult == null || result.getFinishTime() < bestResult.getFinishTime()) {
                        bestResult = result;
                    }
                }
            }
            if (bestResult != null) {
                bestResults.add(bestResult);

            }
        }
        return bestResults;
    }

    public List<CompetitionResult> getBestCompetitionResultInEachDiscipline(List<Member> competitionSwimmers) {
        List<CompetitionResult> bestResults = new ArrayList<>();

        List<Discipline> disciplines = List.of(
                Discipline.Crawl,
                Discipline.Rygcrawl,
                Discipline.Brystsvømning,
                Discipline.Butterfly
        );

        for (Discipline discipline : disciplines) {

            CompetitionResult bestResult = null;

            for (CompetitionResult result : competitionResults) {
                if (competitionSwimmers.contains(result.getMember()) && result.getDiscipline() == discipline) {
                    if (bestResult == null || result.getFinishTime() < bestResult.getFinishTime()) {
                        bestResult = result;
                    }
                }
            }
            if (bestResult != null) {
                bestResults.add(bestResult);
            }
        }
        return bestResults;
    }

    public List<TrainingResult> getTop5(Discipline discipline) {
        return trainingResults.stream()
                .filter(r -> r.getDiscipline() == discipline)
                .sorted(Comparator.comparingDouble(TrainingResult::getFinishTime))
                .limit(5)
                .toList();
    }

    public List<CompetitionResult> getTop5CompetitionForMember(int memberId) {
        var foundMember = club.findMemberByMemberId(memberId);
        if (memberId != 0) {
            return competitionResults.stream()
                    .filter(i -> i.getMember() == foundMember)
                    .sorted(Comparator.comparingDouble(CompetitionResult::getFinishTime))
                    .limit(5)
                    .toList();

        }
        return new ArrayList<>();
    }

    public List<TrainingResult> getTop5TrainingResultForMember(int memberId) {
        var foundMember = club.findMemberByMemberId(memberId);
        if (memberId != 0) {
            return trainingResults.stream()
                    .filter(i -> i.getMember() == foundMember)
                    .sorted(Comparator.comparingDouble(TrainingResult::getFinishTime))
                    .limit(5)
                    .toList();
        }
        return new ArrayList<>();
    }

}
