class Movie {

    String casts[] = new String[9];
    int index;

    public boolean addCast(String cast) {
        boolean isCastAdded = false;

        if (index < casts.length) {
            if (cast != null && !cast.isEmpty()) {
                casts[index++] = cast;
                isCastAdded = true;
            } else {
                System.out.println(cast + " is invalid");
            }
        } else {
            System.out.println("Movie is filled with casts");
        }

        return isCastAdded;
    }

    public void getCasts() {
        System.out.println("The movie casts are:");
         for (String cast : casts) {
             System.out.println(cast);
            }
        }
    }
