public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 11);
        Sport tennis = new Sport("Tennis");

        Athlete a1 = new Athlete("Aigerim", 20, 78, tennis);
        Athlete a2 = new Athlete("Timur", 22, 85, football);
        Athlete a3 = new Athlete("Dana", 19, tennis); // рейтинг 50 по умолчанию
        Coach c1 = new Coach("Arman", 35, football, 10);

        SportsClub club = new SportsClub("Astana Sports Club", "Astana");
        club.addMember(a1);
        club.addMember(a2);
        club.addMember(a3);
        club.addMember(c1);

        System.out.println("=== 1. Polymorphism & Data Pool ===");
        System.out.println(club);
        club.printAllMembers();

        System.out.println("\n=== 2. Searching ===");
        System.out.println("Search 'Timur': " + club.findMemberByName("Timur"));
        System.out.println("Search 'Unknown': " + club.findMemberByName("Unknown"));

        System.out.println("\n=== 3. Filtering ===");
        System.out.println("Tennis athletes: " + club.filterAthletesBySport(tennis));
        System.out.println("Rating >= 75: " + club.filterAthletesByMinRating(75));

        System.out.println("\n=== 4. Sorting ===");
        System.out.println("Athletes sorted by rating (desc): " + club.sortAthletesByRatingDesc());
        System.out.println("All members sorted by name: " + club.sortMembersByName());

        System.out.println("\n=== 5. equals() & hashCode() ===");
        Athlete a1Copy = new Athlete("Aigerim", 20, 78, new Sport("Tennis"));
        System.out.println("a1 == a1Copy (references): " + (a1 == a1Copy));
        System.out.println("a1.equals(a1Copy) (content): " + a1.equals(a1Copy));
        System.out.println("Same hashCode: " + (a1.hashCode() == a1Copy.hashCode()));
    }
}