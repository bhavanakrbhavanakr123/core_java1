class Speaker {

    static int maxVolume = 9;
    static int minVolume = 0;
    static int currentVolume = 5;

    static void increaseVolume(int increase) {

        if (increase > 0) {                    
            if (currentVolume + increase <= maxVolume) {   
                currentVolume = currentVolume + increase;
                System.out.println("Volume: " + currentVolume);
            }
        }
    }

    public static void main(String[] args) {
        increaseVolume(2);
    }
}