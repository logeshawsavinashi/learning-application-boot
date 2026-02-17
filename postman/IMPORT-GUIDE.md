# 🚀 Quick Import Guide - Postman Collection

## Step-by-Step Import Instructions

### 📥 Step 1: Open Postman

1. Launch **Postman** desktop application
   - Or visit: https://web.postman.co/ (web version)

### 📁 Step 2: Import Collection

1. Click **Import** button (top-left corner)
2. You have 3 options:

#### Option A: Drag & Drop (Easiest)
- Drag both files into the import window:
  - `Learning-Management-System.postman_collection.json`
  - `LMS-Local-Environment.postman_environment.json`

#### Option B: File Upload
- Click **Upload Files**
- Select both JSON files
- Click **Open**

#### Option C: Folder Import
- Click **Folder** tab
- Select the `postman` folder
- Both files will be imported

3. Click **Import** button
4. Wait for import to complete

### ✅ Step 3: Verify Import

You should now see:
- **Left Sidebar:** "Learning Management System - Microservices" collection
- **Top Right:** Environment dropdown showing "Learning Management System - Local"

### 🌍 Step 4: Select Environment

1. Click environment dropdown (top-right corner)
2. Select **"Learning Management System - Local"**
3. The environment is now active (shown with checkmark)

### 🎯 Step 5: Test Your First Request

1. Expand the collection in left sidebar
2. Navigate to: `1. User Service > Authentication > Login`
3. Click on **Login** request
4. Click **Send** button
5. You should see response (if services are running)

---

## 🎊 You're Ready!

Your Postman collection is now imported and ready to use!

### What You Have:

✅ **80+ API requests** organized by service  
✅ **Automatic JWT token management**  
✅ **Environment variables** configured  
✅ **Complete workflows** ready to run  
✅ **Test scripts** for validation  

---

## 🏃 Quick Start Testing

### Test the Login (No Auth Required)

1. Go to: `1. User Service > Authentication > Login`
2. Change username in body to: `john_creator`
3. Change password to: `Creator@123`
4. Click **Send**
5. ✅ You should get a JWT token!

### Run Complete Workflow

1. Right-click on: `Complete Workflows > 1. Content Creator Workflow`
2. Select **Run Folder**
3. Click **Run Learning Management System**
4. Watch all requests execute automatically!

---

## 📖 Need More Help?

See the complete documentation:
- **postman/README.md** - Full collection documentation
- **API-GUIDE.md** - Detailed API testing guide
- **CREATED-USERS.md** - Pre-created test users

---

## 🔧 Troubleshooting Import

### Problem: Import button is grayed out
**Solution:** Make sure Postman is fully loaded

### Problem: Files not showing up
**Solution:** 
- Check file extensions are `.json`
- Try Option B (File Upload) instead

### Problem: Environment not showing
**Solution:**
- Click **Environments** in left sidebar
- Look for "Learning Management System - Local"
- Click to activate

### Problem: Collection appears empty
**Solution:**
- Refresh Postman
- Re-import the collection file
- Check if folders are collapsed (click to expand)

---

## 🎯 Next Steps

1. ✅ Import collection (you just did this!)
2. ✅ Select environment
3. 🎯 Make sure services are running: `.\check-services.ps1`
4. 🎯 Read **postman/README.md** for detailed usage
5. 🎯 Start testing APIs!

---

**Happy Testing!** 🚀
