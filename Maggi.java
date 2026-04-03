class Maggi {

    String ingredients[] = new String[12];
    int index;

    public boolean addIngredient(String ingredient) {
        boolean isIngredientAdded = false;

        if (index < ingredients.length) {
            if (ingredient != null && !ingredient.isEmpty()) {
                ingredients[index++] = ingredient;
                isIngredientAdded = true;
            } else {
                System.out.println(ingredient + " is invalid");
            }
        } else {
            System.out.println("Maggi is filled with ingredients");
        }

        return isIngredientAdded;
    }

    public void getIngredients() {
        System.out.println("The available ingredients are:");

        for (String ingredient : ingredients) {
            if (ingredient != null) {
                System.out.println(ingredient);
            }
        }
    }
}