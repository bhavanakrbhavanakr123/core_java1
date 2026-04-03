class IndianTestTeam {

    String playerNames[] = new String[11];
    int index;

    public boolean addPlayer(String player) {
        boolean isPlayerAdded = false;

        if (index < playerNames.length) {
            if (player != null && !player.isEmpty()) {
                playerNames[index++] = player;
                isPlayerAdded = true;
            } else {
                System.out.println(player + " is invalid");
            }
        } else {
            System.out.println("IndianTestTeam is filled with players");
        }

        return isPlayerAdded;
    }

    public void getPlayers() {
        System.out.println("The available players are:");

        for (String player : playerNames) {
            if (player != null) {
                System.out.println(player);
            }
        }
    }
}