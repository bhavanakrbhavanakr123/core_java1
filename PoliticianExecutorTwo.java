class PoliticianExecutorTwo {
    public static void main(String[] args) {
        Voter v = new Voter();
        Politician p = new Politician(1, "Leader", v);

        v.voterName = "Manu";
        v.age = 36;

        p.createVoter(v);
        p.getPoliticianDetails();
    }
}