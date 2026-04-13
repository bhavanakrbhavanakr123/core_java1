class PoliticianExecutor {
    public static void main(String[] args) {
        Politician p = new Politician();
        p.id = 1;
        p.name = "Leader";

        Voter v = new Voter();
        v.voterName = "Manu";
        v.age = 36;

        p.voter = v;
        p.getPoliticianDetails();
    }
}