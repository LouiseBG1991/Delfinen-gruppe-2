import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class UI {

    private Club club;

    public UI(Club club) {
        this.club = club;
    }

    // ---------- Hjælpemetoder til input ----------

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt).trim());
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et tal.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                double value = Double.parseDouble(IO.readln(prompt).trim().replace(",", "."));
                if (value > 0) {
                    return value;
                }
                IO.println("Tiden skal være større end 0.");
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et tal (f.eks. 62.45).");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(IO.readln(prompt).trim());
            } catch (DateTimeParseException e) {
                IO.println("Ugyldig dato. Brug formatet yyyy-mm-dd.");
            }
        }
    }

    private String readString(String prompt) {
        String input = "";
        while (input.isEmpty()) {
            input = IO.readln(prompt).trim();

            if (input.isEmpty()) {
                IO.println("Feltet må ikke være tomt. Prøv igen");

            }
        }

        return input;

    }

    private int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            IO.println("Tallet skal være større end 0.");
        }
    }

    private String readPhoneNumber() {
        while (true) {
            String input = IO.readln("Indtast telefonnummer: ").trim();
            if (input.matches("^\\d{8}$")) {
                return input;
            }
            IO.println("Ugyldigt telefonnummer. Prøv igen med otte cifre");
        }
    }

    private String readEmail() {
        while (true) {
            String input = IO.readln("Indtast email: ").trim();
            if (input.matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$")) {
                return input;
            }
            IO.println("Ugyldig email. Prøv igen med f.eks. navn@mail.dk");
        }
    }

    private LocalDate readBirthday() {
        while (true) {
            LocalDate date = readDate("Indtast fødselsdato (yyyy-mm-dd): ");
            if (date.isBefore(LocalDate.now())) {
                return date;
            }
            IO.println("Fødselsdatoen skal være i fortiden.");
        }
    }

    // New fee: not paid, due in 8 days
    private MemberFee createFee(Member member, MemberShip memberShip) {
        return new MemberFee(member, memberShip, PaymentResult.NOT_PAID,
                MemberFee.calculateFeeByMemberShip(member, memberShip), LocalDate.now().plusDays(8));
    }

    private Member askForMember() {
        Member member = club.findMemberByMemberId(readInt("Hvad er dit medlemsnummer: "));
        if (member == null) {
            IO.println("Medlemmet findes ikke.");
        }
        return member;
    }

    // ---------- Hovedmenu ----------

    public void Run() {
        boolean isRunning = true;

        while (isRunning) {
            ShowMenu();
            int choice = readInt("Hvad er dit valg? ");
            switch (choice) {
                case 0 -> isRunning = false;
                case 1 -> ShowKassererMenu();
                case 2 -> ShowTrainerMenu();
                case 3 -> ShowChairmanMenu();
                case 4 -> showMemberMenu();
                default -> IO.println("Ugyldigt valg.");
            }
        }
        IO.println("Farvel!");
    }

    public void ShowMenu() {
        IO.println();
        IO.println("1. Kasserer");
        IO.println("2. Træner");
        IO.println("3. Formand");
        IO.println("4. Medlem");
        IO.println("0. Afslut");
    }

    // ---------- Trænermenu ----------

    public void ShowTrainerMenu() {
        boolean trainerIsRunning = true;

        while (trainerIsRunning) {
            IO.println();
            IO.println("1. Stævneresultater");
            IO.println("2. Svømmediscipliner");
            IO.println("3. Tilføj svømmeresultat");
            IO.println("4. Top 5 i disciplin");
            IO.println("5. Træningsresultater");
            IO.println("0. Tilbage");

            int trainerChoice = readInt("Vælg en mulighed: ");

            switch (trainerChoice) {
                case 1 -> showCompetitionResults();
                case 2 -> showDisciplines();
                case 3 -> createSwimResult();
                case 4 -> showTop5();
                case 5 -> showTrainingResults();
                case 0 -> trainerIsRunning = false;
                default -> IO.println("Ugyldigt valg.");
            }
        }
    }

    private void createSwimResult() {
        IO.println();
        IO.println("---------Tilføj svømmeresultat---------");
        IO.println();

        int memberId = readInt("Indtast medlemsnummer: ");
        Member member = club.findMemberByMemberId(memberId);

        if (member == null) {
            IO.println("Medlemmet findes ikke.");
            return;
        }
        if (!club.isOnTeam(member)) {
            IO.println("Medlemmet er ikke aktiv konkurrencesvømmer (ikke på et hold).");
            return;
        }
        Discipline discipline = chooseDiscipline();
        double time = readDouble("Tid i sekunder: ");
        LocalDate date = readDate("Dato (yyyy-mm-dd): ");

        String isTraining = IO.readln("Er det et træningsresultat? (y/n): ").trim().toLowerCase();

        if (isTraining.equals("y")) {
            TrainingResult result = new TrainingResult(member, discipline, time, date);
            club.addTrainingResult(result);
        } else {
            String eventName = readString("Navn på stævne: ");
            int placement = readPositiveInt("Placering: ");
            String location = readString("Sted: ");
            CompetitionResult result = new CompetitionResult(member, discipline, time, date, eventName, placement, location);
            club.addCompetitionResult(result);
        }

        IO.println();
        IO.println("Resultatet er registreret.");
    }

    private void showCompetitionResults() {
        IO.println();
        IO.println("---------Stævneresultater---------");
        IO.println();

        List<CompetitionResult> results = club.getCompetitionResults();
        if (results.isEmpty()) {
            IO.println("Ingen stævneresultater registreret endnu.");
            return;
        }
        for (CompetitionResult r : results) {
            IO.println(r);
        }
    }

    private void showTrainingResults() {
        IO.println();
        IO.println("---------Træningsresultater---------");
        IO.println();

        List<TrainingResult> results = club.getTrainingResults();
        if (results.isEmpty()) {
            IO.println("Ingen træningsresultater registreret endnu.");
            return;
        }
        for (TrainingResult r : results) {
            IO.println(r);
        }
    }

    private void showTop5() {
        Discipline discipline = chooseDiscipline();

        IO.println();
        IO.println("————— Top 5: " + discipline + " —————");

        List<TrainingResult> top5 = club.getTop5(discipline);
        if (top5.isEmpty()) {
            IO.println("Ingen registrerede tider i denne disciplin endnu.");
            return;
        }

        int rank = 1;
        for (TrainingResult r : top5) {
            IO.println(rank + ". " + r);
            rank++;
        }
    }

    // -------------Medlemsmenu----------------

    public void showMemberMenu() {
        boolean memberIsRunning = true;
        while (memberIsRunning) {
            IO.println();
            IO.println("1. Mine bedste træningsresultater (top 5)");
            IO.println("2. Mine bedste stævneresultater (top 5)");
            IO.println("3. Svømmediscipliner");
            IO.println("0. Tilbage");

            int memberChoice = readInt("Vælg en mulighed: ");

            switch (memberChoice) {
                case 1 -> showTrainingResultsForMember();
                case 2 -> showCompetitionResultsForMember();
                case 3 -> showDisciplines();
                case 0 -> memberIsRunning = false;
                default -> IO.println("Ugyldigt valg.");
            }
        }
    }

    private void showTrainingResultsForMember() {
        Member member = askForMember();
        if (member == null) return;

        List<TrainingResult> results = club.getTop5TrainingResultForMember(member.getMemberId());
        IO.println("-------------------TOP 5 BEDSTE TRÆNINGSRESULTATER----------------");
        if (results.isEmpty()) {
            IO.println("Ingen træningsresultater registreret endnu.");
        }
        for (TrainingResult r : results) {
            IO.println(r);
            IO.println();
        }
    }

    private void showCompetitionResultsForMember() {
        Member member = askForMember();
        if (member == null) return;

        List<CompetitionResult> results = club.getTop5CompetitionResultForMember(member.getMemberId());
        IO.println("-------------------TOP 5 BEDSTE STÆVNERESULTATER----------------");
        if (results.isEmpty()) {
            IO.println("Ingen stævneresultater registreret endnu.");
        }
        for (CompetitionResult r : results) {
            IO.println(r);
            IO.println();
        }
    }

    // ---------- Formandsmenu ----------

    public void ShowChairmanMenu() {
        boolean chairmanIsRunning = true;

        while (chairmanIsRunning) {
            IO.println();
            IO.println("1. Opret medlem");
            IO.println("2. Rediger medlem");
            IO.println("3. Vis medlemmer");
            IO.println("4. Se medlemskabshistorik");
            IO.println("0. Tilbage");

            int chairmanChoice = readInt("Vælg en mulighed: ");
            switch (chairmanChoice) {
                case 1 -> registerMember();
                case 2 -> editMember();
                case 3 -> showMembers();
                case 4 -> printMemberShipHistory();
                case 0 -> chairmanIsRunning = false;
                default -> IO.println("Ugyldigt valg.");
            }
        }
    }


    private void registerMember() {
        IO.println();
        IO.println("--------Registrer nyt medlem---------");
        IO.println();

        int memberId = -1;

        while (memberId == -1) {
            try {
                int memberIdAsk = readInt("Indtast medlemsnummer: ");

                club.doesMemberIdAlreadyExist(memberIdAsk);
                memberId = memberIdAsk;

            } catch (IllegalArgumentException e) {
                IO.println("Medlemsnummeret findes allerede. Prøv igen");
            }
        }

        String name = readString("Indtast navn: ");
        String address = readString("Indtast adresse: ");

        String phoneNumber = readPhoneNumber();
        String email = readEmail();
        LocalDate birthday = readBirthday();

        Member member = new Member(memberId, name, address, phoneNumber, email, birthday);
        club.addMember(member);

        MemberShip memberShip = chooseMemberShip(memberId);
        club.addMembership(memberId, memberShip);

        club.addMemberFee(createFee(member, memberShip));

        IO.println();
        IO.println("Medlem registreret.");
        IO.println();
        IO.println(member);
    }

    private void editMember() {
        IO.println();
        IO.println("---------Rediger medlem---------");
        IO.println();

        Member member = null;
        while (member == null) {
            int chosenMember = readInt("Indtast medlemsnummer på det medlem, hvis oplysninger du vil redigere: ");
            member = club.findMemberByMemberId(chosenMember);

            if (member == null) {
                IO.println("Medlemmet findes ikke. Prøv igen.");
            }
        }

        IO.println();
        IO.println("Valgte medlem: ");
        IO.println(member);
        IO.println();


        boolean editIsRunning = true;
        while (editIsRunning) {
            IO.println();
            IO.println("1. Ændre navn");
            IO.println("2. Ændre email");
            IO.println("3. Ændre adresse");
            IO.println("4. Ændre telefonnummer");
            IO.println("5. Opret eller skift medlemskab for denne sæson");
            IO.println("0. Gå tilbage");

            int editWhat = readInt("\nHvad vil du gerne ændre? ");
            boolean changed = true;

            switch (editWhat) {
                case 1 -> member.setName(readString("Indtast nyt navn: ").trim());
                case 2 -> member.setEmail(readEmail());
                case 3 -> member.setAddress(readString("Indtast ny adresse: ").trim());
                case 4 -> member.setPhoneNumber(readPhoneNumber());
                case 5 -> {
                    MemberShip current = member.getCurrentMemberShip();
                    MemberShip chosen = chooseMemberShip(member.getMemberId());

                    if (current == null) {
                        club.addMembership(member.getMemberId(), chosen);
                        club.addMemberFee(createFee(member, chosen));
                    } else {
                        // Change the existing membership in place
                        if (chosen.isActive()) {
                            current.setActive(chosen.getSwimmerType());
                        } else {
                            current.setPassive();
                        }
                        club.refreshTeam(member);

                        // Unpaid fee is recalculated; a paid fee stays as it was
                        if (club.removeUnpaidFee(current)) {
                            club.addMemberFee(createFee(member, current));
                        } else {
                            IO.println("Kontingentet er allerede betalt og er derfor uændret.");
                        }
                    }
                }
                case 0 -> {
                    editIsRunning = false;
                    changed = false;
                }
                default -> {
                    IO.println("Ugyldigt valg.");
                    changed = false;
                }
            }

            if (changed) {
                IO.println("\nMedlemmet er opdateret.\n" + member);

                String moreChanges = readString("Ønsker du at ændre andre oplysninger? (ja/nej): ").trim();

                if (moreChanges.equalsIgnoreCase("nej")) {
                    editIsRunning = false;
                }
            }
        }
    }

    private void showMembers() {
        IO.println();
        IO.println("---------Vis oversigt over medlemmer---------");
        IO.println();

        if (club.getMembers().isEmpty()) {
            IO.println("Der er ingen medlemmer i klubben.");
            return;
        }

        IO.println("Antal medlemmer i klubben: " + club.membersInTotal());
        IO.println();
        for (Member member : club.getMembers()) {
            IO.println(member);
        }
    }

    private MemberShip chooseMemberShip(int memberId) {
        MemberShip memberShip = new MemberShip(memberId, LocalDate.now().getYear());

        while (memberShip.getStatus() == MemberShipStatus.NONE) {
            IO.println("""
                    Vælg medlemskab:
                    1. Passivt medlemskab
                    2. Aktivt medlemskab""");

            String menuChoice = IO.readln("Vælg (1-2): ").trim();

            switch (menuChoice) {
                case "1" -> memberShip.setPassive();
                case "2" -> {
                    memberShip.setStatus(MemberShipStatus.ACTIVE);
                    chooseSwimmerType(memberShip);
                }
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
        return memberShip;
    }

    private void printMemberShipHistory() {
        int memberId = readInt("Indtast medlemsnummer: ");
        Member member = club.findMemberByMemberId(memberId);

        if (member == null) {
            IO.println("Medlemmet blev ikke fundet.");
            return;
        }

        List<MemberShip> history = member.getMemberShips();
        if (history.isEmpty()) {
            IO.println("Ingen medlemskabshistorik registreret.");
            return;
        }

        for (MemberShip ms : history) {
            String statusText = switch (ms.getStatus()) {
                case ACTIVE -> "aktiv";
                case PASSIVE -> "passiv";
                default -> "Ukendt";
            };
            IO.println("Medlemmet var " + statusText + " i " + ms.getSeasonYear());
        }
    }

    private void chooseSwimmerType(MemberShip memberShip) {
        while (memberShip.getSwimmerType() == SwimmerType.NONE) {
            IO.println("""
                    Vælg svømmertype:
                    1. Motionist
                    2. Konkurrencesvømmer""");

            String typeChoice = IO.readln("Vælg (1-2): ").trim();

            try {
                switch (typeChoice) {
                    case "1" -> memberShip.setSwimmerType(SwimmerType.CASUAL);
                    case "2" -> memberShip.setSwimmerType(SwimmerType.COMPETITIVE);
                    default -> IO.println("Ugyldigt valg. Vælg 1 for Motionist eller 2 for Konkurrencesvømmer.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                IO.println("Motionist eller konkurrencesvømmer kræver, at man har et aktivt medlemskab.");
            }
        }
    }

    // ---------- Kasserer ----------

    private void ShowKassererMenu() {
        boolean kassererIsRunning = true;

        while (kassererIsRunning) {
            IO.println();
            IO.println("1. Årlig indtjening");
            IO.println("2. Medlemmer i restance");
            IO.println("3. Registrer betaling af kontingent");
            IO.println("0. Tilbage");

            int kassererChoice = readInt("Vælg en mulighed: ");

            switch (kassererChoice) {
                case 1 -> showExpectedAnnualRevenue();
                case 2 -> showMembersWithOutstandingPayment();
                case 3 -> registerPayment();
                case 0 -> kassererIsRunning = false;
                default -> IO.println("Ugyldigt valg.");
            }
        }
    }

    private void showExpectedAnnualRevenue() {
        IO.println();
        IO.println("---------Vis oversigt over forventet indtægt---------");
        IO.println();

        double revenue = club.getExpectedAnnualRevenue();
        IO.println("Forventet indtægt: " + revenue + " kr.");
    }

    private void showMembersWithOutstandingPayment() {
        IO.println();
        IO.println("---------Vis oversigt over medlemmer i restance---------");
        IO.println();

        List<Member> outstanding = club.getMembersWithOutstandingPayment();
        if (outstanding.isEmpty()) {
            IO.println("Ingen medlemmer i restance.");
        } else {
            IO.println("Medlemmer i restance: ");
            for (Member member : outstanding) {
                IO.println();
                IO.println(member);
            }
        }
    }

    private void registerPayment() {
        IO.println();
        IO.println("-----------Betaling af kontingent----------");
        IO.println();

        int memberId = readInt("Indtast medlemsnummer på det medlem, hvis kontingentbetaling du vil registrere: ");

        if (club.registerPayment(memberId)) {
            IO.println("Betalingen er registreret.");
        } else {
            IO.println("Betalingen kunne ikke registreres.");
        }
    }

    private Discipline chooseDiscipline() {
        Discipline[] disciplines = Discipline.values();

        while (true) {
            IO.println("Vælg disciplin:");
            for (var index = 0; index < disciplines.length; index++) {
                IO.println((index + 1) + ". " + disciplines[index]);
            }
            int choice = readInt("Vælg (1-" + disciplines.length + "): ");
            if (choice >= 1 && choice <= disciplines.length) {
                return disciplines[choice - 1];
            }
            IO.println("Ugyldigt valg. Prøv igen.");
        }
    }

    private void showDisciplines() {
        IO.println();
        IO.println("---------Svømmediscipliner---------");
        for (var disciplines : Discipline.values()) {
            IO.println("- " + disciplines);
        }
    }
}