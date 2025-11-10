# API Documentation - Pharma B2B Marketplace

Base URL: `http://localhost:8080/api`

## Table of Contents
1. [Wholesaler APIs](#wholesaler-apis)
2. [Retailer APIs](#retailer-apis)
3. [Product APIs](#product-apis)
4. [Order APIs](#order-apis)
5. [Payment APIs](#payment-apis)
6. [Logistics APIs](#logistics-apis)

---

## Wholesaler APIs

### Get All Wholesalers
```
GET /wholesalers
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "MediSupply Wholesale",
    "email": "contact@medisupply.com",
    "phone": "+91-9876543210",
    "address": "123 Pharma Street, Mumbai, Maharashtra 400001",
    "licenseNumber": "WL-2023-001"
  }
]
```

### Get Wholesaler Stock
```
GET /wholesalers/{id}/stock
```

---

## Retailer APIs

### Get All Retailers
```
GET /retailers
```

### Get Retailer Orders
```
GET /retailers/{id}/orders
```

---

## Product APIs

### Get All Products
```
GET /products
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Paracetamol 500mg",
    "description": "Pain reliever and fever reducer",
    "sku": "MED-001",
    "price": 50.00,
    "stockCount": 1000,
    "manufacturer": "PharmaCorp Ltd",
    "category": "Pain Relief"
  }
]
```

### Get Available Products (In Stock)
```
GET /products/available
```

### Create Product
```
POST /products
```

**Request Body:**
```json
{
  "name": "Aspirin 100mg",
  "description": "Blood thinner",
  "sku": "MED-006",
  "price": 45.00,
  "stockCount": 500,
  "manufacturer": "CardioMed",
  "category": "Cardiovascular",
  "wholesalerId": 1
}
```

### Update Product Stock
```
PUT /products/{id}/stock
```

**Request Body:**
```json
{
  "quantity": 100
}
```
Note: Positive value adds stock, negative value reduces stock

---

## Order APIs

### Get All Orders
```
GET /orders
```

**Response:**
```json
[
  {
    "id": 1,
    "orderNumber": "ORD-ABC12345",
    "totalAmount": 7500.00,
    "status": "CONFIRMED",
    "orderDate": "2025-11-09T10:30:00",
    "orderItems": [
      {
        "id": 1,
        "product": {...},
        "quantity": 50,
        "unitPrice": 50.00,
        "subtotal": 2500.00
      }
    ]
  }
]
```

### Get Order by ID
```
GET /orders/{id}
```

### Create Order
```
POST /orders
```

**Request Body:**
```json
{
  "retailerId": 1,
  "wholesalerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 50
    },
    {
      "productId": 2,
      "quantity": 30
    }
  ]
}
```

**Response:** Returns created order with generated order number

### Update Order Status
```
PUT /orders/{id}/status
```

**Request Body:**
```json
{
  "status": "CONFIRMED"
}
```

**Valid Status Values:**
- `PENDING` - Order created but not confirmed
- `CONFIRMED` - Order confirmed by wholesaler (stock is reduced)
- `PAID` - Payment completed
- `SHIPPED` - Order dispatched
- `DELIVERED` - Order delivered to retailer
- `CANCELLED` - Order cancelled

---

## Payment APIs

### Get All Payments
```
GET /payments
```

**Response:**
```json
[
  {
    "id": 1,
    "amount": 7500.00,
    "paymentMethod": "BANK_TRANSFER",
    "status": "COMPLETED",
    "transactionId": "TXN-ABC123",
    "paymentDate": "2025-11-09T11:00:00",
    "paymentGatewayResponse": "Payment processed successfully"
  }
]
```

### Get Payment by Order ID
```
GET /payments/order/{orderId}
```

### Process Payment
```
POST /payments
```

**Request Body:**
```json
{
  "orderId": 1,
  "paymentMethod": "BANK_TRANSFER"
}
```

**Valid Payment Methods:**
- `CREDIT_CARD`
- `DEBIT_CARD`
- `BANK_TRANSFER`
- `NET_BANKING`
- `UPI`
- `WALLET`

**Valid Payment Status:**
- `PENDING` - Payment initiated
- `PROCESSING` - Payment being processed
- `COMPLETED` - Payment successful
- `FAILED` - Payment failed
- `REFUNDED` - Payment refunded

**Note:** Order must be in `CONFIRMED` status before payment can be processed.

---

## Logistics APIs

### Get All Logistics
```
GET /logistics
```

**Response:**
```json
[
  {
    "id": 1,
    "trackingNumber": "TRK-ABC123",
    "status": "IN_TRANSIT",
    "carrier": "BlueDart Express",
    "vehicleNumber": "MH-01-AB-1234",
    "driverName": "Rajesh Kumar",
    "driverPhone": "+91-9876543230",
    "dispatchDate": "2025-11-09T12:00:00",
    "estimatedDeliveryDate": "2025-11-12T12:00:00",
    "currentLocation": "En route to destination"
  }
]
```

### Get Logistics by Order ID
```
GET /logistics/order/{orderId}
```

### Track Shipment
```
GET /logistics/track/{trackingNumber}
```

### Create Logistics Entry
```
POST /logistics
```

**Request Body:**
```json
{
  "orderId": 1,
  "carrier": "BlueDart Express",
  "vehicleNumber": "MH-01-AB-1234",
  "driverName": "Rajesh Kumar",
  "driverPhone": "+91-9876543230"
}
```

**Note:** Order must be in `PAID` status before logistics can be created.

### Update Logistics Status
```
PUT /logistics/{id}/status
```

**Request Body:**
```json
{
  "status": "IN_TRANSIT",
  "currentLocation": "Mumbai Distribution Center"
}
```

**Valid Logistics Status:**
- `PENDING` - Shipment created but not picked up
- `PICKED_UP` - Package picked up from wholesaler
- `IN_TRANSIT` - Package in transit
- `OUT_FOR_DELIVERY` - Package out for final delivery
- `DELIVERED` - Package delivered to retailer
- `RETURNED` - Package returned
- `CANCELLED` - Shipment cancelled

---

## Complete Order Flow Example

### Step 1: Create Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "retailerId": 1,
    "wholesalerId": 1,
    "items": [
      {"productId": 1, "quantity": 50},
      {"productId": 2, "quantity": 30}
    ]
  }'
```

### Step 2: Confirm Order
```bash
curl -X PUT http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "CONFIRMED"}'
```

### Step 3: Process Payment
```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "paymentMethod": "BANK_TRANSFER"
  }'
```

### Step 4: Create Logistics
```bash
curl -X POST http://localhost:8080/api/logistics \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "carrier": "BlueDart Express",
    "vehicleNumber": "MH-01-AB-1234",
    "driverName": "Rajesh Kumar",
    "driverPhone": "+91-9876543230"
  }'
```

### Step 5: Update Logistics Status
```bash
curl -X PUT http://localhost:8080/api/logistics/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "IN_TRANSIT",
    "currentLocation": "Mumbai Hub"
  }'
```

---

## Error Responses

All endpoints return standard HTTP status codes:

- `200 OK` - Request successful
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

**Error Response Format:**
```json
{
  "timestamp": "2025-11-09T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Insufficient stock for product: Paracetamol 500mg",
  "path": "/api/orders"
}
```

---

## Business Rules

1. **Stock Management**
   - Stock is reduced when order status changes to `CONFIRMED`
   - Negative stock is not allowed

2. **Order Processing**
   - Orders must be confirmed before payment
   - Payment required before logistics creation

3. **Payment Processing**
   - One payment per order
   - Order status automatically updated to `PAID` on successful payment

4. **Logistics**
   - Logistics created after payment completion
   - Updating logistics to `DELIVERED` automatically updates order status

---

## Testing Tips

1. Use the H2 Console to view database state: http://localhost:8080/h2-console
2. The application creates sample data on startup
3. Check application logs for detailed information
4. Use browser DevTools Network tab to inspect API calls from the dashboard
