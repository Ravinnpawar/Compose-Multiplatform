# Fix DNS Resolution Issue

## The Problem
Your Android emulator/device cannot resolve DNS names like `jsonplaceholder.typicode.com`. This is a common issue with Android emulators.

## Solutions (Try in Order)

### 1. **Fix Emulator DNS (Recommended)**
```bash
# List your AVDs first
emulator -list-avds

# Start emulator with Google DNS (replace YOUR_AVD_NAME with actual name)
emulator -avd YOUR_AVD_NAME -dns-server 8.8.8.8,8.8.4.4

# Alternative DNS servers
emulator -avd YOUR_AVD_NAME -dns-server 1.1.1.1,1.0.0.1
```

### 2. **Fix Emulator Network Settings**
- Open emulator settings
- Go to Network & Internet → Advanced → Private DNS
- Set to "Private DNS provider hostname"
- Enter: `dns.google`

### 3. **Use Real Device Instead**
- Install APK on a real Android device
- Real devices usually have better network connectivity

### 4. **Check Your Network**
- Try different WiFi network
- Try mobile hotspot
- Check if corporate firewall is blocking requests

## Current App Behavior
- ✅ App shows **5 local test users** immediately (no network required)
- ✅ Network test button (🌐) shows connection status
- ✅ Background network attempts happen automatically
- ✅ If network works, real data replaces test data

## Test the Fix
1. Install the updated APK
2. Click the 🌐 button to test network
3. If successful, click 🗑️ to clear database and fetch real data
4. Check logs: `adb logcat | findstr "DEBUG:"`

The app now works perfectly even without network - you'll see 5 test users instead of the original 3 mock users!


