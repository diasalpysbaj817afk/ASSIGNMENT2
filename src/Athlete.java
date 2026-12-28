import java.util.Objects;

public class Athlete extends Person {
    private int rating;
    private Sport sport;

    public Athlete(String name, int age, int rating, Sport sport) {
        super(name, age);
        setRating(rating);
        setSport(sport);
    }

    public Athlete(String name, int age, Sport sport) {
        this(name, age, 50, sport);
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 0 || rating > 100) {
            throw new IllegalArgumentException("Rating must be between 0 and 100");
        }
        this.rating = rating;
    }

    public Sport getSport() {
        return sport;
    }

    public void setSport(Sport sport) {
        if (sport == null) {
            throw new IllegalArgumentException("Sport cannot be null");
        }
        this.sport = sport;
    }

    public void train(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Training points cannot be negative");
        }
        this.rating = Math.min(100, this.rating + points);
    }

    public boolean isBetterThan(Athlete other) {
        return other != null && this.rating > other.rating;
    }

    @Override
    public String getRole() {
        return "Athlete";
    }

    @Override
    public String toString() {
        return "Athlete{id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", rating=" + rating +
                ", sport=" + sport.getName() + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Athlete athlete)) return false;
        return getAge() == athlete.getAge()
                && rating == athlete.rating
                && Objects.equals(getName(), athlete.getName())
                && Objects.equals(sport, athlete.sport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAge(), rating, sport);
    }
}