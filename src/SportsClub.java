import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SportsClub {
    private String name;
    private String city;
    private final List<Person> members;

    public SportsClub(String name, String city) {
        setName(name);
        setCity(city);
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Club name cannot be empty");
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
        this.city = city;
    }

    public void addMember(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        members.add(person);
    }

    public Person findMemberByName(String targetName) {
        for (Person p : members) {
            if (p.getName().equalsIgnoreCase(targetName)) {
                return p;
            }
        }
        return null;
    }

    public List<Athlete> getAllAthletes() {
        List<Athlete> athletes = new ArrayList<>();
        for (Person p : members) {
            if (p instanceof Athlete athlete) {
                athletes.add(athlete);
            }
        }
        return athletes;
    }

    public List<Athlete> filterAthletesBySport(Sport sport) {
        List<Athlete> result = new ArrayList<>();
        for (Athlete a : getAllAthletes()) {
            if (a.getSport().equals(sport)) {
                result.add(a);
            }
        }
        return result;
    }

    public List<Athlete> filterAthletesByMinRating(int minRating) {
        List<Athlete> result = new ArrayList<>();
        for (Athlete a : getAllAthletes()) {
            if (a.getRating() >= minRating) {
                result.add(a);
            }
        }
        return result;
    }

    public List<Athlete> sortAthletesByRatingDesc() {
        List<Athlete> sorted = new ArrayList<>(getAllAthletes());
        sorted.sort(Comparator.comparingInt(Athlete::getRating).reversed());
        return sorted;
    }

    public List<Person> sortMembersByName() {
        List<Person> sorted = new ArrayList<>(members);
        sorted.sort(Comparator.comparing(Person::getName));
        return sorted;
    }

    public double getAverageRating() {
        List<Athlete> athletes = getAllAthletes();
        if (athletes.isEmpty()) return 0.0;
        int sum = 0;
        for (Athlete a : athletes) {
            sum += a.getRating();
        }
        return (double) sum / athletes.size();
    }

    public void printAllMembers() {
        for (Person p : members) {

            System.out.println("  [" + p.getRole() + "] " + p);
        }
    }

    @Override
    public String toString() {
        return "SportsClub{name='" + name + "', city='" + city + "', membersCount=" + members.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SportsClub that)) return false;
        return Objects.equals(name, that.name) && Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city);
    }
}