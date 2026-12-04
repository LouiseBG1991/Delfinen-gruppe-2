import java.io.BufferedReader;
import java.io.BufferedWriter;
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
                Member member = csvMapper.memberFromCsv(line);
                members.add(member);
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
                CompetitionResult competitionResult = csvMapper.competitionResultFromCsv(line);
                competitionResults.add(competitionResult);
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
                TrainingResult trainingResult = csvMapper.trainingResultsFromCsv(line);
                trainingResults.add(trainingResult);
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
                MemberShip memberShip = csvMapper.memberShipFromCsv(line);
                memberShips.add(memberShip);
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
                MemberFee memberFee = csvMapper.memberFeeFromCsv(line);
                memberFees.add(memberFee);
            }
        }
        return memberFees;

    }

}
