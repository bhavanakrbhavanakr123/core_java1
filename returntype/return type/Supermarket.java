class Supermarket { 

public static String[] searchBrandByProduct(String productName) { 

if (productName.equals("biscuit")) {
    String[] brands = {
        "Britannia","Parle","Sunfeast","Oreo","Good Day","Marie Gold","Hide & Seek",
        "Bourbon","Monaco","Krackjack","Little Hearts","Milk Bikis","Tiger",
        "Treat Croissant","Dark Fantasy","Jim Jam","NutriChoice","50-50",
        "Top","Digestive","Cream Wafers","Milk Cookies","Butter Cookies",
        "Chocolate Chip","Cashew Delight","Coconut Crunch","Honey Oats",
        "Rusk","Osmania","Salted Crackers","Nice Time","Treat",
        "Milk Shortcake","Vanilla Cream","Strawberry Cream","Orange Cream","Almond Cookies"
    };
    return brands;
}

if (productName.equals("shampoo")) {
    String[] brands = {
        "Dove","Pantene","Clinic Plus","Head & Shoulders","Sunsilk","Tresemme",
        "L'Oreal","Garnier","Himalaya","Meera","Indulekha","Biotique",
        "Patanjali","WOW","Mamaearth","Khadi","Rejoice","Vatika",
        "Johnson's Baby","Herbal Essences","Matrix","Wella","Schwarzkopf",
        "Kerastase","Nyle","Fiama","Enchanteur","Loreal Paris",
        "Clinic All Clear","Chik","Park Avenue","Axe","Dettol",
        "Sebamed","Santoor","Lux","Godrej Expert"
    };
    return brands;
}

if (productName.equals("soap")) {
    String[] brands = {
        "Lux","Pears","Dettol","Lifebuoy","Dove","Santoor","Cinthol",
        "Hamam","Medimix","Mysore Sandal","Patanjali","Godrej No.1",
        "Fiama","Liril","Rexona","Vivel","Johnson's Baby",
        "Sebamed","Khadi","Himalaya","Biotique","Chandrika",
        "Neem Soap","Aloe Vera Soap","Rose Soap","Charcoal Soap",
        "Turmeric Soap","Saffron Soap","Herbal Soap","Ayur Soap",
        "Nivea","Palmolive","Irish Spring","Yardley",
        "Ponds","Colgate","Savlon"
    };
    return brands;
}

if (productName.equals("toothpaste")) {
    String[] brands = {
        "Colgate","Pepsodent","Closeup","Sensodyne","Dabur Red",
        "Meswak","Patanjali","Oral-B","Vicco","Babool",
        "Promise","Anchor","Himalaya","Biotique","Dant Kanti",
        "Glister","Cibaca","Forhans","Aquafresh","Parodontax",
        "Neem Paste","Charcoal Paste","Salt Paste","Gel Paste",
        "Mint Fresh","Clove Paste","Herbal Paste","Kids Paste",
        "Whitening Paste","Complete Care","Total","Active Salt",
        "Fresh Gel","Sparkle White","Healthy White","Strong Teeth","Ayurvedic Paste"
    };
    return brands;
}

if (productName.equals("toothbrush")) {
    String[] brands = {
        "Oral-B","Colgate","Pepsodent","Sensodyne","Closeup",
        "Anchor","Promise","Aquawhite","Classic","Soft Care",
        "Hard Bristle","Medium Bristle","Kids Brush","Charcoal Brush",
        "Electric Brush","Battery Brush","Flexi Brush","Ultra Clean",
        "Deep Clean","Zigzag","Whitening Brush","Advanced Care",
        "Sensitive Brush","Slim Soft","Complete Care","Fresh Clean",
        "Sparkle","Active Clean","Pro Health","Triple Action",
        "Dual Clean","Total Care","Super Grip","Eco Brush",
        "Herbal Brush","Neem Brush","Soft Touch"
    };
    return brands;
}

if (productName.equals("cooking oil")) {
    String[] brands = {
        "Fortune","Saffola","Gemini","Dhara","Freedom",
        "Gold Winner","Sunpure","Nature Fresh","Emami",
        "Patanjali","Figaro","Oleev","Del Monte","Engine",
        "VVD","24 Mantra","Healthy Life","Annapurna",
        "Aadhar","Sundrop","Ruchi Gold","Nutrela",
        "Coco Oil","Groundnut Oil","Mustard Oil",
        "Sunflower Oil","Soybean Oil","Rice Bran Oil",
        "Palm Oil","Olive Oil","Sesame Oil",
        "Coconut Oil","Refined Oil","Pure Oil",
        "Lite Oil","Heart Care","Premium Oil"
    };
    return brands;
}

if (productName.equals("rice")) {
    String[] brands = {
        "India Gate","Daawat","Kohinoor","Fortune","Aashirvaad",
        "24 Mantra","Organic Tattva","Sri Lalitha","BB Royal",
        "Sona Masoori","Basmati","Kolam","Ponni",
        "Brown Rice","White Rice","Raw Rice",
        "Boiled Rice","Premium Rice","Super Rice",
        "Classic Rice","Royal Rice","Golden Rice",
        "Healthy Rice","Fresh Rice","Daily Rice",
        "Chef Choice","Elite Rice","Annapurna Rice",
        "Shakti Rice","Natural Rice","Village Rice",
        "Pure Rice","Diamond Rice","Heritage Rice",
        "Supreme Rice","Green Rice","Silver Rice"
    };
    return brands;
}

if (productName.equals("tea")) {
    String[] brands = {
        "Tata Tea","Red Label","Brooke Bond","3 Roses","Wagh Bakri",
        "Society Tea","Taj Mahal","Tetley","Lipton",
        "Girnar","Organic India","AVT","Narasu's",
        "Tata Gold","Premium Tea","Classic Tea",
        "Strong Tea","Masala Tea","Green Tea",
        "Black Tea","Herbal Tea","Lemon Tea",
        "Ginger Tea","Elaichi Tea","Tulsi Tea",
        "Honey Tea","Spice Tea","Royal Tea",
        "Gold Tea","Special Tea","Family Tea",
        "Natural Tea","Fresh Tea","Daily Tea",
        "Elite Tea","Supreme Tea","Healthy Tea"
    };
    return brands;
}

if (productName.equals("coffee")) {
    String[] brands = {
        "Nescafe","Bru","Tata Coffee","Continental",
        "Davidoff","Lavazza","Rage","Sleepy Owl",
        "Country Bean","Bevzilla","Blue Tokai",
        "Araku","Leo Coffee","Cothas",
        "Fresh Brew","Classic Coffee","Strong Coffee",
        "Filter Coffee","Instant Coffee","Black Coffee",
        "Cold Coffee","Premium Coffee","Gold Coffee",
        "Rich Coffee","Dark Roast","Medium Roast",
        "Light Roast","Herbal Coffee","Organic Coffee",
        "Pure Coffee","Natural Coffee","Daily Coffee",
        "Family Coffee","Elite Coffee","Royal Coffee",
        "Supreme Coffee","Special Coffee"
    };
    return brands;
}

if (productName.equals("milk")) {
    String[] brands = {
        "Amul","Nandini","Mother Dairy","Arokya","Heritage",
        "Dodla","Vijaya","Milky Mist","Nestle",
        "Britannia Milk","Jersey","Cavin's",
        "Full Cream","Toned Milk","Double Toned",
        "Skimmed Milk","Organic Milk","Fresh Milk",
        "Premium Milk","Natural Milk","Daily Milk",
        "Family Milk","Healthy Milk","Pure Milk",
        "Gold Milk","Classic Milk","Super Milk",
        "Elite Milk","Special Milk","Village Milk",
        "Farm Milk","Cow Milk","Buffalo Milk",
        "Standard Milk","Green Milk","White Milk","Rich Milk"
    };
    return brands;
}
if (productName.equals("facewash")) {
    String[] brands = {
        "Himalaya","Garnier","Ponds","Clean & Clear","Mamaearth","WOW","Biotique",
        "Patanjali","Lotus","Lakme","Neutrogena","Nivea","Olay","VLCC",
        "Khadi","Aroma Magic","Plum","Minimalist","Good Vibes","Simple",
        "Cetaphil","Sebamed","Dot & Key","The Moms Co","Forest Essentials",
        "Lacto Calamine","Joy","Roop Mantra","Everyuth","Fair & Lovely",
        "Glow & Lovely","UrbanBotanics","mCaffeine","Beardo","Ustraa",
        "Man Matters","The Derma Co"
    };
    return brands;
}

if (productName.equals("hair oil")) {
    String[] brands = {
        "Parachute","Dabur Amla","Indulekha","Navratna","Bajaj Almond",
        "Himalaya","Patanjali","WOW","Mamaearth","Khadi","Biotique",
        "Meera","Kesh King","Vatika","Emami","Nihar","Garnier",
        "Loreal","Coconut Oil","Almond Oil","Olive Oil","Castor Oil",
        "Onion Oil","Neem Oil","Herbal Oil","Amla Oil","Jasmine Oil",
        "Bhringraj Oil","Ayur Oil","Clinic Oil","Sesa","Anveya",
        "UrbanBotanics","Soulflower","WishCare","Arata","StBotanica"
    };
    return brands;
}

if (productName.equals("deodorant")) {
    String[] brands = {
        "Axe","Fogg","Wild Stone","Denver","Nivea","Engage","Park Avenue",
        "Adidas","Nike","Yardley","Set Wet","Layer'r","Brut","Old Spice",
        "Spinz","Envy","Beardo","Ustraa","Man Company","Bella Vita",
        "Rexona","Secret","Dove","Cinthol","Fiama","Jovan",
        "Jaguar","Police","Gucci","Calvin Klein","Versace",
        "Chanel","Dior","Armaf","Ajmal","Titan Skinn","Bombay Shaving"
    };
    return brands;
}

if (productName.equals("detergent")) {
    String[] brands = {
        "Surf Excel","Ariel","Tide","Rin","Wheel","Ghadi","Nirma",
        "Henko","Fena","Mr White","Ujala","Ezee","Vanish","Comfort",
        "Godrej Ezee","Sunlight","Classic","Premium Wash","Power Wash",
        "Quick Wash","Active Clean","Bright Wash","Ultra Wash","Smart Wash",
        "Eco Wash","Family Pack","Fresh Wash","Super Clean","Deep Clean",
        "Color Care","White Care","Strong Wash","Fast Wash","Daily Wash",
        "Pro Wash","Max Wash","Sparkle Wash"
    };
    return brands;
}

if (productName.equals("chocolate")) {
    String[] brands = {
        "Dairy Milk","KitKat","Five Star","Perk","Munch","Bar One",
        "Snickers","Mars","Bounty","Toblerone","Ferrero Rocher",
        "Milkybar","Galaxy","Temptations","Silk","Fuse","Lindt",
        "Amul Chocolate","Hershey's","Kinder Joy","Nestle Classic",
        "Dark Chocolate","White Chocolate","Fruit & Nut","Crackle",
        "Almond Bar","Hazelnut Bar","Caramel Bar","Crispello",
        "Choco Pie","LuvIt","Campco","Fabelle","Bournville",
        "Rich Cocoa","Premium Bar","Elite Chocolate"
    };
    return brands;
}

if (productName.equals("chips")) {
    String[] brands = {
        "Lays","Kurkure","Uncle Chips","Bingo","Haldiram's","Pringles",
        "Doritos","Too Yumm","Balaji","Yellow Diamond","TagZ",
        "Crax","Garden","Popchips","Fun Flips","Ruffles","Oyes",
        "Potato Chips","Banana Chips","Tortilla Chips","Nachos",
        "Cheese Balls","Salted Chips","Masala Chips","Cream & Onion",
        "Tomato Twist","Magic Masala","Chilli Chatka","Classic Salted",
        "Spicy Treat","Crunchy","Crispy","Premium Chips",
        "Healthy Chips","Baked Chips","Corn Chips","Snackers"
    };
    return brands;
}

if (productName.equals("ice cream")) {
    String[] brands = {
        "Amul","Kwality Wall's","Vadilal","Mother Dairy","Havmor",
        "Arun","Cream Bell","Naturals","Baskin Robbins","London Dairy",
        "Gelato","Cornetto","Magnum","Feast","Choco Bar",
        "Butterscotch","Vanilla","Strawberry","Chocolate",
        "Mango","Kulfi","Cassata","Cone","Cup",
        "Family Pack","Premium Scoop","Classic Cream",
        "Royal Ice","Fresh Cream","Healthy Ice",
        "Fruit Ice","Nutty Delight","Caramel Swirl",
        "Choco Chips","Elite Cream","Supreme Ice","Golden Scoop"
    };
    return brands;
}

if (productName.equals("biscuits2")) {
    String[] brands = {
        "Britannia","Parle","Sunfeast","Oreo","Good Day","Marie Gold",
        "Hide & Seek","Bourbon","Monaco","Krackjack","Little Hearts",
        "Milk Bikis","Tiger","Dark Fantasy","Jim Jam","NutriChoice",
        "50-50","Top","Digestive","Cream Wafers","Butter Cookies",
        "Cashew Delight","Coconut Crunch","Honey Oats","Rusk",
        "Salted Crackers","Nice Time","Treat","Milk Shortcake",
        "Vanilla Cream","Strawberry Cream","Orange Cream",
        "Almond Cookies","Classic Biscuit","Royal Biscuit",
        "Premium Biscuit","Daily Biscuit"
    };
    return brands;
}
if (productName.equals("soft drink")) {
    String[] brands = {
        "Coca Cola","Pepsi","Sprite","Fanta","Thumbs Up","7Up",
        "Mirinda","Mountain Dew","Limca","Maaza","Slice","Appy Fizz",
        "Frooti","Real Fruit Power","B Natural","Paper Boat",
        "Minute Maid","Tropicana","Red Bull","Monster",
        "Sting","Gatorade","Powerade","Bisleri Soda",
        "Kinley Soda","Schweppes","Canada Dry",
        "Diet Coke","Pepsi Black","Sprite Zero",
        "Orange Soda","Lemon Soda","Cola Zero",
        "Energy Cola","Classic Cola","Premium Soda","Fresh Drink"
    };
    return brands;
}

if (productName.equals("water bottle")) {
    String[] brands = {
        "Bisleri","Kinley","Aquafina","Bailley","Himalayan",
        "Rail Neer","Tata Copper+","Vedica","Oxyrich","Qua",
        "Clear","Fresh Water","Pure Drop","Crystal",
        "Blue Wave","Aqua Blue","Safe Water","Healthy Sip",
        "Cool Water","Natural Spring","Premium Water",
        "Mineral Water","Sparkling Water","Still Water",
        "Classic Water","Elite Water","Royal Water",
        "Family Pack","Daily Water","Smart Water",
        "Hydro Plus","Green Water","Silver Drop",
        "Gold Water","Village Water","Urban Water","Pro Water"
    };
    return brands;
}

if (productName.equals("mobile")) {
    String[] brands = {
        "Samsung","Apple","OnePlus","Vivo","Oppo","Realme",
        "Xiaomi","Redmi","Poco","Motorola","Nokia",
        "Google Pixel","iQOO","Lava","Micromax",
        "Asus","Sony","HTC","Lenovo","Honor",
        "Infinix","Tecno","Nothing","BlackBerry",
        "Huawei","LG","Panasonic","Alcatel",
        "ZTE","Coolpad","Karbonn","Gionee",
        "Spice","Celkon","Itel","Meizu","Sharp"
    };
    return brands;
}

if (productName.equals("laptop")) {
    String[] brands = {
        "HP","Dell","Lenovo","Asus","Acer","Apple",
        "MSI","Samsung","LG","Microsoft","Razer",
        "Alienware","Toshiba","Fujitsu","Sony",
        "Panasonic","Huawei","Honor","Avita","Chuwi",
        "Xiaomi","Realme","Infinix","iBall",
        "Micromax","Zebronics","Dynabook","Gateway",
        "HCL","Wipro","Compaq","Vaio",
        "Surface","Predator","ROG","ThinkPad","MacBook"
    };
    return brands;
}

if (productName.equals("tv")) {
    String[] brands = {
        "Samsung","LG","Sony","Panasonic","Mi","OnePlus",
        "TCL","Realme","Vu","Philips","Onida",
        "Haier","Kodak","Thomson","Nokia",
        "Motorola","Sansui","BPL","Videocon","Hisense",
        "Sharp","Toshiba","Skyworth","Blaupunkt",
        "iFFALCON","Weston","Sanyo","CloudWalker",
        "Kevin","Intex","Micromax","Lloyd",
        "Acer","Hyundai","JVC","Croma","Amazon Basics"
    };
    return brands;
}

if (productName.equals("refrigerator")) {
    String[] brands = {
        "LG","Samsung","Whirlpool","Godrej","Haier",
        "Panasonic","Bosch","Siemens","Hitachi","Voltas",
        "Lloyd","Kelvinator","Electrolux","Midea",
        "Sharp","Toshiba","Daewoo","Onida",
        "Videocon","Croma","Hisense","BPL",
        "IFB","Acer","Hyundai","Intex",
        "Micromax","Amazon Basics","Weston",
        "Blue Star","General Electric","Arctic",
        "CoolPro","FrostFree","Double Door",
        "Single Door","Premium Chill"
    };
    return brands;
}

if (productName.equals("washing machine")) {
    String[] brands = {
        "LG","Samsung","Whirlpool","Bosch","IFB",
        "Godrej","Panasonic","Haier","Voltas Beko",
        "Lloyd","Onida","Siemens","Midea",
        "Electrolux","Sharp","Toshiba","BPL",
        "Videocon","Croma","Hisense","Intex",
        "Micromax","Amazon Basics","Kelvinator",
        "Blue Star","General Electric","Hyundai",
        "Top Load","Front Load","Semi Automatic",
        "Fully Automatic","Smart Wash","Quick Wash",
        "Eco Wash","Pro Wash","Turbo Wash","Fresh Clean"
    };
    return brands;
}

if (productName.equals("fan")) {
    String[] brands = {
        "Usha","Orient","Crompton","Havells","Bajaj",
        "Khaitan","Luminous","V-Guard","Anchor",
        "Panasonic","Atomberg","Polycab","RR Kabel",
        "Surya","Syska","Eveready","Inalsa",
        "Butterfly","Singer","Prestige",
        "Ceiling Fan","Table Fan","Wall Fan",
        "Exhaust Fan","Tower Fan","Smart Fan",
        "Energy Saver","High Speed","Silent Fan",
        "Premium Fan","Classic Fan","Royal Fan",
        "Elite Fan","Cool Breeze","Air Flow",
        "Turbo Fan","Fresh Air"
    };
    return brands;
}

if (productName.equals("pen")) {
    String[] brands = {
        "Reynolds","Cello","Parker","Pilot","Linc",
        "Flair","Classmate","Camlin","Faber-Castell",
        "Luxor","Pentonic","Montex","Hauser",
        "Add Gel","Trimax","Octane","Butterflow",
        "Goldex","Pierre Cardin","Uni Ball",
        "Gel Pen","Ball Pen","Ink Pen",
        "Fountain Pen","Roller Pen","Fine Tip",
        "Blue Pen","Black Pen","Red Pen",
        "Green Pen","Premium Pen","Classic Pen",
        "Royal Pen","Elite Pen","Daily Pen","Smooth Pen","Smart Pen"
    };
    return brands;
}

if (productName.equals("notebook")) {
    String[] brands = {
        "Classmate","Navneet","Camlin","Luxor",
        "Paperkraft","Solo","Sundaram","Oddy",
        "JK Paper","ITC","Nightingale","Scholar",
        "Mead","Five Star","Kokuyo","Unigo",
        "Linc","Cello","Reynolds",
        "Spiral Book","Hard Cover","Soft Cover",
        "Long Book","Short Book","Drawing Book",
        "Graph Book","Plain Book","Ruled Book",
        "Unruled Book","Premium Book","Classic Book",
        "Royal Book","Elite Book","Daily Book",
        "Smart Book","School Book","College Book"
    };
    return brands;
}

if (productName.equals("bag")) {
    String[] brands = {
        "Skybags","American Tourister","VIP","Wildcraft",
        "Safari","Puma","Adidas","Nike",
        "Reebok","Fastrack","Gear","Tommy Hilfiger",
        "Lavie","Baggit","Caprese","Aristocrat",
        "Delsey","Samsonite","Urban Jungle",
        "School Bag","College Bag","Office Bag",
        "Laptop Bag","Travel Bag","Trolley Bag",
        "Hand Bag","Side Bag","Backpack",
        "Premium Bag","Classic Bag","Royal Bag",
        "Elite Bag","Daily Bag","Smart Bag",
        "Stylish Bag","Cool Bag","Pro Bag"
    };
    return brands;
}
if (productName.equals("face cream")) {
    String[] brands = {
        "Ponds","Nivea","Olay","Lakme","Garnier","L'Oreal","Himalaya",
        "Biotique","Mamaearth","WOW","Lotus","VLCC","Khadi",
        "Plum","Minimalist","Cetaphil","Sebamed","Joy",
        "Fair & Lovely","Glow & Lovely","UrbanBotanics",
        "mCaffeine","Dot & Key","The Derma Co","Good Vibes",
        "Simple","Forest Essentials","Aroma Magic","Roop Mantra",
        "Clean & Clear","Neutrogena","O3+","Faces Canada",
        "Colorbar","Blue Heaven","Swiss Beauty","Sugar"
    };
    return brands;
}

if (productName.equals("body lotion")) {
    String[] brands = {
        "Vaseline","Nivea","Ponds","Parachute","Dove","Olay","Himalaya",
        "Biotique","Mamaearth","WOW","Lakme","Joy","Lotus",
        "VLCC","Khadi","Plum","Minimalist","Cetaphil",
        "Sebamed","Forest Essentials","Aroma Magic","Good Vibes",
        "UrbanBotanics","mCaffeine","The Moms Co","Palmers",
        "Aveeno","Johnson's Baby","Boroplus","Emami",
        "Fiama","Santoor","Liril","Medimix",
        "Classic Lotion","Premium Lotion","Herbal Lotion"
    };
    return brands;
}

if (productName.equals("shaving cream")) {
    String[] brands = {
        "Gillette","Old Spice","Park Avenue","Bombay Shaving",
        "Beardo","Ustraa","Man Company","Nivea","Vi-John",
        "Godrej","Dettol","Wild Stone","Denver",
        "Axe","Engage","Yardley","Brut",
        "Cinthol","Fiama","Rexona","Classic Shave",
        "Premium Shave","Smooth Shave","Cool Shave",
        "Fresh Shave","Pro Shave","Ultra Shave",
        "Daily Shave","Royal Shave","Elite Shave",
        "Smart Shave","Herbal Shave","Neem Shave",
        "Lemon Shave","Mint Shave","Sensitive Shave","Strong Shave"
    };
    return brands;
}

if (productName.equals("battery")) {
    String[] brands = {
        "Duracell","Eveready","Nippo","Panasonic","Sony",
        "Philips","Amazon Basics","Syska","Amaron",
        "Exide","Luminous","V-Guard","Microtek",
        "Power Plus","Ultra Power","Max Life",
        "Super Energy","Heavy Duty","Rechargeable",
        "AAA Battery","AA Battery","9V Battery",
        "Lithium Battery","Alkaline Battery","Pro Power",
        "Classic Power","Premium Power","Smart Power",
        "Energy Cell","Turbo Cell","Eco Cell",
        "Strong Cell","Long Life","Quick Charge",
        "High Drain","Silver Power","Golden Power"
    };
    return brands;
}

if (productName.equals("bulb")) {
    String[] brands = {
        "Philips","Syska","Havells","Bajaj","Crompton",
        "Wipro","Orient","Surya","Panasonic","Eveready",
        "Polycab","Anchor","GE","Osram",
        "LED Bulb","CFL Bulb","Smart Bulb",
        "Tube Light","Night Lamp","Color Bulb",
        "Warm White","Cool White","Day Light",
        "Premium LED","Classic LED","Eco LED",
        "Energy Saver","Long Life","Bright Light",
        "High Power","Low Power","Decor Bulb",
        "Sensor Bulb","Emergency Bulb","Mini Bulb",
        "Round Bulb","Square Bulb","Crystal Bulb"
    };
    return brands;
}

if (productName.equals("biscuits premium")) {
    String[] brands = {
        "Oreo","Hide & Seek","Dark Fantasy","Bourbon","Good Day",
        "Marie Gold","NutriChoice","Treat","Little Hearts",
        "Monaco","Krackjack","Tiger","Jim Jam",
        "Cream Delight","Butter Bite","Cashew Crunch",
        "Almond Treat","Choco Chip","Vanilla Cream",
        "Strawberry Cream","Orange Cream","Coconut Cookies",
        "Honey Oats","Digestive Plus","Milk Cookies",
        "Premium Biscuit","Royal Biscuit","Elite Biscuit",
        "Classic Biscuit","Smart Biscuit","Family Biscuit",
        "Daily Biscuit","Golden Biscuit","Silver Biscuit",
        "Healthy Biscuit","Fresh Biscuit","Special Biscuit"
    };
    return brands;
}

if (productName.equals("salt")) {
    String[] brands = {
        "Tata Salt","Aashirvaad","Catch","Annapurna","Saffola",
        "Captain Cook","Nirma Shuddh","Patanjali",
        "Organic Salt","Sea Salt","Rock Salt",
        "Himalayan Pink","Iodized Salt","Crystal Salt",
        "Premium Salt","Classic Salt","Fine Salt",
        "Coarse Salt","Black Salt","Low Sodium",
        "Lite Salt","Fresh Salt","Healthy Salt",
        "Pure Salt","Smart Salt","Family Salt",
        "Daily Salt","Royal Salt","Elite Salt",
        "Village Salt","Natural Salt","Golden Salt",
        "Silver Salt","Chef Salt","Table Salt",
        "Strong Salt","Super Salt"
    };
    return brands;
}

if (productName.equals("sugar")) {
    String[] brands = {
        "Madhur","Dhampure","Trust","Parry's",
        "Organic Tattva","24 Mantra","BB Royal",
        "White Sugar","Brown Sugar","Cane Sugar",
        "Crystal Sugar","Fine Sugar","Premium Sugar",
        "Classic Sugar","Raw Sugar","Icing Sugar",
        "Powdered Sugar","Lite Sugar","Healthy Sugar",
        "Pure Sugar","Natural Sugar","Smart Sugar",
        "Family Sugar","Daily Sugar","Royal Sugar",
        "Elite Sugar","Village Sugar","Golden Sugar",
        "Silver Sugar","Chef Sugar","Sweet Crystal",
        "Fresh Sugar","Strong Sugar","Super Sugar",
        "Ultra Sugar","Energy Sugar","Pro Sugar"
    };
    return brands;
}

if (productName.equals("bread")) {
    String[] brands = {
        "Britannia","Harvest Gold","Modern","English Oven",
        "Kitty","Fresho","Wibs","Spencer's",
        "Brown Bread","White Bread","Multigrain",
        "Wheat Bread","Milk Bread","Sandwich Bread",
        "Garlic Bread","Burger Bun","Hot Dog Bun",
        "Premium Bread","Classic Bread","Soft Bread",
        "Healthy Bread","Fresh Bread","Daily Bread",
        "Family Bread","Royal Bread","Elite Bread",
        "Village Bread","Golden Bread","Silver Bread",
        "Chef Bread","Smart Bread","Lite Bread",
        "Organic Bread","Natural Bread","Super Bread",
        "Pro Bread","Special Bread"
    };
    return brands;
}

if (productName.equals("jam")) {
    String[] brands = {
        "Kissan","Mapro","Mala's","Sundrop",
        "Dr. Oetker","Urban Platter","24 Mantra",
        "Strawberry Jam","Mixed Fruit Jam","Mango Jam",
        "Orange Jam","Pineapple Jam","Blueberry Jam",
        "Raspberry Jam","Premium Jam","Classic Jam",
        "Fresh Jam","Healthy Jam","Natural Jam",
        "Organic Jam","Lite Jam","Royal Jam",
        "Elite Jam","Village Jam","Golden Jam",
        "Silver Jam","Chef Jam","Sweet Jam",
        "Daily Jam","Family Jam","Pro Jam",
        "Super Jam","Special Jam","Tasty Jam",
        "Fruit Delight","Berry Blast","Jam Spread"
    };
    return brands;
}
if (productName.equals("face powder")) {
    String[] brands = {
        "Lakme","Ponds","Maybelline","L'Oreal","Colorbar","Blue Heaven",
        "Swiss Beauty","Faces Canada","Sugar","Insight",
        "Elle 18","Revlon","Chambor","Nykaa",
        "Mars","MyGlamm","Plum","Lotus",
        "VLCC","O3+","Wet n Wild",
        "Matte Powder","Compact Powder","Loose Powder",
        "Mineral Powder","HD Powder","Silk Powder",
        "Glow Powder","Natural Powder","Classic Powder",
        "Premium Powder","Royal Powder","Elite Powder",
        "Fresh Powder","Daily Powder","Smooth Powder","Pro Powder"
    };
    return brands;
}

if (productName.equals("handwash")) {
    String[] brands = {
        "Dettol","Lifebuoy","Savlon","Godrej Protekt","Palmolive",
        "Himalaya","Pears","Dove","Santoor","Fiama",
        "Lux","Medimix","Boroplus","Nivea",
        "Khadi","Biotique","Classic Handwash",
        "Premium Handwash","Herbal Handwash","Foam Wash",
        "Liquid Wash","Fresh Wash","Germ Kill",
        "Soft Care","Moisture Wash","Family Wash",
        "Daily Wash","Smart Wash","Royal Wash",
        "Elite Wash","Natural Wash","Aloe Wash",
        "Neem Wash","Lemon Wash","Rose Wash",
        "Strong Wash","Pro Wash"
    };
    return brands;
}

if (productName.equals("sanitizer")) {
    String[] brands = {
        "Dettol","Lifebuoy","Savlon","Sterillium","Himalaya",
        "Godrej","Boroplus","Dabur","Patanjali","Bajaj",
        "Classic Sanitizer","Premium Sanitizer","Herbal Sanitizer",
        "Gel Sanitizer","Liquid Sanitizer","Spray Sanitizer",
        "Pocket Sanitizer","Family Sanitizer","Fresh Sanitizer",
        "Strong Sanitizer","Smart Sanitizer","Royal Sanitizer",
        "Elite Sanitizer","Neem Sanitizer","Aloe Sanitizer",
        "Lemon Sanitizer","Rose Sanitizer","Pro Sanitizer",
        "Ultra Sanitizer","Safe Hands","Germ Free",
        "Daily Sanitizer","Instant Clean","Max Protect",
        "Healthy Hands","Pure Sanitizer","Quick Kill"
    };
    return brands;
}

if (productName.equals("toothbrush")) {
    String[] brands = {
        "Colgate","Oral-B","Pepsodent","Sensodyne","Closeup",
        "Anchor","Promise","Aquawhite","Classic Brush",
        "Premium Brush","Soft Brush","Hard Brush",
        "Medium Brush","Kids Brush","Charcoal Brush",
        "Electric Brush","Battery Brush","Flexi Brush",
        "Slim Soft","Deep Clean","Zigzag",
        "Whitening Brush","Sensitive Brush","Smart Brush",
        "Royal Brush","Elite Brush","Daily Brush",
        "Fresh Brush","Strong Brush","Pro Brush",
        "Ultra Brush","Eco Brush","Neem Brush",
        "Family Brush","Complete Care","Advanced Care","Super Clean"
    };
    return brands;
}

if (productName.equals("face serum")) {
    String[] brands = {
        "Lakme","Plum","Minimalist","Mamaearth","WOW",
        "The Derma Co","Dot & Key","Good Vibes","L'Oreal",
        "Olay","Ponds","Lotus","Biotique",
        "Khadi","Forest Essentials","UrbanBotanics",
        "mCaffeine","Swiss Beauty","Faces Canada",
        "Vitamin C Serum","Retinol Serum","Hyaluronic Serum",
        "Niacinamide Serum","Glow Serum","Hydrating Serum",
        "Anti Aging","Brightening Serum","Night Serum",
        "Day Serum","Premium Serum","Classic Serum",
        "Royal Serum","Elite Serum","Natural Serum",
        "Fresh Serum","Smart Serum","Pro Serum"
    };
    return brands;
}

if (productName.equals("conditioner")) {
    String[] brands = {
        "Dove","Pantene","Tresemme","L'Oreal","Garnier",
        "Sunsilk","Head & Shoulders","Clinic Plus",
        "Himalaya","WOW","Mamaearth","Biotique",
        "Khadi","Indulekha","Matrix","Wella",
        "Schwarzkopf","Kerastase","Nyle",
        "Classic Conditioner","Premium Conditioner",
        "Herbal Conditioner","Smooth Conditioner",
        "Silky Conditioner","Damage Repair",
        "Anti Dandruff","Moisture Care",
        "Royal Conditioner","Elite Conditioner",
        "Natural Conditioner","Fresh Conditioner",
        "Daily Conditioner","Smart Conditioner",
        "Pro Conditioner","Ultra Conditioner","Strong Conditioner"
    };
    return brands;
}

if (productName.equals("hair gel")) {
    String[] brands = {
        "Set Wet","Gatsby","Park Avenue","Beardo",
        "Ustraa","Axe","Wild Stone","Denver",
        "L'Oreal","Schwarzkopf","Matrix","Wella",
        "Classic Gel","Premium Gel","Strong Hold",
        "Wet Look","Matte Finish","Shine Gel",
        "Herbal Gel","Neem Gel","Aloe Gel",
        "Royal Gel","Elite Gel","Natural Gel",
        "Fresh Gel","Daily Gel","Smart Gel",
        "Pro Gel","Ultra Gel","Max Hold",
        "Extreme Hold","Cool Gel","Mint Gel",
        "Family Gel","Style Gel","Hair Fix","Quick Set"
    };
    return brands;
}

if (productName.equals("ketchup")) {
    String[] brands = {
        "Kissan","Maggi","Heinz","Del Monte",
        "Veeba","Cremica","Dr. Oetker","Urban Platter",
        "Organic Tattva","24 Mantra",
        "Tomato Ketchup","Chilli Sauce","Sweet Sauce",
        "Hot Sauce","Garlic Sauce","Schezwan Sauce",
        "Premium Ketchup","Classic Ketchup",
        "Family Pack","Fresh Ketchup",
        "Natural Sauce","Healthy Sauce",
        "Royal Sauce","Elite Sauce",
        "Daily Sauce","Smart Sauce",
        "Pro Sauce","Super Sauce",
        "Strong Sauce","Spicy Sauce",
        "Tangy Sauce","Sweet & Sour",
        "Lite Sauce","Chef Sauce","Village Sauce",
        "Golden Sauce","Silver Sauce"
    };
    return brands;
}

if (productName.equals("noodles")) {
    String[] brands = {
        "Maggi","Yippee","Top Ramen","Ching's",
        "Knorr","Patanjali","Sunfeast","Wai Wai",
        "Koka","Nissin",
        "Instant Noodles","Cup Noodles","Masala Noodles",
        "Chicken Noodles","Veg Noodles","Spicy Noodles",
        "Premium Noodles","Classic Noodles",
        "Royal Noodles","Elite Noodles",
        "Healthy Noodles","Whole Wheat",
        "Oats Noodles","Rice Noodles",
        "Flat Noodles","Hakka Noodles",
        "Family Pack","Mini Pack",
        "Jumbo Pack","Daily Noodles",
        "Smart Noodles","Pro Noodles",
        "Super Noodles","Fresh Noodles",
        "Natural Noodles","Chef Noodles","Village Noodles"
    };
    return brands;
}

if (productName.equals("biscuits kids")) {
    String[] brands = {
        "Oreo","Milk Bikis","Treat","Little Hearts",
        "Tiger","Good Day","Bourbon","Jim Jam",
        "Hide & Seek","Marie Gold",
        "Choco Biscuit","Strawberry Biscuit",
        "Vanilla Biscuit","Orange Biscuit",
        "Cream Biscuit","Milk Biscuit",
        "Premium Kids","Classic Kids",
        "Royal Kids","Elite Kids",
        "Healthy Kids","Daily Kids",
        "Smart Kids","Fun Biscuit",
        "Cartoon Biscuit","Animal Biscuit",
        "Sweet Biscuit","Tasty Biscuit",
        "Fresh Biscuit","Mini Biscuit",
        "Family Biscuit","Golden Biscuit",
        "Silver Biscuit","Special Biscuit",
        "Yummy Biscuit","Happy Biscuit","Magic Biscuit"
    };
    return brands;
}
if (productName.equals("butter")) {
    String[] brands = {
        "Amul","Britannia","Mother Dairy","Nandini","Heritage",
        "Milky Mist","Dodla","Vijaya","Parag","Gowardhan",
        "Salted Butter","Unsalted Butter","Garlic Butter",
        "Premium Butter","Classic Butter","Fresh Butter",
        "Natural Butter","Farm Butter","Village Butter",
        "Royal Butter","Elite Butter","Daily Butter",
        "Family Butter","Soft Butter","Creamy Butter",
        "Pure Butter","Healthy Butter","Lite Butter",
        "Gold Butter","Silver Butter","Chef Butter",
        "Pro Butter","Super Butter","Strong Butter",
        "Special Butter","Rich Butter","Smart Butter"
    };
    return brands;
}

if (productName.equals("cheese")) {
    String[] brands = {
        "Amul","Britannia","Mother Dairy","Go Cheese","Milky Mist",
        "D'lecta","Gowardhan","Parag","Heritage","Nandini",
        "Cheddar","Mozzarella","Processed Cheese",
        "Cheese Slice","Cheese Cube","Cheese Spread",
        "Premium Cheese","Classic Cheese","Fresh Cheese",
        "Natural Cheese","Royal Cheese","Elite Cheese",
        "Family Cheese","Healthy Cheese","Lite Cheese",
        "Gold Cheese","Silver Cheese","Chef Cheese",
        "Pro Cheese","Super Cheese","Strong Cheese",
        "Special Cheese","Rich Cheese","Smart Cheese",
        "Daily Cheese","Village Cheese","Pure Cheese"
    };
    return brands;
}

if (productName.equals("curd")) {
    String[] brands = {
        "Amul","Mother Dairy","Nandini","Heritage","Dodla",
        "Milky Mist","Vijaya","Gowardhan","Parag","Nestle",
        "Plain Curd","Greek Yogurt","Probiotic Curd",
        "Premium Curd","Classic Curd","Fresh Curd",
        "Natural Curd","Village Curd","Royal Curd",
        "Elite Curd","Family Curd","Healthy Curd",
        "Lite Curd","Gold Curd","Silver Curd",
        "Chef Curd","Pro Curd","Super Curd",
        "Strong Curd","Special Curd","Rich Curd",
        "Smart Curd","Daily Curd","Pure Curd",
        "Farm Curd","Thick Curd","Creamy Curd"
    };
    return brands;
}

if (productName.equals("paneer")) {
    String[] brands = {
        "Amul","Mother Dairy","Nandini","Milky Mist","Heritage",
        "Gowardhan","Parag","Dodla","Vijaya","Nestle",
        "Fresh Paneer","Premium Paneer","Classic Paneer",
        "Natural Paneer","Village Paneer","Royal Paneer",
        "Elite Paneer","Family Paneer","Healthy Paneer",
        "Lite Paneer","Gold Paneer","Silver Paneer",
        "Chef Paneer","Pro Paneer","Super Paneer",
        "Strong Paneer","Special Paneer","Rich Paneer",
        "Smart Paneer","Daily Paneer","Pure Paneer",
        "Farm Paneer","Soft Paneer","Creamy Paneer",
        "Thick Paneer","Organic Paneer","Tasty Paneer"
    };
    return brands;
}

if (productName.equals("honey")) {
    String[] brands = {
        "Dabur","Patanjali","Himalaya","Lion","Zandu",
        "24 Mantra","Organic India","Baidyanath","Apis",
        "Hitkari","Wild Honey","Forest Honey",
        "Premium Honey","Classic Honey","Fresh Honey",
        "Natural Honey","Royal Honey","Elite Honey",
        "Family Honey","Healthy Honey","Lite Honey",
        "Gold Honey","Silver Honey","Chef Honey",
        "Pro Honey","Super Honey","Strong Honey",
        "Special Honey","Rich Honey","Smart Honey",
        "Daily Honey","Pure Honey","Organic Honey",
        "Village Honey","Farm Honey","Raw Honey","Golden Honey"
    };
    return brands;
}

if (productName.equals("pickle")) {
    String[] brands = {
        "Mother's Recipe","Priya","Patanjali","Nilons",
        "Aachi","Eastern","MTR","Bedekar",
        "Annapurna","Homemade","Mango Pickle",
        "Lemon Pickle","Mixed Pickle","Garlic Pickle",
        "Premium Pickle","Classic Pickle","Fresh Pickle",
        "Natural Pickle","Royal Pickle","Elite Pickle",
        "Family Pickle","Healthy Pickle","Lite Pickle",
        "Gold Pickle","Silver Pickle","Chef Pickle",
        "Pro Pickle","Super Pickle","Strong Pickle",
        "Special Pickle","Rich Pickle","Smart Pickle",
        "Daily Pickle","Village Pickle","Spicy Pickle",
        "Tasty Pickle","Hot Pickle"
    };
    return brands;
}

if (productName.equals("sauce")) {
    String[] brands = {
        "Kissan","Maggi","Heinz","Veeba","Del Monte",
        "Cremica","Dr. Oetker","Ching's","Urban Platter",
        "24 Mantra","Tomato Sauce","Chilli Sauce",
        "Schezwan Sauce","Garlic Sauce","Sweet Sauce",
        "Premium Sauce","Classic Sauce","Fresh Sauce",
        "Natural Sauce","Royal Sauce","Elite Sauce",
        "Family Sauce","Healthy Sauce","Lite Sauce",
        "Gold Sauce","Silver Sauce","Chef Sauce",
        "Pro Sauce","Super Sauce","Strong Sauce",
        "Special Sauce","Rich Sauce","Smart Sauce",
        "Daily Sauce","Village Sauce","Hot Sauce",
        "Tangy Sauce"
    };
    return brands;
}

if (productName.equals("broom")) {
    String[] brands = {
        "Spotzero","Scotch Brite","Gala","Supreme",
        "Classic Broom","Premium Broom","Grass Broom",
        "Coconut Broom","Plastic Broom","Soft Broom",
        "Hard Broom","Royal Broom","Elite Broom",
        "Family Broom","Daily Broom","Smart Broom",
        "Pro Broom","Super Broom","Strong Broom",
        "Special Broom","Rich Broom","Village Broom",
        "Natural Broom","Long Broom","Mini Broom",
        "Heavy Duty","Light Weight","Eco Broom",
        "Color Broom","Traditional Broom","Modern Broom",
        "Home Broom","Office Broom","Kitchen Broom",
        "Hall Broom","Clean Broom","Fresh Broom"
    };
    return brands;
}

if (productName.equals("mop")) {
    String[] brands = {
        "Spotzero","Scotch Brite","Gala","Supreme",
        "Classic Mop","Premium Mop","Spin Mop",
        "Flat Mop","Spray Mop","Microfiber Mop",
        "Soft Mop","Hard Mop","Royal Mop",
        "Elite Mop","Family Mop","Daily Mop",
        "Smart Mop","Pro Mop","Super Mop",
        "Strong Mop","Special Mop","Rich Mop",
        "Village Mop","Natural Mop","Long Mop",
        "Mini Mop","Heavy Duty","Light Weight",
        "Eco Mop","Color Mop","Traditional Mop",
        "Modern Mop","Home Mop","Office Mop",
        "Kitchen Mop","Hall Mop","Clean Mop"
    };
    return brands;
}

if (productName.equals("bucket")) {
    String[] brands = {
        "Cello","Milton","Supreme","Princeware",
        "Classic Bucket","Premium Bucket","Plastic Bucket",
        "Steel Bucket","Small Bucket","Large Bucket",
        "Royal Bucket","Elite Bucket","Family Bucket",
        "Daily Bucket","Smart Bucket","Pro Bucket",
        "Super Bucket","Strong Bucket","Special Bucket",
        "Rich Bucket","Village Bucket","Natural Bucket",
        "Long Bucket","Mini Bucket","Heavy Duty",
        "Light Weight","Eco Bucket","Color Bucket",
        "Traditional Bucket","Modern Bucket","Home Bucket",
        "Office Bucket","Kitchen Bucket","Hall Bucket",
        "Clean Bucket","Fresh Bucket","Water Bucket"
    };
    return brands;
}
        if (productName.equals("rice")) {
            String[] brands = {
                "India Gate","Daawat","Fortune","Kohinoor","Lal Qilla",
                "24 Mantra","Organic Tattva","Natureland","BB Royal","Tilda",
                "Basmati Rice","Sona Masoori","Brown Rice","Premium Rice",
                "Classic Rice","Fresh Rice","Natural Rice","Royal Rice",
                "Elite Rice","Family Rice","Healthy Rice","Lite Rice",
                "Gold Rice","Silver Rice","Chef Rice","Pro Rice",
                "Super Rice","Strong Rice","Special Rice","Rich Rice",
                "Smart Rice","Daily Rice","Pure Rice","Farm Rice",
                "Village Rice","Organic Rice","Tasty Rice"
            };
            return brands;
        }
        
        if (productName.equals("wheat flour")) {
            String[] brands = {
                "Aashirvaad","Pillsbury","Fortune","Annapurna","Nature Fresh",
                "Shakti Bhog","24 Mantra","Organic Tattva","BB Royal","ITC",
                "Atta Premium","Atta Classic","Atta Fresh","Atta Natural",
                "Atta Royal","Atta Elite","Atta Family","Atta Healthy",
                "Atta Lite","Atta Gold","Atta Silver","Atta Chef",
                "Atta Pro","Atta Super","Atta Strong","Atta Special",
                "Atta Rich","Atta Smart","Atta Daily","Atta Pure",
                "Atta Farm","Atta Village","Atta Organic","Atta Tasty",
                "Whole Wheat","Chakki Fresh","Fine Atta"
            };
            return brands;
        }
  
        if (productName.equals("sugar")) {
            String[] brands = {
                "Madhur","Dhampur","Trust","Parry","Dalmia",
                "BB Royal","24 Mantra","Organic Tattva","Uttam","Shree",
                "Premium Sugar","Classic Sugar","Fresh Sugar","Natural Sugar",
                "Royal Sugar","Elite Sugar","Family Sugar","Healthy Sugar",
                "Lite Sugar","Gold Sugar","Silver Sugar","Chef Sugar",
                "Pro Sugar","Super Sugar","Strong Sugar","Special Sugar",
                "Rich Sugar","Smart Sugar","Daily Sugar","Pure Sugar",
                "Farm Sugar","Village Sugar","Organic Sugar","Brown Sugar",
                "White Sugar","Crystal Sugar","Fine Sugar"
            };
            return brands;
        }
       
        if (productName.equals("salt")) {
            String[] brands = {
                "Tata Salt","Aashirvaad","Catch","Captain Cook","Annapurna",
                "Saffola","BB Royal","24 Mantra","Organic Tattva","Nirma",
                "Iodized Salt","Sea Salt","Rock Salt","Premium Salt",
                "Classic Salt","Fresh Salt","Natural Salt","Royal Salt",
                "Elite Salt","Family Salt","Healthy Salt","Lite Salt",
                "Gold Salt","Silver Salt","Chef Salt","Pro Salt",
                "Super Salt","Strong Salt","Special Salt","Rich Salt",
                "Smart Salt","Daily Salt","Pure Salt","Farm Salt",
                "Village Salt","Organic Salt","Fine Salt"
            };
            return brands;
        }

        
        if (productName.equals("tea powder")) {
            String[] brands = {
                "Tata Tea","Red Label","Taj Mahal","Wagh Bakri","Society",
                "Brooke Bond","Lipton","Tetley","Girnar","Organic India",
                "Premium Tea","Classic Tea","Fresh Tea","Natural Tea",
                "Royal Tea","Elite Tea","Family Tea","Healthy Tea",
                "Lite Tea","Gold Tea","Silver Tea","Chef Tea",
                "Pro Tea","Super Tea","Strong Tea","Special Tea",
                "Rich Tea","Smart Tea","Daily Tea","Pure Tea",
                "Farm Tea","Village Tea","Organic Tea","Masala Tea",
                "Green Tea","Black Tea","Herbal Tea"
            };
            return brands;
        }

       
        if (productName.equals("coffee powder")) {
            String[] brands = {
                "Bru","Nescafe","Tata Coffee","Continental","Davidoff",
                "Lavazza","Rage","Sleepy Owl","Blue Tokai","Colombian Brew",
                "Premium Coffee","Classic Coffee","Fresh Coffee","Natural Coffee",
                "Royal Coffee","Elite Coffee","Family Coffee","Healthy Coffee",
                "Lite Coffee","Gold Coffee","Silver Coffee","Chef Coffee",
                "Pro Coffee","Super Coffee","Strong Coffee","Special Coffee",
                "Rich Coffee","Smart Coffee","Daily Coffee","Pure Coffee",
                "Farm Coffee","Village Coffee","Organic Coffee","Instant Coffee",
                "Filter Coffee","Black Coffee","Arabica Coffee"
            };
            return brands;
        }

       
        if (productName.equals("cooking oil")) {
            String[] brands = {
                "Fortune","Saffola","Dhara","Sunpure","Gemini",
                "Freedom","Nature Fresh","Gold Winner","24 Mantra","Oleev",
                "Premium Oil","Classic Oil","Fresh Oil","Natural Oil",
                "Royal Oil","Elite Oil","Family Oil","Healthy Oil",
                "Lite Oil","Gold Oil","Silver Oil","Chef Oil",
                "Pro Oil","Super Oil","Strong Oil","Special Oil",
                "Rich Oil","Smart Oil","Daily Oil","Pure Oil",
                "Farm Oil","Village Oil","Organic Oil","Mustard Oil",
                "Sunflower Oil","Groundnut Oil","Olive Oil"
            };
            return brands;
        }
		

   
        if (productName.equals("ghee")) {
            String[] brands = {
                "Amul","Nandini","Mother Dairy","Aashirvaad","Gowardhan",
                "Patanjali","24 Mantra","Organic India","Heritage","Milky Mist",
                "Premium Ghee","Classic Ghee","Fresh Ghee","Natural Ghee",
                "Royal Ghee","Elite Ghee","Family Ghee","Healthy Ghee",
                "Lite Ghee","Gold Ghee","Silver Ghee","Chef Ghee",
                "Pro Ghee","Super Ghee","Strong Ghee","Special Ghee",
                "Rich Ghee","Smart Ghee","Daily Ghee","Pure Ghee",
                "Farm Ghee","Village Ghee","Organic Ghee","Cow Ghee",
                "Buffalo Ghee","Desi Ghee","Traditional Ghee"
            };
            return brands;
        }if(productName.equals("Cornflakes")){
    String brands[] = {
        "Kelloggs","Bagrrys","Yoga Bar","Patanjali","Nature Valley","Saffola","Soulfull","Nestle","Quaker","MTR",
        "Original Cornflakes","Honey Cornflakes","Chocolate Cornflakes","Premium Cornflakes","Classic Cornflakes","Daily Cornflakes","Super Cornflakes","Max Cornflakes","Total Cornflakes","Healthy Cornflakes",
        "Smart Cornflakes","Fresh Cornflakes","Pure Cornflakes","Family Cornflakes","Royal Cornflakes","Gold Cornflakes","Silver Cornflakes","Diamond Cornflakes","Strong Cornflakes","Natural Cornflakes",
        "Lite Cornflakes","Multigrain Cornflakes","Fruit Cornflakes","Crunchy Cornflakes","Crispy Cornflakes","Kids Cornflakes","Protein Cornflakes"
    };
    return brands;
}

if(productName.equals("Oats")){
    String brands[] = {
        "Quaker","Saffola","Bagrrys","Kelloggs","Yoga Bar","Patanjali","24 Mantra","Organic India","Nature Valley","MTR",
        "Rolled Oats","Instant Oats","Steel Cut Oats","Premium Oats","Classic Oats","Daily Oats","Super Oats","Max Oats","Total Oats","Healthy Oats",
        "Smart Oats","Fresh Oats","Pure Oats","Family Oats","Royal Oats","Gold Oats","Silver Oats","Diamond Oats","Strong Oats","Natural Oats",
        "Lite Oats","Multigrain Oats","Masala Oats","Fruit Oats","Crunchy Oats","Protein Oats","Organic Oats"
    };
    return brands;
}

if(productName.equals("Pickle")){
    String brands[] = {
        "Mother's Recipe","Priya","Aachi","MTR","Eastern","Patanjali","24 Mantra","Vadu Mango","Nilons","Bedekar",
        "Mango Pickle","Lemon Pickle","Mixed Pickle","Premium Pickle","Classic Pickle","Daily Pickle","Super Pickle","Max Pickle","Total Pickle","Healthy Pickle",
        "Smart Pickle","Fresh Pickle","Pure Pickle","Family Pickle","Royal Pickle","Gold Pickle","Silver Pickle","Diamond Pickle","Strong Pickle","Natural Pickle",
        "Lite Pickle","Spicy Pickle","Garlic Pickle","Ginger Pickle","Green Chilli Pickle","Sweet Pickle","Homestyle Pickle"
    };
    return brands;
}

if(productName.equals("Papad")){
    String brands[] = {
        "Lijjat","Aachi","MTR","Eastern","Patanjali","24 Mantra","Haldiram","Priya","Nilons","Bedekar",
        "Plain Papad","Masala Papad","Jeera Papad","Premium Papad","Classic Papad","Daily Papad","Super Papad","Max Papad","Total Papad","Healthy Papad",
        "Smart Papad","Fresh Papad","Pure Papad","Family Papad","Royal Papad","Gold Papad","Silver Papad","Diamond Papad","Strong Papad","Natural Papad",
        "Lite Papad","Spicy Papad","Garlic Papad","Urad Papad","Rice Papad","Moong Papad","Homestyle Papad"
    };
    return brands;
}

if(productName.equals("DryFruits")){
    String brands[] = {
        "Happilo","Nutraj","Rostaa","Tulsi","Vedaka","24 Mantra","Patanjali","Organic India","MTR","Urban Platter",
        "Almonds","Cashews","Raisins","Pistachios","Premium DryFruits","Classic DryFruits","Daily DryFruits","Super DryFruits","Max DryFruits","Total DryFruits",
        "Healthy DryFruits","Smart DryFruits","Fresh DryFruits","Pure DryFruits","Family DryFruits","Royal DryFruits","Gold DryFruits","Silver DryFruits","Diamond DryFruits","Strong DryFruits",
        "Lite DryFruits","Salted DryFruits","Roasted DryFruits","Mixed DryFruits","Organic DryFruits","Natural DryFruits","Gift Pack DryFruits"
    };
    return brands;
}

if(productName.equals("SoftDrink")){
    String brands[] = {
        "Coca Cola","Pepsi","Sprite","Fanta","Thumbs Up","7Up","Mirinda","Mountain Dew","Limca","Appy Fizz",
        "Cola Drink","Orange Drink","Lemon Drink","Premium SoftDrink","Classic SoftDrink","Daily SoftDrink","Super SoftDrink","Max SoftDrink","Total SoftDrink","Healthy SoftDrink",
        "Smart SoftDrink","Fresh SoftDrink","Pure SoftDrink","Family SoftDrink","Royal SoftDrink","Gold SoftDrink","Silver SoftDrink","Diamond SoftDrink","Strong SoftDrink","Natural SoftDrink",
        "Lite SoftDrink","Diet SoftDrink","Zero Sugar Drink","Energy Drink","Soda Drink","Sparkling Drink","Fruit Drink"
    };
    return brands;
}

if(productName.equals("Juice")){
    String brands[] = {
        "Tropicana","Real","B Natural","Minute Maid","Paper Boat","24 Mantra","Patanjali","Organic India","Del Monte","Appy",
        "Orange Juice","Apple Juice","Mango Juice","Premium Juice","Classic Juice","Daily Juice","Super Juice","Max Juice","Total Juice","Healthy Juice",
        "Smart Juice","Fresh Juice","Pure Juice","Family Juice","Royal Juice","Gold Juice","Silver Juice","Diamond Juice","Strong Juice","Natural Juice",
        "Lite Juice","Mixed Fruit Juice","Pineapple Juice","Grape Juice","Guava Juice","Pomegranate Juice","Coconut Water"
    };
    return brands;
}

if(productName.equals("EnergyDrink")){
    String brands[] = {
        "Red Bull","Monster","Sting","Gatorade","Electral","Tzinga","Cloud 9","Mountain Dew Energy","Prime","Power Horse",
        "Classic EnergyDrink","Premium EnergyDrink","Daily EnergyDrink","Super EnergyDrink","Max EnergyDrink","Total EnergyDrink","Healthy EnergyDrink","Smart EnergyDrink","Fresh EnergyDrink","Pure EnergyDrink",
        "Family EnergyDrink","Royal EnergyDrink","Gold EnergyDrink","Silver EnergyDrink","Diamond EnergyDrink","Strong EnergyDrink","Natural EnergyDrink","Lite EnergyDrink","Zero Sugar Energy","Sport Energy",
        "Electro Energy","Protein Energy","Fruit Energy","Citrus Energy","Berry Energy","Boost Drink","Power Drink"
    };
    return brands;
}if(productName.equals("Lipstick")){
    String brands[] = {
        "Lakme","Maybelline","L'Oreal","Colorbar","Faces Canada","Sugar","Blue Heaven","Elle 18","Revlon","MAC",
        "Matte Lipstick","Glossy Lipstick","Liquid Lipstick","Premium Lipstick","Classic Lipstick","Daily Lipstick","Super Lipstick","Max Lipstick","Total Lipstick","Healthy Lipstick",
        "Smart Lipstick","Fresh Lipstick","Pure Lipstick","Family Lipstick","Royal Lipstick","Gold Lipstick","Silver Lipstick","Diamond Lipstick","Strong Lipstick","Natural Lipstick",
        "Nude Lipstick","Red Lipstick","Pink Lipstick","Brown Lipstick","Long Stay Lipstick","Waterproof Lipstick","Creamy Lipstick"
    };
    return brands;
}

if(productName.equals("NailPolish")){
    String brands[] = {
        "Lakme","Maybelline","Colorbar","Faces Canada","Sugar","Blue Heaven","Elle 18","Revlon","Nykaa","Swiss Beauty",
        "Matte NailPolish","Glossy NailPolish","Gel NailPolish","Premium NailPolish","Classic NailPolish","Daily NailPolish","Super NailPolish","Max NailPolish","Total NailPolish","Healthy NailPolish",
        "Smart NailPolish","Fresh NailPolish","Pure NailPolish","Family NailPolish","Royal NailPolish","Gold NailPolish","Silver NailPolish","Diamond NailPolish","Strong NailPolish","Natural NailPolish",
        "Red NailPolish","Pink NailPolish","Blue NailPolish","Glitter NailPolish","Long Stay Polish","Quick Dry Polish","Cream NailPolish"
    };
    return brands;
}

if(productName.equals("HairColor")){
    String brands[] = {
        "Garnier","L'Oreal","Streax","Godrej","Indica","Revlon","BBlunt","Himalaya","Patanjali","Biotique",
        "Black HairColor","Brown HairColor","Burgundy HairColor","Premium HairColor","Classic HairColor","Daily HairColor","Super HairColor","Max HairColor","Total HairColor","Healthy HairColor",
        "Smart HairColor","Fresh HairColor","Pure HairColor","Family HairColor","Royal HairColor","Gold HairColor","Silver HairColor","Diamond HairColor","Strong HairColor","Natural HairColor",
        "Ammonia Free Color","Herbal HairColor","Cream HairColor","Powder HairColor","Long Lasting Color","Shine HairColor","Root Touchup"
    };
    return brands;
}

if(productName.equals("ShavingRazor")){
    String brands[] = {
        "Gillette","Bombay Shaving","Beardo","Ustraa","Supermax","Laser","Bic","Park Avenue","Vi John","LetsShave",
        "Single Blade Razor","Double Blade Razor","Triple Blade Razor","Premium Razor","Classic Razor","Daily Razor","Super Razor","Max Razor","Total Razor","Healthy Razor",
        "Smart Razor","Fresh Razor","Pure Razor","Family Razor","Royal Razor","Gold Razor","Silver Razor","Diamond Razor","Strong Razor","Smooth Razor",
        "Sensitive Razor","Disposable Razor","Electric Razor","Manual Razor","Pro Razor","Ultra Razor","Flexi Razor"
    };
    return brands;
}

if(productName.equals("BathTowel")){
    String brands[] = {
        "Bombay Dyeing","Spaces","Welspun","Raymond","Trident","DDecor","Portico","Amazon Basics","Marks & Spencer","Home Centre",
        "Cotton Towel","Microfiber Towel","Premium Towel","Classic Towel","Daily Towel","Super Towel","Max Towel","Total Towel","Healthy Towel","Smart Towel",
        "Fresh Towel","Pure Towel","Family Towel","Royal Towel","Gold Towel","Silver Towel","Diamond Towel","Strong Towel","Soft Towel","Large Towel",
        "Medium Towel","Small Towel","Bath Sheet","Hand Towel","Face Towel","Kids Towel","Luxury Towel"
    };
    return brands;
}

if(productName.equals("Bedsheet")){
    String brands[] = {
        "Bombay Dyeing","Spaces","Welspun","Raymond","Trident","DDecor","Portico","Amazon Basics","Marks & Spencer","Home Centre",
        "Cotton Bedsheet","Silk Bedsheet","Premium Bedsheet","Classic Bedsheet","Daily Bedsheet","Super Bedsheet","Max Bedsheet","Total Bedsheet","Healthy Bedsheet","Smart Bedsheet",
        "Fresh Bedsheet","Pure Bedsheet","Family Bedsheet","Royal Bedsheet","Gold Bedsheet","Silver Bedsheet","Diamond Bedsheet","Strong Bedsheet","Soft Bedsheet","King Size Sheet",
        "Queen Size Sheet","Single Sheet","Double Sheet","Printed Sheet","Plain Sheet","Luxury Sheet","Designer Sheet"
    };
    return brands;
}
if(productName.equals("Pillow")){
    String brands[] = {
        "Sleepwell","Kurlon","Duroflex","Wakefit","Spaces","Trident","Amazon Basics","Home Centre","Portico","Raymond",
        "Cotton Pillow","Foam Pillow","Memory Foam Pillow","Premium Pillow","Classic Pillow","Daily Pillow","Super Pillow","Max Pillow","Total Pillow","Healthy Pillow",
        "Smart Pillow","Fresh Pillow","Pure Pillow","Family Pillow","Royal Pillow","Gold Pillow","Silver Pillow","Diamond Pillow","Strong Pillow","Soft Pillow",
        "Hard Pillow","Medium Pillow","Neck Pillow","Travel Pillow","Kids Pillow","Luxury Pillow","Orthopedic Pillow"
    };
    return brands;
}

if(productName.equals("Blanket")){
    String brands[] = {
        "Bombay Dyeing","Spaces","Welspun","Raymond","Trident","DDecor","Portico","Amazon Basics","Marks & Spencer","Home Centre",
        "Cotton Blanket","Wool Blanket","Premium Blanket","Classic Blanket","Daily Blanket","Super Blanket","Max Blanket","Total Blanket","Healthy Blanket","Smart Blanket",
        "Fresh Blanket","Pure Blanket","Family Blanket","Royal Blanket","Gold Blanket","Silver Blanket","Diamond Blanket","Strong Blanket","Soft Blanket","Heavy Blanket",
        "Light Blanket","Winter Blanket","Summer Blanket","Single Blanket","Double Blanket","Luxury Blanket","Designer Blanket"
    };
    return brands;
}

if(productName.equals("CeilingFan")){
    String brands[] = {
        "Havells","Crompton","Orient","Usha","Bajaj","Atomberg","Khaitan","Luminous","VGuard","Polycab",
        "Premium Fan","Classic Fan","Daily Fan","Super Fan","Max Fan","Total Fan","Smart Fan","Energy Saver Fan","Silent Fan","High Speed Fan",
        "3 Blade Fan","4 Blade Fan","Decorative Fan","Remote Fan","LED Fan","Wood Finish Fan","Metal Fan","White Fan","Brown Fan","Black Fan",
        "Gold Fan","Silver Fan","Diamond Fan","Strong Motor Fan","Copper Winding Fan","Eco Fan","Designer Fan"
    };
    return brands;
}

if(productName.equals("LEDTV")){
    String brands[] = {
        "Samsung","LG","Sony","Mi","OnePlus","TCL","Panasonic","Vu","Philips","Kodak",
        "32 Inch TV","40 Inch TV","43 Inch TV","50 Inch TV","55 Inch TV","65 Inch TV","Smart TV","Android TV","4K TV","Full HD TV",
        "HD Ready TV","Curved TV","OLED TV","QLED TV","Premium TV","Classic TV","Daily TV","Super TV","Max TV","Total TV",
        "Energy Saver TV","Voice Control TV","WiFi TV","Bluetooth TV","Wall Mount TV","Slim TV","LED Screen TV"
    };
    return brands;
}

if(productName.equals("Refrigerator")){
    String brands[] = {
        "Samsung","LG","Whirlpool","Godrej","Haier","Panasonic","Bosch","IFB","Voltas","Hitachi",
        "Single Door","Double Door","Triple Door","Side By Side","Mini Fridge","Premium Fridge","Classic Fridge","Daily Fridge","Super Fridge","Max Fridge",
        "Total Fridge","Smart Fridge","Inverter Fridge","Frost Free","Direct Cool","Convertible Fridge","Energy Star Fridge","Silver Fridge","Black Fridge","Red Fridge",
        "Glass Door Fridge","Steel Finish Fridge","Family Fridge","Compact Fridge","Large Fridge","Eco Fridge","Digital Fridge"
    };
    return brands;
}if(productName.equals("WashingMachine")){
    String brands[] = {
        "LG", "Samsung", "Whirlpool", "Bosch", "IFB",
        "Haier", "Godrej", "Panasonic", "Voltas", "Onida",
        "Top Load", "Front Load", "Semi Automatic", "Fully Automatic", "Inverter Motor",
        "Premium Wash", "Classic Wash", "Quick Wash", "Eco Wash", "Smart Wash",
        "6 Kg", "7 Kg", "8 Kg", "10 Kg", "Large Capacity",
        "Energy Saving", "Strong Drum", "Digital Display", "Child Lock", "Silent Wash",
        "Gold Series", "Wash Master", "Clean Magic", "Fresh Care", "Family Pack",
        "Wash Plus", "Laundry King"
    };
    return brands;
}

if(productName.equals("AirConditioner")){
    String brands[] = {
        "Daikin", "Voltas", "LG", "Samsung", "Blue Star",
        "Hitachi", "Panasonic", "Carrier", "Lloyd", "Whirlpool",
        "1 Ton", "1.5 Ton", "2 Ton", "Split AC", "Window AC",
        "Inverter AC", "5 Star Rated", "Energy Saving", "Smart AC", "WiFi AC",
        "Premium AC", "Classic AC", "Turbo Cool", "Silent Mode", "Eco Mode",
        "Copper Coil", "Digital Display", "Remote Control", "Fast Cooling", "Air Purify",
        "Gold Series", "Cool Master", "Fresh Air", "Climate King", "Home Comfort",
        "AC Plus", "Cool Magic"
    };
    return brands;
}

if(productName.equals("Smartphone")){
    String brands[] = {
        "Apple", "Samsung", "OnePlus", "Xiaomi", "Realme",
        "Vivo", "Oppo", "Motorola", "Nokia", "Google Pixel",
        "4GB RAM", "6GB RAM", "8GB RAM", "128GB Storage", "256GB Storage",
        "5G Phone", "4G LTE", "AMOLED Display", "120Hz Display", "Fast Charging",
        "Premium Phone", "Classic Phone", "Dual Camera", "Triple Camera", "Quad Camera",
        "Face Unlock", "Fingerprint Sensor", "Water Resistant", "Gaming Phone", "Slim Design",
        "Gold Edition", "Smart Plus", "Phone Master", "Mobile King", "Power Boost",
        "Phone Plus", "Tech Magic"
    };
    return brands;
}

if(productName.equals("Laptop")){
    String brands[] = {
        "HP", "Dell", "Lenovo", "Asus", "Acer",
        "Apple MacBook", "MSI", "Samsung", "LG", "Microsoft Surface",
        "i3 Processor", "i5 Processor", "i7 Processor", "Ryzen 5", "Ryzen 7",
        "8GB RAM", "16GB RAM", "512GB SSD", "1TB HDD", "Touch Screen",
        "Gaming Laptop", "Business Laptop", "Student Laptop", "Premium Laptop", "Slim Design",
        "Backlit Keyboard", "Fingerprint Login", "Full HD Display", "4K Display", "Light Weight",
        "Gold Series", "Laptop Pro", "Work Master", "Tech King", "Ultra Book",
        "Laptop Plus", "Digital Magic"
    };
    return brands;
}

if(productName.equals("BluetoothSpeaker")){
    String brands[] = {
        "JBL", "Boat", "Sony", "Marshall", "Mi",
        "Realme", "Infinity", "Zebronics", "Portronics", "Philips",
        "Portable Speaker", "Waterproof", "Bass Boost", "10W Output", "20W Output",
        "Premium Speaker", "Classic Sound", "Party Mode", "LED Light", "Smart Connect",
        "Long Battery", "Fast Charging", "Compact Size", "Home Audio", "Outdoor Use",
        "Gold Series", "Sound Master", "Music King", "Deep Bass", "Stereo Sound",
        "Speaker Plus", "Audio Magic", "Power Sound", "Strong Bass", "Wireless Play",
        "Speaker Pro", "Sound Magic"
    };
    return brands;
}

if(productName.equals("Headphones")){
    String brands[] = {
        "Sony", "Boat", "JBL", "Sennheiser", "Skullcandy",
        "Bose", "Realme", "Mi", "Philips", "Zebronics",
        "Wired", "Wireless", "Bluetooth", "Noise Cancelling", "Gaming Headset",
        "Premium Sound", "Classic Audio", "Deep Bass", "Light Weight", "Comfort Fit",
        "Long Battery", "Fast Charge", "Over Ear", "On Ear", "In Ear",
        "Gold Series", "Sound Pro", "Music Master", "Stereo Sound", "HD Audio",
        "Smart Connect", "Foldable Design", "Strong Build", "Clear Mic", "Party Mode",
        "Headphone Plus", "Audio Magic"
    };
    return brands;
}

if(productName.equals("PowerBank")){
    String brands[] = {
        "Mi", "Realme", "Ambrane", "Boat", "Samsung",
        "Syska", "Portronics", "URBN", "Anker", "Redmi",
        "10000mAh", "20000mAh", "30000mAh", "Fast Charging", "Type C",
        "Premium Power", "Classic Power", "Slim Design", "Light Weight", "Strong Build",
        "Dual USB", "Triple USB", "LED Indicator", "Compact Size", "Travel Friendly",
        "Gold Series", "Power Master", "Charge King", "Quick Boost", "Smart Charge",
        "Long Backup", "Safe Charge", "Energy Pack", "Portable Power", "Daily Use",
        "Power Plus", "Charge Magic"
    };
    return brands;
}
if(productName.equals("WallClock")){
    String brands[] = {
        "Ajanta", "Titan", "Casio", "Seiko", "Sonata",
        "Orpat", "Random", "Maxima", "Citizen", "Timex",
        "Analog Clock", "Digital Clock", "Wooden Clock", "Metal Clock", "Plastic Clock",
        "Round Clock", "Square Clock", "Designer Clock", "Classic Clock", "Modern Clock",
        "Silent Sweep", "Large Display", "LED Clock", "Alarm Clock", "Premium Clock",
        "Home Decor", "Office Clock", "Battery Operated", "Wall Mount", "Table Clock",
        "Gold Series", "Time Master", "Smart Clock", "Elegant Design", "Vintage Style",
        "Clock Plus", "Time Magic"
    };
    return brands;
}

if(productName.equals("WristWatch")){
    String brands[] = {
        "Titan", "Fastrack", "Sonata", "Casio", "Timex",
        "Fossil", "Rolex", "Omega", "Seiko", "Citizen",
        "Analog Watch", "Digital Watch", "Smart Watch", "Leather Strap", "Metal Strap",
        "Water Resistant", "Chronograph", "Premium Watch", "Classic Watch", "Modern Style",
        "Gold Finish", "Silver Finish", "Black Dial", "Blue Dial", "Round Dial",
        "Square Dial", "Luxury Series", "Sports Watch", "Formal Watch", "Casual Wear",
        "Time Master", "Elegant Design", "Slim Fit", "Long Battery", "Smart Connect",
        "Watch Plus", "Time Magic"
    };
    return brands;
}

if(productName.equals("Sofa")){
    String brands[] = {
        "Nilkamal", "Godrej Interio", "Durian", "Urban Ladder", "Ikea",
        "HomeTown", "Pepperfry", "Furlenco", "Wakefit", "Royal Oak",
        "3 Seater", "2 Seater", "L Shape", "Recliner Sofa", "Sofa Cum Bed",
        "Leather Sofa", "Fabric Sofa", "Wooden Frame", "Premium Sofa", "Classic Sofa",
        "Modern Design", "Compact Size", "Large Seating", "Comfort Fit", "Soft Cushion",
        "Family Pack", "Home Comfort", "Luxury Series", "Strong Frame", "Easy Clean",
        "Sofa King", "Living Room", "Elegant Style", "Designer Sofa", "Gold Series",
        "Sofa Plus", "Comfort Magic"
    };
    return brands;
}

if(productName.equals("DiningTable")){
    String brands[] = {
        "Nilkamal", "Godrej Interio", "Durian", "Urban Ladder", "Ikea",
        "Pepperfry", "HomeTown", "Royal Oak", "Furlenco", "Wakefit",
        "4 Seater", "6 Seater", "8 Seater", "Wooden Table", "Glass Top",
        "Marble Finish", "Premium Table", "Classic Table", "Modern Design", "Compact Size",
        "Large Dining", "Family Pack", "Strong Frame", "Easy Clean", "Luxury Series",
        "Home Comfort", "Dining King", "Elegant Style", "Designer Table", "Gold Finish",
        "Dining Room", "Comfort Seating", "Smart Table", "Space Saving", "Sturdy Build",
        "Table Plus", "Dining Magic"
    };
    return brands;
}

if(productName.equals("Bed")){
    String brands[] = {
        "Nilkamal", "Godrej Interio", "Durian", "Urban Ladder", "Ikea",
        "Pepperfry", "Wakefit", "Royal Oak", "HomeTown", "Sleepwell",
        "Single Bed", "Double Bed", "Queen Size", "King Size", "Wooden Bed",
        "Metal Bed", "Storage Bed", "Premium Bed", "Classic Bed", "Modern Style",
        "Strong Frame", "Comfort Fit", "Large Size", "Compact Design", "Luxury Series",
        "Home Comfort", "Bedroom King", "Elegant Finish", "Designer Bed", "Gold Series",
        "Soft Support", "Easy Assemble", "Sturdy Build", "Space Saving", "Family Pack",
        "Bed Plus", "Sleep Magic"
    };
    return brands;
}

if(productName.equals("Mattress")){
    String brands[] = {
        "Sleepwell", "Kurlon", "Wakefit", "Duroflex", "Peps",
        "Springtek", "Coirfit", "Nilkamal", "Ikea", "Sunday",
        "Single Size", "Double Size", "Queen Size", "King Size", "Memory Foam",
        "Spring Mattress", "Coir Mattress", "Latex Mattress", "Premium Mattress", "Classic Comfort",
        "Orthopedic", "Soft Feel", "Medium Firm", "Hard Support", "Luxury Series",
        "Home Comfort", "Back Support", "Cooling Gel", "Breathable Fabric", "Long Life",
        "Strong Support", "Healthy Sleep", "Family Pack", "Gold Series", "Sleep Master",
        "Mattress Plus", "Dream Magic"
    };
    return brands;
}

if(productName.equals("Curtains")){
    String brands[] = {
        "DDecor", "Bombay Dyeing", "Spaces", "Story@Home", "Ikea",
        "HomeTown", "Urban Ladder", "Royal Oak", "Nilkamal", "Flipkart SmartBuy",
        "Window Curtain", "Door Curtain", "Blackout Curtain", "Sheer Curtain", "Premium Fabric",
        "Classic Design", "Modern Print", "Floral Pattern", "Solid Color", "Long Size",
        "Short Size", "Luxury Series", "Home Decor", "Easy Wash", "Fade Resistant",
        "Strong Stitch", "Designer Style", "Gold Finish", "Living Room", "Bedroom Style",
        "Elegant Look", "Soft Fabric", "Family Pack", "Curtain King", "Smart Decor",
        "Curtain Plus", "Decor Magic"
    };
    return brands;
}

if(productName.equals("Carpet")){
    String brands[] = {
        "DDecor", "Story@Home", "Ikea", "Nilkamal", "HomeTown",
        "Urban Ladder", "Royal Oak", "Flipkart SmartBuy", "Spaces", "Status",
        "Wool Carpet", "Cotton Carpet", "Silk Carpet", "Premium Carpet", "Classic Style",
        "Modern Design", "Floral Print", "Geometric Print", "Large Size", "Small Size",
        "Luxury Series", "Soft Touch", "Anti Slip", "Easy Clean", "Living Room",
        "Bedroom Carpet", "Home Decor", "Gold Finish", "Strong Fiber", "Long Life",
        "Designer Carpet", "Elegant Look", "Family Pack", "Carpet King", "Smart Decor",
        "Carpet Plus", "Floor Magic"
    };
    return brands;
}

if(productName.equals("Helmet")){
    String brands[] = {
        "Studds", "Vega", "Steelbird", "LS2", "Axor",
        "MT Helmets", "Royal Enfield", "SMK", "THH", "HJC",
        "Full Face", "Half Face", "Open Face", "Flip Up", "Modular",
        "Premium Helmet", "Classic Design", "Matte Finish", "Gloss Finish", "IS Certified",
        "Light Weight", "Strong Build", "Anti Scratch", "Sun Visor", "Ventilation System",
        "Riding Gear", "Gold Series", "Safety First", "Comfort Fit", "Adjustable Strap",
        "Helmet King", "Safe Ride", "Stylish Look", "Long Life", "Rider Choice",
        "Helmet Plus", "Ride Magic"
    };
    return brands;
}

if(productName.equals("CarTyre")){
    String brands[] = {
        "MRF", "Apollo", "CEAT", "Bridgestone", "Michelin",
        "Goodyear", "JK Tyre", "Yokohama", "Continental", "Pirelli",
        "Tubeless Tyre", "Radial Tyre", "All Season", "Winter Tyre", "Summer Tyre",
        "Premium Tyre", "Classic Tyre", "Strong Grip", "Long Life", "High Mileage",
        "SUV Tyre", "Car Tyre", "Truck Tyre", "Bike Tyre", "Heavy Duty",
        "Road Master", "Gold Series", "Safe Drive", "Smooth Ride", "Strong Build",
        "Tyre King", "Durable Rubber", "High Performance", "Eco Tyre", "Smart Grip",
        "Tyre Plus", "Drive Magic"
    };
    return brands;
}
if(productName.equals("Notebook")){
    String brands[] = {
        "Classmate","Navneet","Camlin","Paperkraft","Sundaram",
        "Solo","Luxor","Apsara","JK Paper","Unicorn",
        "Lotus","Mead","AmazonBasics","Pioneer","Kokuyo",
        "Bilt","Nightingale","SketchPro","Artline","Factor Notes",
        "Campus","Vardhman","Scholar","Trimax Notes","Everlast",
        "Young Artist","Royal","Happy Notes","Bluebird","Sapphire",
        "Prime Notes","EduPro","SmartNotes","StarBook","FinePages",
        "Oxford","NeoNotes"
    };
    return brands;
}

if(productName.equals("Pen")){
    String brands[] = {
        "Reynolds","Cello","Parker","Camlin","Flair",
        "Hauser","Lexi","Montex","Add Gel","Pilot",
        "Luxor","Pierre Cardin","Classmate","Linc","Pentonic",
        "Trimax","Butterflow","Uniball","Rorito","Octane",
        "Fortune","Elkos","Zebra","Sharpie","Bic",
        "Faber Castell","Kokuyo","Glide","SmoothWrite","SuperGrip",
        "InkPro","StarPen","BlueFlow","MegaWrite","JetInk",
        "UltraWrite","ProLine"
    };
    return brands;
}

if(productName.equals("Pencil")){
    String brands[] = {
        "Apsara","Nataraj","Faber Castell","Camlin","Doms",
        "Staedtler","Luxor","Pentel","Classmate","Hindustan",
        "PaperMate","Bic","Tombow","Kohinoor","Maped",
        "Linc","Reynolds","Zebra","Mitsubishi","Artline",
        "SketchPro","EasyWrite","SharpLead","SmoothDraw","PrimePencil",
        "NeoGraph","GraphiteX","EduPencil","StarLead","RoyalDraw",
        "FineTip","UltraGraph","MegaLead","ProSketch","NoteLine",
        "BlueLead","SmartDraw"
    };
    return brands;
}

if(productName.equals("Eraser")){
    String brands[] = {
        "Apsara","Nataraj","Camlin","Faber Castell","Doms",
        "Staedtler","Luxor","Classmate","Maped","Pentel",
        "PaperMate","Bic","Kohinoor","Artline","EasyErase",
        "SoftRub","CleanWipe","SharpErase","NeoErase","PrimeRub",
        "EduErase","StarRub","RoyalErase","FineRub","UltraClean",
        "MegaErase","ProWipe","BlueRub","SmartErase","SmoothWipe",
        "GraphErase","NoteRub","PencilMate","InkErase","ClearWipe",
        "SoftTouch","SuperClean"
    };
    return brands;
}

if(productName.equals("Sharpener")){
    String brands[] = {
        "Apsara","Nataraj","Camlin","Faber Castell","Doms",
        "Classmate","Maped","Staedtler","Luxor","Pentel",
        "PaperMate","Bic","Kohinoor","Artline","SharpEdge",
        "EasySharp","SmoothCut","PrimeSharp","NeoCut","EduSharp",
        "StarSharp","RoyalCut","FineSharp","UltraCut","MegaSharp",
        "ProSharp","BlueCut","SmartSharp","GraphSharp","NoteSharp",
        "PencilSharp","InkSharp","ClearCut","SoftSharp","SuperCut",
        "QuickSharp","TopSharp"
    };
    return brands;
}

if(productName.equals("Rice")){
    String brands[] = {
        "India Gate","Daawat","Kohinoor","Fortune","Tilda",
        "Royal","24 Mantra","Lal Qilla","Shakti Bhog","Aeroplane",
        "Organic Tattva","Patanjali","Sri Sri","Annapurna","Aashirvaad",
        "Double Horse","Crown","SonaMasuri","Basmati King","Healthy Harvest",
        "NeoRice","PrimeGrain","StarRice","RoyalGrain","FineRice",
        "UltraGrain","MegaRice","ProHarvest","BlueGrain","SmartRice",
        "PureRice","FarmFresh","GoldenGrain","SuperRice","NatureRice",
        "GreenHarvest","TopRice"
    };
    return brands;
}

if(productName.equals("WheatFlour")){
    String brands[] = {
        "Aashirvaad","Pillsbury","Fortune","Annapurna","Nature Fresh",
        "24 Mantra","Organic Tattva","Patanjali","Sri Sri","Shakti Bhog",
        "Rajdhani","Double Horse","NeoFlour","PrimeAtta","StarFlour",
        "RoyalAtta","FineFlour","UltraAtta","MegaFlour","ProAtta",
        "BlueAtta","SmartFlour","PureAtta","FarmFresh","GoldenAtta",
        "HealthyHarvest","SuperAtta","GreenFlour","TopAtta","FreshGrain",
        "NaturalFlour","ClassicAtta","PremiumFlour","DailyAtta","FamilyFlour",
        "HomeAtta","BestFlour"
    };
    return brands;
}

if(productName.equals("Salt")){
    String brands[] = {
        "Tata Salt","Aashirvaad Salt","Captain Cook","Catch","Annapurna",
        "Patanjali","Sri Sri","Nature Fresh","24 Mantra","Organic India",
        "Shakti","Double Horse","NeoSalt","PrimeSalt","StarSalt",
        "RoyalSalt","FineSalt","UltraSalt","MegaSalt","ProSalt",
        "BlueSalt","SmartSalt","PureSalt","FarmSalt","GoldenSalt",
        "HealthySalt","SuperSalt","GreenSalt","TopSalt","FreshSalt",
        "NaturalSalt","ClassicSalt","PremiumSalt","DailySalt","FamilySalt",
        "HomeSalt","BestSalt"
    };
    return brands;
}

if(productName.equals("Sugar")){
    String brands[] = {
        "Dhampur","Madhur","Dalmia","Shree Renuka","24 Mantra",
        "Organic Tattva","Patanjali","Sri Sri","Nature Fresh","Double Horse",
        "NeoSugar","PrimeSugar","StarSugar","RoyalSugar","FineSugar",
        "UltraSugar","MegaSugar","ProSugar","BlueSugar","SmartSugar",
        "PureSugar","FarmSugar","GoldenSugar","HealthySugar","SuperSugar",
        "GreenSugar","TopSugar","FreshSugar","NaturalSugar","ClassicSugar",
        "PremiumSugar","DailySugar","FamilySugar","HomeSugar","BestSugar",
        "SweetGold","WhiteCrystal"
    };
    return brands;
}

if(productName.equals("CookingOil")){
    String brands[] = {
        "Fortune","Saffola","Dhara","Freedom","Gold Winner",
        "Sunrich","Patanjali","24 Mantra","Nature Fresh","Sri Sri",
        "NeoOil","PrimeOil","StarOil","RoyalOil","FineOil",
        "UltraOil","MegaOil","ProOil","BlueOil","SmartOil",
        "PureOil","FarmOil","GoldenOil","HealthyOil","SuperOil",
        "GreenOil","TopOil","FreshOil","NaturalOil","ClassicOil",
        "PremiumOil","DailyOil","FamilyOil","HomeOil","BestOil",
        "SunGold","HeartHealthy"
    };
    return brands;
}

return new String[]{"No brands available"};
    }
}










 
