import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.channels.MembershipKey;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CsvMapperTest {

    private Club club;
    private CsvMapper csvMapper;
    private Member testMember;

    @BeforeEach
    void setup(){
        club = new Club();
        csvMapper = new CsvMapper(club);

        testMember = new Member(111, "Louise", "Norgesgade 17", "21212121","louise@gmail.com", LocalDate.of(1991, 9, 6));

        club.addMember(testMember);
    }

    // --- Member tests ---

    @Test
    void memberToCsvTest(){
        String csv = csvMapper.memberToCsv(testMember);

        assertEquals("111,Louise,Norgesgade 17,21212121,louise@gmail.com,1991-09-06", csv);
    }

    @Test
    void memberFromCsvTest(){
        String csv = "111,Louise,Norgesgade 17,21212121,louise@gmail.com,1991-09-06";

        Member result = csvMapper.memberFromCsv(csv);

        assertEquals(111, result.getMemberId());
        assertEquals("Louise", result.getName());
        assertEquals("Norgesgade 17", result.getAddress());
        assertEquals("21212121", result.getPhoneNumber());
        assertEquals("louise@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(1991, 9, 6), result.getBirthday());

    }

    // --- CompetitionResult tests ---

    @Test
    void competitionResultToCsvAndFromCsvTest(){
        LocalDate date = LocalDate.of(2026, 5, 10);
        CompetitionResult original = new CompetitionResult(
                testMember, Discipline.Crawl, 54.32, date, "DM Kortbane", 2, "Hvidovre");

        // Konverter til CSV-streng og tilbage igen til objekt
        String csv = csvMapper.competitionResultsToCsv(original);

        CompetitionResult parsed = csvMapper.competitionResultFromCsv(csv);

        assertEquals(testMember, parsed.getMember());
        assertEquals(Discipline.Crawl, parsed.getDiscipline());
        assertEquals(54.32, parsed.getFinishTime());
        assertEquals(date, parsed.getDate());
        assertEquals("DM Kortbane", parsed.getCompetitionName());
        assertEquals(2, parsed.getPlacement());
        assertEquals("Hvidovre", parsed.getPlace());
    }

    // --- TrainingResult tests ---

    @Test
    void trainingResultToCsvAndFromCsvTest(){
        LocalDate date = LocalDate.of(2026, 4, 15);
        TrainingResult original = new TrainingResult(testMember, Discipline.Butterfly, 61.5, date);

        String csv = csvMapper.trainingResultsToCsv(original);
        assertEquals("111,Butterfly,61.5,2026-04-15", csv);

        TrainingResult parsed = csvMapper.trainingResultsFromCsv(csv);

        assertEquals(testMember, parsed.getMember());
        assertEquals(Discipline.Butterfly, parsed.getDiscipline());
        assertEquals(61.5, parsed.getFinishTime());
        assertEquals(date, parsed.getDate());
    }

    // --- MemberShip tests ---

    @Test
    void memberShipToCsvAndFromCsvActiveTest(){
        MemberShip active = new MemberShip(111, 2026);
        active.setActive(SwimmerType.CASUAL);

        String csv = csvMapper.memberShipToCsv(active);
        assertEquals("111,2026,ACTIVE,CASUAL", csv);

        MemberShip parsed = csvMapper.memberShipFromCsv(csv);

        assertEquals(111, parsed.getMemberId());
        assertEquals(2026, parsed.getSeasonYear());
        assertEquals(MemberShipStatus.ACTIVE, parsed.getStatus());
        assertEquals(SwimmerType.CASUAL, parsed.getSwimmerType());
    }

    @Test
    void memberShipFromCsvPassiveTest(){
        MemberShip parsed = csvMapper.memberShipFromCsv("111,2026,PASSIVE,NONE");

        assertEquals(111, parsed.getMemberId());
        assertEquals(2026, parsed.getSeasonYear());
        assertEquals(MemberShipStatus.PASSIVE, parsed.getStatus());
        assertEquals(SwimmerType.NONE, parsed.getSwimmerType());
        assertFalse(parsed.isActive()); //Er passive og dermed ikke aktiv = false
    }

    @Test
    void memberShipFromCsvNoneTest(){
        MemberShip parsed = csvMapper.memberShipFromCsv("111,2026,NONE,NONE");

        assertEquals(111, parsed.getMemberId());
        assertEquals(2026, parsed.getSeasonYear());
        assertEquals(MemberShipStatus.NONE, parsed.getStatus());
        assertEquals(SwimmerType.NONE, parsed.getSwimmerType());
        assertFalse(parsed.isActive());
    }
}