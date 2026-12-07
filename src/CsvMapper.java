import java.time.LocalDate;

public class CsvMapper {
    private final String delimiter = ",";
    public Club club;

    public CsvMapper(Club club) {
        this.club = club;
    }

    private Member findMemberOrThrow(int memberId) {
        Member member = club.findMemberByMemberId(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Ukendt medlemsnummer: " + memberId);
        }
        return member;
    }

    // Members

    public Member memberFromCsv(String line) {
        String[] tokens = line.split(delimiter, -1);
        int memberID = Integer.parseInt(tokens[0]);
        String name = tokens[1];
        String address = tokens[2];
        String phoneNumber = tokens[3];
        String email = tokens[4];
        LocalDate birthday = LocalDate.parse(tokens[5]);
        return new Member(memberID, name, address, phoneNumber, email, birthday);
    }

    public String memberToCsv(Member member) {
        return member.getMemberId() + delimiter
                + member.getName() + delimiter
                + member.getAddress() + delimiter
                + member.getPhoneNumber() + delimiter
                + member.getEmail() + delimiter
                + member.getBirthday();
    }
    // CompetitionResults

    public CompetitionResult competitionResultFromCsv(String line) {
        String[] tokens = line.split(delimiter, -1);
        Member member = findMemberOrThrow(Integer.parseInt(tokens[0]));
        Discipline discipline = Discipline.valueOf(tokens[1]);
        double finishTime = Double.parseDouble(tokens[2]);
        LocalDate date = LocalDate.parse(tokens[3]);
        String competitionName = tokens[4];
        int placement = Integer.parseInt(tokens[5]);
        String place = tokens[6];
        return new CompetitionResult(member, discipline, finishTime, date, competitionName, placement, place);
    }

    public String competitionResultsToCsv(CompetitionResult competitionResult) {
        return competitionResult.getMember().getMemberId() + delimiter
                + competitionResult.getDiscipline() + delimiter
                + competitionResult.getFinishTime() + delimiter
                + competitionResult.getDate() + delimiter
                + competitionResult.getCompetitionName() + delimiter
                + competitionResult.getPlacement() + delimiter
                + competitionResult.getPlace();
    }

    // TrainingResults

    public TrainingResult trainingResultsFromCsv(String line) {
        String[] tokens = line.split(delimiter, -1);
        Member member = findMemberOrThrow(Integer.parseInt(tokens[0]));
        Discipline discipline = Discipline.valueOf(tokens[1]);
        double finishTime = Double.parseDouble(tokens[2]);
        LocalDate date = LocalDate.parse(tokens[3]);
        return new TrainingResult(member, discipline, finishTime, date);
    }

    public String trainingResultsToCsv(TrainingResult trainingResult) {
        return trainingResult.getMember().getMemberId() + delimiter
                + trainingResult.getDiscipline() + delimiter
                + trainingResult.getFinishTime() + delimiter
                + trainingResult.getDate();
    }

    // Memberships

    public MemberShip memberShipFromCsv(String line) {
        String[] tokens = line.split(delimiter, -1);
        int memberId = Integer.parseInt(tokens[0]);
        int seasonYear = Integer.parseInt(tokens[1]);
        MemberShipStatus status = MemberShipStatus.valueOf(tokens[2]);
        SwimmerType swimmerType = SwimmerType.valueOf(tokens[3]);
        MemberShip memberShip = new MemberShip(memberId, seasonYear);

        if (status == MemberShipStatus.ACTIVE) {
            memberShip.setActive(swimmerType);
        } else if (status == MemberShipStatus.PASSIVE) {
            memberShip.setPassive();
        }
        return memberShip;
    }

    public String memberShipToCsv(MemberShip memberShip) {
        return memberShip.getMemberId() + delimiter
                + memberShip.getSeasonYear() + delimiter
                + memberShip.getStatus() + delimiter
                + memberShip.getSwimmerType();
    }


    public MemberFee memberFeeFromCsv(String line) {
        String[] tokens = line.split(delimiter, -1);
        Member member = findMemberOrThrow(Integer.parseInt(tokens[0]));
        PaymentResult paymentResult = PaymentResult.valueOf(tokens[1]);
        double amount = Double.parseDouble(tokens[2]);
        LocalDate dueDate = LocalDate.parse(tokens[3]);
        boolean hasSeason = tokens.length > 4 && !tokens[4].isBlank();

        MemberShip memberShip = null;
        for (MemberShip membership : member.getMemberShips()) {
            if (hasSeason) {
                if (membership.getSeasonYear() == Integer.parseInt(tokens[4].trim())) {
                    memberShip = membership;
                }
            } else if (memberShip == null || membership.getSeasonYear() > memberShip.getSeasonYear()) {
                memberShip = membership;
            }
        }
        if (memberShip == null) {
            throw new IllegalArgumentException("Intet medlemskab fundet til kontingentet");
        }
        return new MemberFee(member, memberShip, paymentResult, amount, dueDate);
    }

    public String memberFeeToCsv(MemberFee memberFee) {
        return memberFee.getMember().getMemberId() + delimiter
                + memberFee.getPaymentResult() + delimiter
                + memberFee.getAmount() + delimiter
                + memberFee.getDueDate() + delimiter
                + memberFee.getMemberShip().getSeasonYear();
    }
}