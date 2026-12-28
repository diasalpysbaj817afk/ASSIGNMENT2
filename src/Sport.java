import java.util.Objects;

public class Sport {
    private String name;
    private int teamSize;

    public Sport(String name, int teamSize) {
        setName(name);
        setTeamSize(teamSize);
    }

    public Sport(String name) {
        this(name, 1);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Sport name cannot be empty");
        }
        this.name = name;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize <= 0) {
            throw new IllegalArgumentException("Team size must be positive");
        }
        this.teamSize = teamSize;
    }

    public boolean isTeamSport() {
        return teamSize > 1;
    }

    @Override
    public String toString() {
        return "Sport{name='" + name + "', teamSize=" + teamSize + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sport sport)) return false;
        return teamSize == sport.teamSize && Objects.equals(name, sport.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, teamSize);
    }
}