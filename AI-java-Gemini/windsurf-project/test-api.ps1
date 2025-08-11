# Test script for Spring AI Application
Write-Host "Testing Spring AI Application..." -ForegroundColor Green

# Test 1: Check if application is running
Write-Host "`n1. Testing Application Status..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/status" -Method GET
    Write-Host "✅ Application is running!" -ForegroundColor Green
    Write-Host "Status Response: $($response.Content)" -ForegroundColor Cyan
} catch {
    Write-Host "❌ Application is not running or not accessible" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}

# Test 2: Check available models
Write-Host "`n2. Testing Available Models..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/ai/models" -Method GET
    Write-Host "✅ Models endpoint working!" -ForegroundColor Green
    Write-Host "Models Response: $($response.Content)" -ForegroundColor Cyan
} catch {
    Write-Host "❌ Models endpoint failed" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 3: Test AI Chat
Write-Host "`n3. Testing AI Chat..." -ForegroundColor Yellow
try {
    $body = @{
        message = "Hello! Please respond with 'AI is working' if you can understand this."
    } | ConvertTo-Json
    
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/ai/chat" -Method POST -Body $body -ContentType "application/json"
    Write-Host "✅ AI Chat endpoint working!" -ForegroundColor Green
    Write-Host "Chat Response: $($response.Content)" -ForegroundColor Cyan
} catch {
    Write-Host "❌ AI Chat endpoint failed" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 4: Test Web Interface
Write-Host "`n4. Testing Web Interface..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080" -Method GET
    if ($response.StatusCode -eq 200) {
        Write-Host "✅ Web interface is accessible!" -ForegroundColor Green
        Write-Host "You can access the web UI at: http://localhost:8080" -ForegroundColor Cyan
    }
} catch {
    Write-Host "❌ Web interface failed" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n🎉 Testing Complete!" -ForegroundColor Green
Write-Host "Open your browser and go to: http://localhost:8080" -ForegroundColor Yellow
