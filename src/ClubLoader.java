import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ClubLoader {
    private CsvMapper csvMapper;

    public ClubLoader(CsvMapper csvMapper) {
        this.csvMapper = csvMapper;
    }

    public List<Member> loadMembers(String filename) throws IOException {
        List<Member> members = new ArrayList<>();
        Path path = Path.of(filename);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    Member member = csvMapper.memberFromCsv(line);
                    members.add(member);
                } catch (Exception e) {
                    IO.println("Springer ugyldig linje over i " + filename + ": " + line);
                }
            }
        }
        return members;
    }


    public List<CompetitionResult> loadCompetitionResults(String filename) throws IOException {
        List<CompetitionResult> competitionResults = new ArrayList<>();
        Path path = Path.of(filename);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    CompetitionResult competitionResult = csvMapper.competitionResultFromCsv(line);
                    competitionResults.add(competitionResult);
                } catch (Exception e) {
                    IO.println("Springer ugyldig linje over i " + filename + ": " + line);
                }
            }
        }
        return competitionResults;
    }


    public List<TrainingResult> loadTrainingResults(String filename) throws IOException {
        List<TrainingResult> trainingResults = new ArrayList<>();
        Path path = Path.of(filename);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    TrainingResult trainingResult = csvMapper.trainingResultsFromCsv(line);
                    trainingResults.add(trainingResult);
                } catch (Exception e) {
                    IO.println("Springer ugyldig linje over i " + filename + ": " + line);
                }
            }
        }
        return trainingResults;
    }


    public List<MemberShip> loadMemberShips(String filename) throws IOException {
        List<MemberShip> memberShips = new ArrayList<>();
        Path path = Path.of(filename);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    MemberShip memberShip = csvMapper.memberShipFromCsv(line);
                    memberShips.add(memberShip);
                } catch (Exception e) {
                    IO.println("Springer ugyldig linje over i " + filename + ": " + line);
                }
            }
        }
        return memberShips;
    }

    public List<MemberFee> loadMemberFees(String filename) throws IOException {
        List<MemberFee> memberFees = new ArrayList<>();
        Path path = Path.of(filename);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    MemberFee memberFee = csvMapper.memberFeeFromCsv(line);
                    memberFees.add(memberFee);
                } catch (Exception e) {
                    IO.println("Springer ugyldig linje over i " + filename + ": " + line);
                }
            }
        }
        return memberFees;
    }

}
