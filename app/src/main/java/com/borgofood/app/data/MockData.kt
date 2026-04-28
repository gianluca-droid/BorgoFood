package com.borgofood.app.data

object MockData {
    val foodPreferences = listOf(
        "Senza glutine",
        "Senza lattosio",
        "Vegano",
        "Vegetariano",
        "Allergia frutta secca",
        "Carne",
        "Pesce",
        "Dolci locali",
        "Tradizionale"
    )

    val borghi = listOf(
        Borgo(
            id = "castelmezzano",
            name = "Castelmezzano",
            region = "Basilicata",
            description = "Case incastonate tra le Dolomiti Lucane, vicoli ripidi e cucina di montagna.",
            specialties = listOf("Strascinati", "Peperoni cruschi", "Caciocavallo")
        ),
        Borgo(
            id = "civita",
            name = "Civita di Bagnoregio",
            region = "Lazio",
            description = "Un borgo sospeso su calanchi chiari, perfetto per una pausa lenta e panoramica.",
            specialties = listOf("Pici", "Olio della Tuscia", "Zuppe contadine")
        ),
        Borgo(
            id = "dozza",
            name = "Dozza",
            region = "Emilia-Romagna",
            description = "Muri dipinti, colline morbide e tavole generose tra pasta fresca e vini locali.",
            specialties = listOf("Tagliatelle", "Sangiovese", "Squacquerone")
        ),
        Borgo(
            id = "camogli",
            name = "Camogli",
            region = "Liguria",
            description = "Facciate colorate sul mare, focacce calde e ricette di pescatori.",
            specialties = listOf("Focaccia", "Acciughe", "Pesto")
        )
    )

    val restaurants = listOf(
        Restaurant(
            id = "locanda-lucana",
            borgoId = "castelmezzano",
            name = "Locanda Lucana",
            cuisine = "Cucina lucana",
            priceRange = "$$",
            rating = 4.7,
            distance = "250 m",
            description = "Ricette di famiglia, pasta fatta a mano e una piccola sala affacciata sulla roccia.",
            tags = listOf("Tradizionale", "Vegetariano", "Carne"),
            menu = listOf(
                MenuItem("Strascinati al peperone crusco", "Pasta fresca con mollica croccante e peperoni dolci.", "12 euro", listOf("Vegetariano")),
                MenuItem("Agnello alle erbe", "Cottura lenta con patate rustiche.", "18 euro", listOf("Carne")),
                MenuItem("Caciocavallo alla piastra", "Formaggio locale con miele di castagno.", "9 euro", listOf("Vegetariano"))
            )
        ),
        Restaurant(
            id = "orto-sulla-roccia",
            borgoId = "castelmezzano",
            name = "Orto sulla Roccia",
            cuisine = "Cucina vegetale",
            priceRange = "$$",
            rating = 4.4,
            distance = "320 m",
            description = "Piccola cucina stagionale con opzioni vegetali e attenzione agli allergeni piu comuni.",
            tags = listOf("Vegano", "Vegetariano", "Senza glutine", "Senza lattosio"),
            menu = listOf(
                MenuItem("Zuppa di legumi lucani", "Legumi locali, erbe aromatiche e olio extravergine.", "10 euro", listOf("Vegano", "Senza glutine", "Senza lattosio")),
                MenuItem("Verdure ripiene al forno", "Verdure di stagione con pane croccante.", "11 euro", listOf("Vegetariano")),
                MenuItem("Sorbetto al limone", "Dessert fresco senza latte.", "5 euro", listOf("Vegano", "Senza lattosio", "Dolci locali"))
            )
        ),
        Restaurant(
            id = "calanco",
            borgoId = "civita",
            name = "Il Calanco",
            cuisine = "Osteria laziale",
            priceRange = "$$",
            rating = 4.5,
            distance = "400 m",
            description = "Osteria essenziale con prodotti della Tuscia e piatti comodi dopo la salita.",
            tags = listOf("Tradizionale", "Senza lattosio", "Vegetariano"),
            menu = listOf(
                MenuItem("Pici all'aglione", "Sugo profumato e pasta tirata a mano.", "11 euro", listOf("Vegetariano", "Senza lattosio")),
                MenuItem("Zuppa di ceci e rosmarino", "Piatto caldo con olio locale.", "10 euro", listOf("Vegano", "Senza glutine")),
                MenuItem("Crostata alla visciola", "Frolla semplice e confettura aspra.", "6 euro", listOf("Dolci locali"))
            )
        ),
        Restaurant(
            id = "ponte-etrusco",
            borgoId = "civita",
            name = "Ponte Etrusco",
            cuisine = "Cucina del territorio",
            priceRange = "$$",
            rating = 4.2,
            distance = "650 m",
            description = "Menu breve con piatti della tradizione e alternative leggere segnalate in carta.",
            tags = listOf("Tradizionale", "Carne", "Senza glutine"),
            menu = listOf(
                MenuItem("Tagliata alle erbe", "Carne alla griglia con patate e cicoria.", "19 euro", listOf("Carne", "Senza glutine", "Senza lattosio")),
                MenuItem("Insalata della Tuscia", "Verdure, legumi e semi tostati.", "9 euro", listOf("Vegetariano", "Senza lattosio")),
                MenuItem("Crema cotta", "Dolce della casa con latte e uova.", "6 euro", listOf("Dolci locali"))
            )
        ),
        Restaurant(
            id = "muro-dipinto",
            borgoId = "dozza",
            name = "Muro Dipinto",
            cuisine = "Trattoria emiliana",
            priceRange = "$$$",
            rating = 4.8,
            distance = "120 m",
            description = "Pasta fresca, cantina curata e servizio caldo nel centro storico.",
            tags = listOf("Tradizionale", "Carne", "Dolci locali"),
            menu = listOf(
                MenuItem("Tagliatelle al ragu", "Sfoglia all'uovo e ragu classico.", "13 euro", listOf("Tradizionale", "Carne")),
                MenuItem("Cappelletti in brodo", "Brodo limpido e ripieno saporito.", "14 euro", listOf("Tradizionale")),
                MenuItem("Zuppa inglese", "Crema, alchermes e pan di Spagna.", "7 euro", listOf("Dolci locali"))
            )
        ),
        Restaurant(
            id = "cantina-del-borgo",
            borgoId = "dozza",
            name = "Cantina del Borgo",
            cuisine = "Enoteca con cucina",
            priceRange = "$$",
            rating = 4.3,
            distance = "210 m",
            description = "Piatti semplici, taglieri e alcune opzioni senza glutine dichiarate dal personale.",
            tags = listOf("Vegetariano", "Senza glutine", "Dolci locali"),
            menu = listOf(
                MenuItem("Risotto al Sangiovese", "Riso mantecato con riduzione di vino locale.", "13 euro", listOf("Vegetariano", "Senza glutine")),
                MenuItem("Tagliere del borgo", "Salumi, formaggi e confetture.", "16 euro", listOf("Carne", "Tradizionale")),
                MenuItem("Pere al vino", "Dessert leggero con spezie.", "6 euro", listOf("Vegano", "Senza glutine", "Dolci locali"))
            )
        ),
        Restaurant(
            id = "scoglio-blu",
            borgoId = "camogli",
            name = "Scoglio Blu",
            cuisine = "Cucina di mare",
            priceRange = "$$$",
            rating = 4.6,
            distance = "80 m",
            description = "Tavoli vicini al porto, pescato del giorno e focaccia appena sfornata.",
            tags = listOf("Pesce", "Senza lattosio", "Tradizionale"),
            menu = listOf(
                MenuItem("Trofie al pesto", "Basilico, pinoli e patate novelle.", "12 euro", listOf("Vegetariano")),
                MenuItem("Acciughe ripiene", "Acciughe locali con erbette e pangrattato.", "15 euro", listOf("Pesce", "Senza lattosio")),
                MenuItem("Focaccia al formaggio", "Sottile e cremosa, servita calda.", "8 euro", listOf("Tradizionale"))
            )
        ),
        Restaurant(
            id = "focaccia-chiara",
            borgoId = "camogli",
            name = "Focaccia Chiara",
            cuisine = "Forno e cucina ligure",
            priceRange = "$",
            rating = 4.4,
            distance = "160 m",
            description = "Forno informale con focacce, verdure e qualche piatto freddo per pasti veloci.",
            tags = listOf("Vegetariano", "Vegano", "Senza lattosio"),
            menu = listOf(
                MenuItem("Focaccia alle cipolle", "Impasto croccante e cipolle dolci.", "5 euro", listOf("Vegano", "Senza lattosio")),
                MenuItem("Insalata ligure", "Patate, fagiolini, olive e basilico.", "9 euro", listOf("Vegano", "Senza glutine", "Senza lattosio")),
                MenuItem("Torta di mandorle", "Dolce locale con mandorle.", "6 euro", listOf("Dolci locali"))
            )
        )
    )

    fun restaurantsForBorgo(borgoId: String): List<Restaurant> =
        restaurants.filter { it.borgoId == borgoId }

    fun restaurantById(restaurantId: String): Restaurant? =
        restaurants.firstOrNull { it.id == restaurantId }
}
