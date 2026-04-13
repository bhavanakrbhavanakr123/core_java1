class IceCreamExecutorOne {
    public static void main(String[] args) {

        IceCream i = new IceCream();
        i.id = 1;
        i.brand = "Amul";

        Flavour f = new Flavour();
        f.name = "Vanil";
        f.price = 40;

        i.createFlavour(f);
        i.getIceCreamDetails();
    }
}