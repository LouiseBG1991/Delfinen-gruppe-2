import java.util.ArrayList;
import java.util.List;

// Håndterer fordelingen af medlemmer på hold
public class Team {

    private List<Member> juniors;
    private List<Member> seniors;

    public Team() {
        this.juniors = new ArrayList<>();
        this.seniors = new ArrayList<>();
    }

    public List<Member> getJuniors() {
        return juniors;
    }

    public List<Member> getSeniors() {
        return seniors;
    }

    public boolean isOnTeam(Member member) {
        return juniors.contains(member) || seniors.contains(member);
    }

    public void removeMemberFromTeam(Member member) {
        juniors.remove(member);
        seniors.remove(member);
    }

    public void addMemberToTeam(Member member) {
        MemberShip memberShip = member.getCurrentMemberShip();

        if (memberShip == null || !memberShip.isActive() || memberShip.getSwimmerType() != SwimmerType.COMPETITIVE) {
            return;
        }
        if (isOnTeam(member)) {
            return; // no duplicates
        }
        if (member.isJunior()) {
            juniors.add(member);
        } else {
            seniors.add(member);
        }
    }

    public String toString() {
        return String.format("""
                Juniorteam: %s
                Seniorteam: %s
                """, juniors, seniors);
    }
}
