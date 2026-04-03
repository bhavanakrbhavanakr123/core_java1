class AmazonExecutor {

    public static void main(String[] args) {

        Amazon ref = new Amazon();

        boolean added = ref.addCategory("Electronics");
        System.out.println(added);

        added = ref.addCategory("Clothing");
        System.out.println(added);

        added = ref.addCategory("Home & Kitchen");
        System.out.println(added);

        added = ref.addCategory("Books");
        System.out.println(added);

        added = ref.addCategory("Beauty");
        System.out.println(added);

        added = ref.addCategory("Toys");
        System.out.println(added);

        added = ref.addCategory("Sports");
        System.out.println(added);

        added = ref.addCategory("Grocery");
        System.out.println(added);

        added = ref.addCategory("Automotive");
        System.out.println(added);

        added = ref.addCategory("Furniture");
        System.out.println(added);

        added = ref.addCategory("Jewellery");
        System.out.println(added);

        added = ref.addCategory("Footwear");
        System.out.println(added);

        added = ref.addCategory("Watches");
        System.out.println(added);

        added = ref.addCategory("Mobile Accessories");
        System.out.println(added);

        added = ref.addCategory("Laptops");
        System.out.println(added);

        added = ref.addCategory("Gaming");
        System.out.println(added);

        added = ref.addCategory("Pet Supplies");
        System.out.println(added);

        added = ref.addCategory("Office Products");
        System.out.println(added);

        added = ref.addCategory("Health");
        System.out.println(added);

        added = ref.addCategory("Baby Products");
        System.out.println(added);

        added = ref.addCategory("Music");
        System.out.println(added);

        ref.getCategories();
    }
}