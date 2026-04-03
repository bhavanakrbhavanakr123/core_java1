class House {

    String indoorGames[] = new String[6];
    int index;

    public boolean addIndoorGame(String game) {
        boolean isGameAdded = false;

        if (index < indoorGames.length) {
            if (game != null && !game.isEmpty()) {
                indoorGames[index++] = game;
                isGameAdded = true;
            } else {
                System.out.println(game + " is invalid");
            }
        } else {
            System.out.println("House is filled with indoor games");
        }

        return isGameAdded;
    }

    public void getIndoorGames() {
        System.out.println("The available indoor games are:");

        for (String game : indoorGames) {
            if (game != null) {
                System.out.println(game);
            }
        }
    }
}