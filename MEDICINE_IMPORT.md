# Medicine Data Import Instructions

## Prerequisites
1. Make sure the application has been run at least once to create wholesalers in the database
2. Place the `indian_medicine_data.json` file in the project root directory (c:\Projects\marketplace\)

## How to Import Medicine Data

### Option 1: Using the Batch File (Recommended)
1. Double-click `load-medicines.bat`
2. Press any key to start the import
3. Wait for the process to complete (it will import up to 2000 medicines)
4. Press any key to close when done

### Option 2: Using Maven Command
Open terminal in the project directory and run:
```bash
mvnw spring-boot:run -Dspring-boot.run.profiles=load-medicines
```

### Option 3: Using PowerShell
```powershell
cd c:\Projects\marketplace
.\mvnw spring-boot:run -D"spring-boot.run.profiles=load-medicines"
```

## What Gets Imported
- **Maximum**: 2000 medicines (configurable in MedicineDataLoader.java)
- **Skips**: Discontinued medicines
- **Assigns**: Random stock levels (50-500 units)
- **Distributes**: Products across existing wholesalers
- **Generates**: Unique SKUs (MED-000001, MED-000002, etc.)
- **Categorizes**: Automatically assigns categories based on medicine type

## Categories
The system automatically assigns medicines to these categories:
- Antibiotics
- Pain Relief
- Vitamins & Supplements
- Diabetes
- Cardiovascular
- Gastro
- Respiratory
- Allergy
- General Medicine

## Progress
The import process will show:
- Progress updates every 100 medicines
- Final summary with:
  - Total processed
  - Successfully imported
  - Skipped (discontinued/duplicates)
  - Errors (if any)

## After Import
1. Start your application normally using `run.bat`
2. Visit the Wholesaler Dashboard to see imported medicines
3. The medicines will be distributed among existing wholesalers

## Troubleshooting
- **"No wholesalers found"**: Run the application normally first to create wholesalers
- **"File not found"**: Make sure `indian_medicine_data.json` is in the project root
- **Duplicate SKU errors**: The system will skip duplicates automatically

## Adjusting Import Limit
To import more or fewer medicines, edit `MedicineDataLoader.java`:
```java
final int MAX_MEDICINES = 2000; // Change this number
```
