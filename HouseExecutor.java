class HouseExecutor {

    public static void main(String[] args) {

        House ref = new House();

        boolean added = ref.addIndoorGame("Chess");
        System.out.println(added);

        added = ref.addIndoorGame("Carrom");
        System.out.println(added);

        added = ref.addIndoorGame("Ludo");
        System.out.println(added);

        added = ref.addIndoorGame("Table Tennis");
        System.out.println(added);

        added = ref.addIndoorGame("Cards");
        System.out.println(added);

        added = ref.addIndoorGame("Snake and Ladder");
        System.out.println(added);

        ref.getIndoorGames();
    }
}