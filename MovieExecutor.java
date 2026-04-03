class MovieExecutor{

    public static void main(String[] args) {

        Movie ref = new Movie();

        boolean added = ref.addCast("Actor 1");
        System.out.println(added);

        added = ref.addCast("Actor 2");
        System.out.println(added);

        added = ref.addCast("Actor 3");
        System.out.println(added);

        added = ref.addCast("Actor 4");
        System.out.println(added);

        added = ref.addCast("Actor 5");
        System.out.println(added);

        added = ref.addCast("Actor 6");
        System.out.println(added);

        added = ref.addCast("Actor 7");
        System.out.println(added);

        added = ref.addCast("Actor 8");
        System.out.println(added);

        added = ref.addCast("Actor 9");
        System.out.println(added);

        ref.getCasts();
    }
}