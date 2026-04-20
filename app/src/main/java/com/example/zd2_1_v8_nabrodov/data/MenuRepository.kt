package com.example.zd2_1_v8_nabrodov.data

object MenuRepository {
    val dishes = listOf(
        MenuDish(
            title = "Пепперони Макс",
            description = "Острая пепперони, моцарелла и фирменный соус.",
            price = 690,
            imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?auto=format&fit=crop&w=900&q=80",
            category = "Пицца"
        ),
        MenuDish(
            title = "BBQ Бургер",
            description = "Говяжья котлета, чеддер, бекон и соус BBQ.",
            price = 540,
            imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=900&q=80",
            category = "Бургер"
        ),
        MenuDish(
            title = "Филадельфия",
            description = "Лосось, сливочный сыр, огурец и рис.",
            price = 620,
            imageUrl = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?auto=format&fit=crop&w=900&q=80",
            category = "Суши"
        ),
        MenuDish(
            title = "Чизкейк Манго",
            description = "Нежный десерт с манговым топпингом.",
            price = 330,
            imageUrl = "https://images.unsplash.com/photo-1565958011703-44f9829ba187?auto=format&fit=crop&w=900&q=80",
            category = "Десерт"
        )
    )
}
