class UberEats {
    static double price;

    public static double search(String itemName){

        //itemName = itemName.intern();

        if(itemName == "FalafelWrap"){ 
		price = 120; 
		return price;
		}
       else if(itemName == "HummusPlate")
		{ price = 150; 
	     return price; 
	    }
        else if(itemName == "Shawarma"){
			price = 180;
			return price; 
			}
         else if(itemName == "GreekSalad")
		{ price = 130; 
	   return price; 
	   }
       else if(itemName == "CaesarSalad"){ price = 140; return price; }
        else if(itemName == "GrilledFish"){ price = 250; return price; }
        else if(itemName == "BBQChickenWings"){ price = 220; return price; }
        else if(itemName == "CheeseLasagna"){ price = 200; return price; }
        else if(itemName == "ChickenLasagna"){ price = 240; return price; }
        else if(itemName == "SpaghettiPasta"){ price = 180; return price; }
        else if(itemName == "WhiteSaucePasta"){ price = 190; return price; }
        else if(itemName == "RedSaucePasta"){ price = 170; return price; }
        else if(itemName == "GarlicBread"){ price = 90; return price; }
        else if(itemName == "StuffedGarlicBread"){ price = 120; return price; }
        else if(itemName == "CheeseBalls"){ price = 110; return price; }
        else if(itemName == "OnionRings"){ price = 100; return price; }
        else if(itemName == "FrenchFries"){ price = 80; return price; }
        else if(itemName == "PeriPeriFries"){ price = 100; return price; }
        else if(itemName == "LoadedFries"){ price = 140; return price; }
        else if(itemName == "HotDog"){ price = 130; return price; }
        else if(itemName == "ChickenHotDog"){ price = 150; return price; }
        else if(itemName == "Tacos"){ price = 160; return price; }
        else if(itemName == "ChickenTacos"){ price = 180; return price; }
        else if(itemName == "Nachos"){ price = 140; return price; }
        else if(itemName == "CheeseNachos"){ price = 160; return price; }
        else if(itemName == "BrownRiceBowl"){ price = 150; return price; }
        else if(itemName == "QuinoaSalad"){ price = 170; return price; }
        else if(itemName == "AvocadoToast"){ price = 130; return price; }
        else if(itemName == "Pancakes"){ price = 120; return price; }
        else if(itemName == "Waffles"){ price = 140; return price; }

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "FalafelWrap"){ return 120 * quantity; }
        else if(itemName == "HummusPlate"){ return 150 * quantity; }
        else if(itemName == "Shawarma"){ return 180 * quantity; }
        else if(itemName == "GreekSalad"){ return 130 * quantity; }
        else if(itemName == "CaesarSalad"){ return 140 * quantity; }
        else if(itemName == "GrilledFish"){ return 250 * quantity; }
        else if(itemName == "BBQChickenWings"){ return 220 * quantity; }
        else if(itemName == "CheeseLasagna"){ return 200 * quantity; }
        else if(itemName == "ChickenLasagna"){ return 240 * quantity; }
        else if(itemName == "SpaghettiPasta"){ return 180 * quantity; }
        else if(itemName == "WhiteSaucePasta"){ return 190 * quantity; }
        else if(itemName == "RedSaucePasta"){ return 170 * quantity; }
        else if(itemName == "GarlicBread"){ return 90 * quantity; }
        else if(itemName == "StuffedGarlicBread"){ return 120 * quantity; }
        else if(itemName == "CheeseBalls"){ return 110 * quantity; }
        else if(itemName == "OnionRings"){ return 100 * quantity; }
        else if(itemName == "FrenchFries"){ return 80 * quantity; }
        else if(itemName == "PeriPeriFries"){ return 100 * quantity; }
        else if(itemName == "LoadedFries"){ return 140 * quantity; }
        else if(itemName == "HotDog"){ return 130 * quantity; }
        else if(itemName == "ChickenHotDog"){ return 150 * quantity; }
        else if(itemName == "Tacos"){ return 160 * quantity; }
        else if(itemName == "ChickenTacos"){ return 180 * quantity; }
        else if(itemName == "Nachos"){ return 140 * quantity; }
        else if(itemName == "CheeseNachos"){ return 160 * quantity; }
        else if(itemName == "BrownRiceBowl"){ return 150 * quantity; }
        else if(itemName == "QuinoaSalad"){ return 170 * quantity; }
        else if(itemName == "AvocadoToast"){ return 130 * quantity; }
        else if(itemName == "Pancakes"){ return 120 * quantity; }
        else if(itemName == "Waffles"){ return 140 * quantity; }

        return price;
    }
}