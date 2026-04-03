class PetShopExecutor {

    public static void main(String[] args) {

        PetShop ref = new PetShop();

        boolean added = ref.addAccessory("Dog Collar");
        System.out.println(added);

        added = ref.addAccessory("Cat Toy");
        System.out.println(added);

        added = ref.addAccessory("Pet Bed");
        System.out.println(added);

        added = ref.addAccessory("Leash");
        System.out.println(added);

        added = ref.addAccessory("Food Bowl");
        System.out.println(added);

        added = ref.addAccessory("Water Dispenser");
        System.out.println(added);

        added = ref.addAccessory("Pet Shampoo");
        System.out.println(added);

        added = ref.addAccessory("Grooming Brush");
        System.out.println(added);

        added = ref.addAccessory("Bird Cage");
        System.out.println(added);

        added = ref.addAccessory("Fish Tank");
        System.out.println(added);

        added = ref.addAccessory("Chew Toy");
        System.out.println(added);

        added = ref.addAccessory("Pet Jacket");
        System.out.println(added);

        added = ref.addAccessory("Litter Box");
        System.out.println(added);

        added = ref.addAccessory("Pet Carrier");
        System.out.println(added);

        added = ref.addAccessory("Nail Clipper");
        System.out.println(added);

        added = ref.addAccessory("Training Pads");
        System.out.println(added);

        ref.getAccessories();
    }
}