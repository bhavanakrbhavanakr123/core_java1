class SpeakerExecutor {

    public static void main(String[] args) {

        Speaker.increaseVolume(2);   
        System.out.println("Current Volume: " + Speaker.currentVolume);

    }
}