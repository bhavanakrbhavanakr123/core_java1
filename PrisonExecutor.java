class PrisonExecutor {
    public static void main(String[] args) {

        Prison p = new Prison();
        p.prisonId = 1;
        p.location = "Central Jail";

        Criminal c = new Criminal();
        c.name = "Raju";
        c.crime = "Theft";

        p.criminal = c;
        p.getPrisonDetails();
    }
}