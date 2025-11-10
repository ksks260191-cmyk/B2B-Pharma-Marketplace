# Quick Start Guide - Pharma B2B Marketplace

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Any modern web browser

### Running the Application

1. **Navigate to project directory:**
   ```bash
   cd c:\Projects\marketplace
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application:**
   - Main Dashboard: http://localhost:8080
   - H2 Database Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:pharmadb`
     - Username: `sa`
     - Password: (leave empty)

## 📋 Application Flow

### 1. Wholesaler Stock Management
- Wholesalers maintain product inventory
- Track stock counts in real-time
- Products include: medicines, supplements, medical supplies

### 2. Retailer Order Placement
- Retailers browse available products
- Create purchase orders with multiple items
- Orders go through status flow: PENDING → CONFIRMED → PAID → SHIPPED → DELIVERED

### 3. Payment Processing
- Payments processed after order confirmation
- Multiple payment methods supported
- Automatic order status updates on successful payment

### 4. Logistics Flow
- Logistics created automatically after payment
- Track shipments with unique tracking numbers
- Real-time status updates with location tracking

## 🔧 API Testing with cURL

### Get All Products
```bash
curl http://localhost:8080/api/products
```

### Get All Orders
```bash
curl http://localhost:8080/api/orders
```

### Create a New Order
```bash
curl -X POST http://localhost:8080/api/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"retailerId\":1,\"wholesalerId\":1,\"items\":[{\"productId\":1,\"quantity\":10}]}"
```

### Update Order Status
```bash
curl -X PUT http://localhost:8080/api/orders/1/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\":\"CONFIRMED\"}"
```

### Process Payment
```bash
curl -X POST http://localhost:8080/api/payments ^
  -H "Content-Type: application/json" ^
  -d "{\"orderId\":1,\"paymentMethod\":\"BANK_TRANSFER\"}"
```

### Create Logistics
```bash
curl -X POST http://localhost:8080/api/logistics ^
  -H "Content-Type: application/json" ^
  -d "{\"orderId\":1,\"carrier\":\"BlueDart\",\"vehicleNumber\":\"MH-01-1234\",\"driverName\":\"John Doe\",\"driverPhone\":\"+91-9876543210\"}"
```

### Track Shipment
```bash
curl http://localhost:8080/api/logistics/track/TRK-XXXXXXXXXX
```

## 📊 Sample Data

The application automatically creates:
- **2 Wholesalers**: MediSupply Wholesale, HealthCare Distributors
- **2 Retailers**: City Pharmacy, Wellness Medical Store
- **5 Products**: Various medicines and supplements
- **2 Sample Orders**: With complete payment and logistics flow

## 🎯 Key Features

1. **Stock Management**
   - Real-time inventory tracking
   - Automatic stock updates on order confirmation
   - Low stock alerts

2. **Order Management**
   - Multi-item orders
   - Order status tracking
   - Order history

3. **Payment Processing**
   - Multiple payment methods
   - Transaction tracking
   - Payment status monitoring

4. **Logistics Tracking**
   - Unique tracking numbers
   - Real-time status updates
   - Estimated delivery dates
   - Driver and vehicle information

## 🎨 Dashboard Features

- **Real-time Statistics**: Product count, order count, payment totals
- **Interactive Tables**: View all products, orders, payments, and logistics
- **Status Indicators**: Color-coded status badges
- **Responsive Design**: Works on desktop and mobile devices

## 🔍 Database Schema

The application uses the following main entities:
- `Wholesaler` - Pharma distributors
- `Retailer` - Pharmacy stores
- `Product` - Medicine/supplement inventory
- `Order` - Purchase orders with items
- `Payment` - Payment transactions
- `Logistics` - Shipment tracking

## 📝 Notes

- The H2 database is in-memory and resets on application restart
- All data is sample/demo data for testing purposes
- Payment processing is simulated (always succeeds)
- For production use, configure a persistent database like PostgreSQL or MySQL

## 🆘 Troubleshooting

**Port already in use?**
- Change the port in `application.properties`: `server.port=8081`

**Maven build fails?**
- Ensure Java 17+ is installed: `java -version`
- Clean and rebuild: `mvn clean install`

**Database errors?**
- Check H2 console for database state
- Restart the application to reset the database

## 🎉 Success!

If you see the dashboard at http://localhost:8080 with sample data loaded, you're all set! Explore the different tabs to see the complete B2B marketplace flow in action.
