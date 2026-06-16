from pydantic import BaseModel, Field
from typing import List, Optional, Generic, TypeVar
from enum import Enum

T = TypeVar("T")


class OrderStatus(str, Enum):
    PENDING = "pending"
    CONFIRMED = "confirmed"
    OUT_FOR_DELIVERY = "out_for_delivery"
    DELIVERED = "delivered"
    CANCELLED = "cancelled"


class Product(BaseModel):
    id: int
    name: str
    description: str
    price: float
    image_url: str
    category: str
    in_stock: bool
    rating: float = 0.0
    review_count: int = 0


class OrderItem(BaseModel):
    product_id: int
    product_name: str
    quantity: int
    unit_price: float


class Order(BaseModel):
    id: int
    customer_name: str
    customer_address: str
    customer_phone: str
    items: List[OrderItem]
    total_amount: float
    status: str
    created_at: str


class CreateOrderItemRequest(BaseModel):
    product_id: int
    quantity: int = Field(..., ge=1)


class CreateOrderRequest(BaseModel):
    customer_name: str = Field(..., min_length=2)
    customer_address: str = Field(..., min_length=5)
    customer_phone: str = Field(..., min_length=7)
    items: List[CreateOrderItemRequest]


class ApiResponse(BaseModel, Generic[T]):
    success: bool
    message: str
    data: Optional[T] = None


class PaginatedResponse(BaseModel, Generic[T]):
    items: List[T]
    total: int
    page: int
    size: int
