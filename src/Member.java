import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Member {

    private int memberId;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private LocalDate birthday;
    private MemberShip membership;
    private List<Discipline> disciplines = new ArrayList<>();
    private List<MemberShip> memberShips = new ArrayList<>(); // Liste til flere sæsoner

    public Member(int memberId, String name, String address, String phoneNumber, String email, LocalDate birthday, MemberShip memberShip) {
        this.memberId = memberId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.birthday = birthday;
        this.membership = memberShip;

    }

    //Getters og setters

    public List<Discipline> getDisciplines(){
        return disciplines;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public MemberShip getMembership() {
        return membership;
    }

    public void setMembership(MemberShip membership) {
        this.membership = membership;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<MemberShip> getMemberShips() {
        return memberShips;
    }

    public MemberShip getCurrentMemberShip() {
        for (MemberShip m : memberShips) {
            if (m.getSeasonYear() == LocalDate.now().getYear()) {
                return m;
            }
        }
        return null;
    }

    public void addMemberShip(MemberShip memberShip) {
        if (memberShip == null) {
            throw new IllegalArgumentException();
        }

        for (MemberShip existing : memberShips) {
            if (existing.getSeasonYear() == memberShip.getSeasonYear()) {
                throw new IllegalArgumentException();
            }
        }
        memberShips.add(memberShip);
    }

    public void addDiscipline(Discipline discipline) {
        if(!disciplines.contains(discipline)) {
            disciplines.add(discipline);
        }
    }

    public boolean isJunior() {return membership.isJunior(this.birthday);}
    public boolean isSenior() {return membership.isSenior(this.birthday);}

    public int getAge() {return membership.calculateAge(this.birthday);}


    @Override
    public String toString() {
        return String.format ("""
                Medlemsnummer: %s
                Navn: %s
                Adresse: %s
                Telefonnummer: %s
                Email: %s
                Fødselsdato: %s
                """, memberId, name, address, phoneNumber,email, birthday);
    }


}
