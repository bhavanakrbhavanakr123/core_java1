class HungamaExecutor {

    public static void main(String[] args) {

        Hungama ref = new Hungama();

        boolean added = ref.addShow("Shinchan");
        System.out.println(added);

        added = ref.addShow("Doraemon");
        System.out.println(added);

        added = ref.addShow("Pokemon");
        System.out.println(added);

        added = ref.addShow("Chhota Bheem");
        System.out.println(added);

        added = ref.addShow("Tom and Jerry");
        System.out.println(added);

        added = ref.addShow("Ben 10");
        System.out.println(added);

        added = ref.addShow("Power Rangers");
        System.out.println(added);

        added = ref.addShow("Ninja Hattori");
        System.out.println(added);

        added = ref.addShow("Oggy and the Cockroaches");
        System.out.println(added);

        added = ref.addShow("Mr. Bean Animated");
        System.out.println(added);

        added = ref.addShow("Dragon Ball Z");
        System.out.println(added);

        added = ref.addShow("Scooby Doo");
        System.out.println(added);

        added = ref.addShow("Motu Patlu");
        System.out.println(added);

        added = ref.addShow("Roll No 21");
        System.out.println(added);

        ref.getShows();
    }
}