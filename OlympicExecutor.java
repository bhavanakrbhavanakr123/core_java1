class OlympicExecutor {

public static void main(String[] args) {
Olympic ref = new Olympic();

        boolean added = ref.addSport("Athletics");
        System.out.println(added);

        added = ref.addSport("Swimming");
        System.out.println(added);

        added = ref.addSport("Gymnastics");
        System.out.println(added);

        added = ref.addSport("Boxing");
        System.out.println(added);

        added = ref.addSport("Wrestling");
        System.out.println(added);

        added = ref.addSport("Badminton");
        System.out.println(added);

        added = ref.addSport("Hockey");
        System.out.println(added);

        added = ref.addSport("Football");
        System.out.println(added);

        added = ref.addSport("Tennis");
        System.out.println(added);

        added = ref.addSport("Table Tennis");
        System.out.println(added);

        added = ref.addSport("Shooting");
        System.out.println(added);

        ref.getSports();
    }
}