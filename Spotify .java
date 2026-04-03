class Spotify {

    String artistNames[] = new String[10];
    int index;

    public boolean addArtist(String artist) {
        boolean isArtistAdded = false;

        if (index < artistNames.length) {
            if (artist != null && !artist.isEmpty()) {
                artistNames[index++] = artist;
                isArtistAdded = true;
            } else {
                System.out.println(artist + " is invalid");
            }
        } else {
            System.out.println("Spotify is filled with artists");
        }

        return isArtistAdded;
    }

    public void getArtists() {
        System.out.println("The available artists are:");

        for (String artist : artistNames) {
            if (artist != null) {
                System.out.println(artist);
            }
        }
    }
}