import java.util.Objects;

public class Coach extends Person {
    private Sport specialization;
    private int experienceYears;

    public Coach(String name, int age, Sport specialization, int experienceYears) {
        super(name, age);
        setSpecialization(specialization);
        setExperienceYears(experienceYears);
    }

    public Sport getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Sport specialization) {
        if (specialization == null) {
            throw new IllegalArgumentException("Specialization cannot be null");
        }
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experienceYears = experienceYears;
    }

    @Override
    public String getRole() {
        return "Coach";
    }

    @Override
    public String toString() {
        return "Coach{id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", sport=" + specialization.getName() +
                ", experience=" + experienceYears + " yrs}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coach coach)) return false;
        return getAge() == coach.getAge()
                && experienceYears == coach.experienceYears
                && Objects.equals(getName(), coach.getName())
                && Objects.equals(specialization, coach.specialization);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAge(), specialization, experienceYears);
    }
}