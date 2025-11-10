@echo off
echo ========================================
echo  Medicine Data Loader
echo ========================================
echo.
echo This will import medicines from indian_medicine_data.json
echo Make sure the file is in the project root directory
echo.
pause

echo.
echo Starting import...
echo.

mvnw spring-boot:run -Dspring-boot.run.profiles=load-medicines

echo.
echo ========================================
echo Import process completed!
echo ========================================
pause
