class ShowRoomExecutor {

    public static void main(String[] args) {

        ShowRoom ref = new ShowRoom();

        boolean added = ref.addManager("Manager 1");
        System.out.println(added);

        added = ref.addManager("Manager 2");
        System.out.println(added);

        added = ref.addManager("Manager 3");
        System.out.println(added);

        added = ref.addManager("Manager 4");
        System.out.println(added);

        added = ref.addManager("Manager 5");
        System.out.println(added);

        added = ref.addManager("Manager 6");
        System.out.println(added);

        added = ref.addManager("Manager 7");
        System.out.println(added);

        added = ref.addManager("Manager 8");
        System.out.println(added);

        ref.getManagers();
    }
}