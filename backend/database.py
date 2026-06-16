"""
In-memory database with seed data.
Replace with a real DB (PostgreSQL, SQLite, etc.) for production.
"""

db = {
    "next_order_id": 1,
    "orders": {},
    "products": {
        1: {
            "id": 1,
            "name": "Fresh Organic Apples",
            "description": "Crisp and sweet organic apples sourced from local farms. Perfect for snacking or baking. Rich in fiber, vitamins and antioxidants.",
            "price": 4.99,
            "image_url": "https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?w=400",
            "category": "Fruits",
            "in_stock": True,
            "rating": 4.7,
            "review_count": 128
        },
        2: {
            "id": 2,
            "name": "Whole Grain Bread",
            "description": "Freshly baked whole grain bread made with 100% whole wheat flour. No preservatives. Soft inside, crusty outside.",
            "price": 3.49,
            "image_url": "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400",
            "category": "Bakery",
            "in_stock": True,
            "rating": 4.5,
            "review_count": 89
        },
        3: {
            "id": 3,
            "name": "Free Range Eggs (12pk)",
            "description": "Farm-fresh free range eggs from happy hens raised on natural feed. Rich in protein and omega-3 fatty acids.",
            "price": 5.99,
            "image_url": "https://images.unsplash.com/photo-1582722872445-44dc5f7e3c8f?w=400",
            "category": "Dairy & Eggs",
            "in_stock": True,
            "rating": 4.8,
            "review_count": 203
        },
        4: {
            "id": 4,
            "name": "Organic Whole Milk (1L)",
            "description": "Creamy organic whole milk from grass-fed cows. No hormones, no antibiotics. A daily essential for the whole family.",
            "price": 2.99,
            "image_url": "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=400",
            "category": "Dairy & Eggs",
            "in_stock": True,
            "rating": 4.6,
            "review_count": 155
        },
        5: {
            "id": 5,
            "name": "Chicken Breast (500g)",
            "description": "Premium boneless skinless chicken breast. High in protein, low in fat. Ideal for grilling, baking or stir-frying.",
            "price": 7.99,
            "image_url": "https://images.unsplash.com/photo-1604503468506-a8da13d82791?w=400",
            "category": "Meat",
            "in_stock": True,
            "rating": 4.4,
            "review_count": 76
        },
        6: {
            "id": 6,
            "name": "Mixed Salad Greens",
            "description": "Fresh pre-washed mix of baby spinach, arugula, and romaine. Ready to eat straight from the bag.",
            "price": 3.29,
            "image_url": "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=400",
            "category": "Vegetables",
            "in_stock": True,
            "rating": 4.3,
            "review_count": 62
        },
        7: {
            "id": 7,
            "name": "Sparkling Water (6-pack)",
            "description": "Naturally carbonated mineral water with a refreshing bubble. Zero calories, zero sugar, zero compromises.",
            "price": 4.49,
            "image_url": "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400",
            "category": "Beverages",
            "in_stock": True,
            "rating": 4.5,
            "review_count": 94
        },
        8: {
            "id": 8,
            "name": "Dark Chocolate Bar 70%",
            "description": "Premium single-origin dark chocolate with 70% cocoa content. Intense, complex flavor with a smooth finish.",
            "price": 2.79,
            "image_url": "https://images.unsplash.com/photo-1511381939415-e44015466834?w=400",
            "category": "Snacks",
            "in_stock": True,
            "rating": 4.9,
            "review_count": 312
        },
        9: {
            "id": 9,
            "name": "Sourdough Loaf",
            "description": "Traditional slow-fermented sourdough with a tangy flavor and chewy crust. Made with just flour, water, salt and time.",
            "price": 5.49,
            "image_url": "https://images.unsplash.com/photo-1585478259715-876acc5be8eb?w=400",
            "category": "Bakery",
            "in_stock": False,
            "rating": 4.8,
            "review_count": 187
        },
        10: {
            "id": 10,
            "name": "Avocados (3-pack)",
            "description": "Perfectly ripe Hass avocados. Creamy, buttery texture. Great for guacamole, toast, or salads.",
            "price": 4.29,
            "image_url": "https://images.unsplash.com/photo-1523049673857-eb18f1d7b578?w=400",
            "category": "Fruits",
            "in_stock": True,
            "rating": 4.6,
            "review_count": 143
        },
        11: {
            "id": 11,
            "name": "Greek Yogurt (500g)",
            "description": "Thick, creamy authentic Greek yogurt with live cultures. High in protein, great with honey and granola.",
            "price": 3.99,
            "image_url": "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=400",
            "category": "Dairy & Eggs",
            "in_stock": True,
            "rating": 4.7,
            "review_count": 99
        },
        12: {
            "id": 12,
            "name": "Orange Juice (1L)",
            "description": "Freshly squeezed 100% pure orange juice. No added sugar, no concentrate. Packed with vitamin C.",
            "price": 3.79,
            "image_url": "https://images.unsplash.com/photo-1600271886742-f049cd451bba?w=400",
            "category": "Beverages",
            "in_stock": True,
            "rating": 4.5,
            "review_count": 117
        }
    }
}
