package com.example.carcatalog

// Модель данных для комплектации
data class CarTrim(
    val bodyType: String,   // Кузов
    val transmission: String, // Коробка
    val drive: String,      // Привод
    val horsepower: Int,    // Л.с.
    val engineType: String  // Бензин/Дизель/Гибрид/Электро
)

// Модель для поколения
data class CarGeneration(
    val name: String, // Например "G20 (2019-н.в.)"
    val trims: List<CarTrim>
)

// Модель для модели авто
data class CarModel(
    val name: String, // Например "3 серия"
    val generations: List<CarGeneration>
)

// Модель для марки
data class CarBrand(
    val name: String,
    val country: String, // "Германия", "Япония" и т.д.
    val logoResName: String, // Имя файла картинки без расширения
    val models: List<CarModel>
)

// Модель для марки

// Глобальный объект с данными
object CarRepository {
    val brands = listOf(
        // ================= ГЕРМАНИЯ =================
        CarBrand(
            name = "BMW",
            country = "Германия",
            logoResName = "logo_bmw",
            models = listOf(
                CarModel(
                    name = "3 серия",
                    generations = listOf(
                        CarGeneration(
                            name = "G20 (2019 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Задний", 184, "Бензин"),
                                CarTrim("Седан", "Автомат", "Полный", 245, "Бензин"),
                                CarTrim("Седан", "Автомат", "Задний", 190, "Дизель")
                            )
                        ),
                        CarGeneration(
                            name = "F30 (2012 - 2019)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Задний", 136, "Бензин"),
                                CarTrim("Седан", "Механика", "Задний", 184, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "E90 (2005 - 2012)",
                            trims = listOf(
                                CarTrim("Седан", "Механика", "Задний", 156, "Бензин"),
                                CarTrim("Седан", "Автомат", "Полный", 218, "Бензин")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "5 серия",
                    generations = listOf(
                        CarGeneration(
                            name = "G30 (2017 - 2023)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Полный", 249, "Бензин"),
                                CarTrim("Седан", "Автомат", "Задний", 286, "Дизель")
                            )
                        ),
                        CarGeneration(
                            name = "F10 (2010 - 2017)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Задний", 204, "Бензин"),
                                CarTrim("Седан", "Механика", "Задний", 184, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Mercedes-Benz",
            country = "Германия",
            logoResName = "logo_mercedes",
            models = listOf(
                CarModel(
                    name = "E-класс",
                    generations = listOf(
                        CarGeneration(
                            name = "W213 (2016 - 2023)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Задний", 197, "Бензин"),
                                CarTrim("Седан", "Автомат", "Полный", 249, "Бензин"),
                                CarTrim("Седан", "Автомат", "Задний", 194, "Дизель")
                            )
                        ),
                        CarGeneration(
                            name = "W212 (2009 - 2016)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Задний", 184, "Бензин"),
                                CarTrim("Седан", "Автомат", "Задний", 170, "Дизель")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "GLC",
                    generations = listOf(
                        CarGeneration(
                            name = "X253 (2015 - 2022)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Автомат", "Полный", 197, "Бензин"),
                                CarTrim("Кроссовер", "Автомат", "Полный", 245, "Бензин")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Audi",
            country = "Германия",
            logoResName = "logo_audi",
            models = listOf(
                CarModel(
                    name = "A4",
                    generations = listOf(
                        CarGeneration(
                            name = "B9 (2016 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Робот", "Передний", 150, "Бензин"),
                                CarTrim("Седан", "Робот", "Полный", 249, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "B8 (2008 - 2015)",
                            trims = listOf(
                                CarTrim("Седан", "Вариатор", "Передний", 160, "Бензин"),
                                CarTrim("Седан", "Механика", "Полный", 211, "Бензин")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Q5",
                    generations = listOf(
                        CarGeneration(
                            name = "FY (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Робот", "Полный", 249, "Бензин"),
                                CarTrim("Кроссовер", "Робот", "Полный", 190, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Volkswagen",
            country = "Германия",
            logoResName = "logo_volkswagen",
            models = listOf(
                CarModel(
                    name = "Golf",
                    generations = listOf(
                        CarGeneration(
                            name = "Mk8 (2019 - н.в.)",
                            trims = listOf(
                                CarTrim("Хэтчбек", "Робот", "Передний", 150, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 110, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "Mk7 (2012 - 2019)",
                            trims = listOf(
                                CarTrim("Хэтчбек", "Робот", "Передний", 125, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 110, "Дизель")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Tiguan",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2016 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Робот", "Полный", 180, "Бензин"),
                                CarTrim("Кроссовер", "Робот", "Передний", 150, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Porsche",
            country = "Германия",
            logoResName = "logo_porsche",
            models = listOf(
                CarModel(
                    name = "911",
                    generations = listOf(
                        CarGeneration(
                            name = "992 (2019 - н.в.)",
                            trims = listOf(
                                CarTrim("Купе", "Робот", "Задний", 385, "Бензин"),
                                CarTrim("Купе", "Робот", "Полный", 450, "Бензин")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Toyota",
            country = "Япония",
            logoResName = "logo_toyota",
            models = listOf(
                CarModel(
                    name = "Camry",
                    generations = listOf(
                        CarGeneration(
                            name = "XV70 (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 150, "Бензин"),
                                CarTrim("Седан", "Автомат", "Передний", 249, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "XV50 (2011 - 2017)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 181, "Бензин"),
                                CarTrim("Седан", "Автомат", "Передний", 150, "Бензин")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Land Cruiser",
                    generations = listOf(
                        CarGeneration(
                            name = "J200 (2007 - 2021)",
                            trims = listOf(
                                CarTrim("Внедорожник", "Автомат", "Полный", 249, "Бензин"),
                                CarTrim("Внедорожник", "Автомат", "Полный", 309, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Nissan",
            country = "Япония",
            logoResName = "logo_nissan",
            models = listOf(
                CarModel(
                    name = "Qashqai",
                    generations = listOf(
                        CarGeneration(
                            name = "J11 (2013 - 2021)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Вариатор", "Передний", 115, "Бензин"),
                                CarTrim("Кроссовер", "Вариатор", "Полный", 144, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "J10 (2006 - 2013)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Вариатор", "Передний", 141, "Бензин"),
                                CarTrim("Кроссовер", "Механика", "Полный", 150, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Honda",
            country = "Япония",
            logoResName = "logo_honda",
            models = listOf(
                CarModel(
                    name = "Civic",
                    generations = listOf(
                        CarGeneration(
                            name = "XI (2021 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Вариатор", "Передний", 150, "Бензин"),
                                CarTrim("Хэтчбек", "Вариатор", "Передний", 182, "Бензин")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Mazda",
            country = "Япония",
            logoResName = "logo_mazda",
            models = listOf(
                CarModel(
                    name = "CX-5",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Автомат", "Полный", 194, "Бензин"),
                                CarTrim("Кроссовер", "Автомат", "Передний", 150, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Subaru",
            country = "Япония",
            logoResName = "logo_subaru",
            models = listOf(
                CarModel(
                    name = "Forester",
                    generations = listOf(
                        CarGeneration(
                            name = "V (2018 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Вариатор", "Полный", 185, "Бензин"),
                                CarTrim("Кроссовер", "Вариатор", "Полный", 150, "Гибрид")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Hyundai",
            country = "Корея",
            logoResName = "logo_hyundai",
            models = listOf(
                CarModel(
                    name = "Solaris",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 123, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 100, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "I (2010 - 2017)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 123, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 107, "Бензин")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Tucson",
                    generations = listOf(
                        CarGeneration(
                            name = "IV (2020 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Автомат", "Полный", 150, "Бензин"),
                                CarTrim("Кроссовер", "Робот", "Полный", 180, "Дизель")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Kia",
            country = "Корея",
            logoResName = "logo_kia",
            models = listOf(
                CarModel(
                    name = "Rio",
                    generations = listOf(
                        CarGeneration(
                            name = "IV (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 123, "Бензин"),
                                CarTrim("Хэтчбек", "Вариатор", "Передний", 123, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "III (2011 - 2017)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 123, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 107, "Бензин")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Ford",
            country = "США",
            logoResName = "logo_ford",
            models = listOf(
                CarModel(
                    name = "Focus",
                    generations = listOf(
                        CarGeneration(
                            name = "III (2011 - 2018)",
                            trims = listOf(
                                CarTrim("Хэтчбек", "Робот", "Передний", 105, "Бензин"),
                                CarTrim("Седан", "Автомат", "Передний", 125, "Бензин")
                            )
                        ),
                        CarGeneration(
                            name = "II (2004 - 2011)",
                            trims = listOf(
                                CarTrim("Хэтчбек", "Механика", "Передний", 100, "Бензин"),
                                CarTrim("Седан", "Автомат", "Передний", 125, "Бензин")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Tesla",
            country = "США",
            logoResName = "logo_tesla",
            models = listOf(
                CarModel(
                    name = "Model 3",
                    generations = listOf(
                        CarGeneration(
                            name = "I (2017 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Редуктор", "Задний", 283, "Электро"),
                                CarTrim("Седан", "Редуктор", "Полный", 440, "Электро")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Model Y",
                    generations = listOf(
                        CarGeneration(
                            name = "I (2020 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Редуктор", "Задний", 299, "Электро"),
                                CarTrim("Кроссовер", "Редуктор", "Полный", 456, "Электро")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Chevrolet",
            country = "США",
            logoResName = "logo_chevrolet",
            models = listOf(
                CarModel(
                    name = "Cruze",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2016 - 2019)",
                            trims = listOf(
                                CarTrim("Седан", "Автомат", "Передний", 150, "Бензин"),
                                CarTrim("Хэтчбек", "Механика", "Передний", 113, "Бензин")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Lada",
            country = "Россия",
            logoResName = "logo_lada",
            models = listOf(
                CarModel(
                    name = "Vesta",
                    generations = listOf(
                        CarGeneration(
                            name = "I (2015 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Механика", "Передний", 106, "Бензин"),
                                CarTrim("Универсал", "Вариатор", "Передний", 113, "Бензин")
                            )
                        )
                    )
                ),
                CarModel(
                    name = "Granta",
                    generations = listOf(
                        CarGeneration(
                            name = "I (2011 - 2018)",
                            trims = listOf(
                                CarTrim("Седан", "Механика", "Передний", 87, "Бензин"),
                                CarTrim("Хэтчбек", "Автомат", "Передний", 98, "Бензин")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Renault",
            country = "Франция",
            logoResName = "logo_renault",
            models = listOf(
                CarModel(
                    name = "Logan",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2014 - н.в.)",
                            trims = listOf(
                                CarTrim("Седан", "Механика", "Передний", 82, "Бензин"),
                                CarTrim("Седан", "Автомат", "Передний", 113, "Бензин")
                            )
                        )
                    )
                )
            )
        ),
        CarBrand(
            name = "Peugeot",
            country = "Франция",
            logoResName = "logo_peugeot",
            models = listOf(
                CarModel(
                    name = "3008",
                    generations = listOf(
                        CarGeneration(
                            name = "II (2016 - н.в.)",
                            trims = listOf(
                                CarTrim("Кроссовер", "Автомат", "Передний", 150, "Бензин"),
                                CarTrim("Кроссовер", "Автомат", "Передний", 180, "Дизель")
                            )
                        )
                    )
                )
            )
        ),

        CarBrand(
            name = "Skoda",
            country = "Чехия",
            logoResName = "logo_skoda",
            models = listOf(
                CarModel(
                    name = "Octavia",
                    generations = listOf(
                        CarGeneration(
                            name = "A7 (2013 - 2020)",
                            trims = listOf(
                                CarTrim("Лифтбек", "Робот", "Передний", 150, "Бензин"),
                                CarTrim("Универсал", "Механика", "Передний", 110, "Бензин")
                            )
                        )
                    )
                )
            )
        )
    )
}
