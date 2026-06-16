# Delivery Store — FastAPI Backend

REST API backend for the Delivery Store Android app.

## Setup

```bash
pip install -r requirements.txt
```

## Run

```bash
python main.py
# or
uvicorn main:app --host 0.0.0.0 --port 8000 --reload
```

Server runs at: `http://localhost:8000`  
Swagger docs at: `http://localhost:8000/docs`

## Android Emulator Connection

The Android app connects to `http://10.0.2.2:8000/` by default.
- `10.0.2.2` maps to your host machine's `localhost` when running on the Android emulator.
- For a **physical device**, change `RetrofitClient.kt` → `BASE_URL` to your machine's LAN IP (e.g. `http://192.168.1.10:8000/`).

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /products | List products (supports `category`, `search`, `page`, `size`) |
| GET | /products/{id} | Get product by ID |
| GET | /categories | List all categories |
| POST | /orders | Place a new order |
| GET | /orders | List all orders |
| GET | /orders/{id} | Get order by ID |
| PUT | /orders/{id}/cancel | Cancel an order |
| GET | /health | Health check |
