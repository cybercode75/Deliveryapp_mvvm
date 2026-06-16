from fastapi import FastAPI, HTTPException, Query
from fastapi.middleware.cors import CORSMiddleware
from typing import List, Optional
from datetime import datetime
import uvicorn
from models import (
    Product, Order, CreateOrderRequest, ApiResponse,
    PaginatedResponse, OrderStatus
)
from database import db

app = FastAPI(
    title="Delivery Store API",
    description="Backend API for the Delivery Store Android App",
    version="1.0.0"
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


# ─── PRODUCTS ───────────────────────────────────────────────────────────────

@app.get("/products", response_model=PaginatedResponse[Product])
def get_products(
    category: Optional[str] = Query(None),
    search: Optional[str] = Query(None),
    page: int = Query(1, ge=1),
    size: int = Query(20, ge=1, le=100)
):
    items = list(db["products"].values())

    if category:
        items = [p for p in items if p["category"].lower() == category.lower()]

    if search:
        q = search.lower()
        items = [p for p in items if q in p["name"].lower() or q in p["description"].lower()]

    total = len(items)
    start = (page - 1) * size
    end = start + size
    paginated = items[start:end]

    return {
        "items": paginated,
        "total": total,
        "page": page,
        "size": size
    }


@app.get("/products/{product_id}", response_model=Product)
def get_product(product_id: int):
    product = db["products"].get(product_id)
    if not product:
        raise HTTPException(status_code=404, detail="Product not found")
    return product


@app.get("/categories", response_model=List[str])
def get_categories():
    categories = sorted(set(p["category"] for p in db["products"].values()))
    return categories


# ─── ORDERS ─────────────────────────────────────────────────────────────────

@app.post("/orders", response_model=ApiResponse[Order])
def create_order(request: CreateOrderRequest):
    if not request.items:
        raise HTTPException(status_code=400, detail="Order must have at least one item")

    order_items = []
    total = 0.0

    for req_item in request.items:
        product = db["products"].get(req_item.product_id)
        if not product:
            raise HTTPException(
                status_code=404,
                detail=f"Product {req_item.product_id} not found"
            )
        if not product["in_stock"]:
            raise HTTPException(
                status_code=400,
                detail=f"Product '{product['name']}' is out of stock"
            )

        item_total = product["price"] * req_item.quantity
        total += item_total

        order_items.append({
            "product_id": req_item.product_id,
            "product_name": product["name"],
            "quantity": req_item.quantity,
            "unit_price": product["price"]
        })

    order_id = db["next_order_id"]
    db["next_order_id"] += 1

    order = {
        "id": order_id,
        "customer_name": request.customer_name,
        "customer_address": request.customer_address,
        "customer_phone": request.customer_phone,
        "items": order_items,
        "total_amount": round(total + 2.99, 2),  # + delivery fee
        "status": "pending",
        "created_at": datetime.utcnow().isoformat()
    }

    db["orders"][order_id] = order

    return {
        "success": True,
        "message": "Order placed successfully",
        "data": order
    }


@app.get("/orders", response_model=List[Order])
def get_orders():
    orders = sorted(db["orders"].values(), key=lambda o: o["id"], reverse=True)
    return orders


@app.get("/orders/{order_id}", response_model=Order)
def get_order(order_id: int):
    order = db["orders"].get(order_id)
    if not order:
        raise HTTPException(status_code=404, detail="Order not found")
    return order


@app.put("/orders/{order_id}/cancel", response_model=ApiResponse[Order])
def cancel_order(order_id: int):
    order = db["orders"].get(order_id)
    if not order:
        raise HTTPException(status_code=404, detail="Order not found")

    if order["status"] not in ["pending", "confirmed"]:
        raise HTTPException(
            status_code=400,
            detail=f"Cannot cancel order with status '{order['status']}'"
        )

    db["orders"][order_id]["status"] = "cancelled"

    return {
        "success": True,
        "message": "Order cancelled successfully",
        "data": db["orders"][order_id]
    }


# ─── HEALTH CHECK ────────────────────────────────────────────────────────────

@app.get("/health")
def health():
    return {"status": "ok", "service": "Delivery Store API"}


if __name__ == "__main__":
    uvicorn.run("main:app", host="0.0.0.0", port=8000, reload=True)
