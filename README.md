# MVVM - Part 1 (Foundation)

## Goal

Understand:
- Why MVVM exists
- Responsibilities of each layer
- Data flow
- Project structure
- Where logic should reside

---

# Problem Before MVVM

A common beginner mistake is putting everything inside `Activity` or `Fragment`.

**Example responsibilities handled by Activity:**
- API Calls
- Business Logic
- Data Manipulation
- Error Handling
- UI Rendering

**Problems:**
- Difficult to maintain
- Difficult to test
- Difficult to scale
- Large Activity/Fragment classes

---

# What MVVM Solves

MVVM separates responsibilities into independent layers.

```text
View ↓ ViewModel ↓ Repository ↓ Data Source
```

**Benefits:**
- Better code organization
- Easier testing
- Easier maintenance
- Better scalability

---

# Core Principle

Remember:
- **View** asks.
- **ViewModel** decides.
- **Repository** provides.

---

# MVVM Layers

## View

**Examples:**
- Activity
- Fragment
- Compose Screen

**Responsibilities:**
- Show UI
- Observe data
- Handle user interaction

**Should NOT:**
- Call APIs
- Access database
- Contain business logic

---

## ViewModel

**Responsibilities:**
- Manage screen state
- Call repository
- Prepare data for UI
- Expose observable state

**Should NOT:**
- Know about RecyclerView
- Access UI elements directly
- Handle navigation framework code

> Think of ViewModel as: **"The brain of a screen."**

---

## Repository

**Responsibilities:**
- Provide data

**Data may come from:**
- API
- Room Database
- Cache
- File System

Repository hides data source details from ViewModel.

> Think of Repository as: **"The data manager."**

---

# Basic Project Structure

```text
com.example.mvvm
├── ui
│   └── user
│       ├── UserActivity
│       └── UserViewModel
├── repository
│   └── UserRepository
├── model
│   └── User
└── utils
```

---

# File Creation Order

## 1. Model

Example:
```kotlin
data class User(
    val id: Int,
    val name: String
)
```
**Why first?** Everything depends on data.

---

## 2. Repository

Example:
```kotlin
class UserRepository {
    fun getUsers(): List<User> {
        return listOf(
            User(1, "Saurabh Singh"),
            User(2, "Gaurav Singh")
        )
    }
}
```
**Why second?** Repository provides data.

---

## 3. ViewModel

Example:
```kotlin
class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>>
        get() = _users

    fun loadUsers() {
        _users.value = repository.getUsers()
    }
}
```
**Why third?** ViewModel depends on Repository.

---

## 4. View

Example:
```kotlin
class UserActivity : ComponentActivity() {
    private lateinit var viewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[UserViewModel::class.java]
        observeUsers()
        viewModel.loadUsers()
    }

    private fun observeUsers() {
        viewModel.users.observe(this) { users ->
            users.forEach {
                Log.d("USER", it.name)
            }
        }
    }
}
```
**Why last?** UI depends on everything above it.

---

# Data Flow

```text
Activity/Fragment Created 
          ↓ 
viewModel.loadUsers()            
          ↓ 
Repository.getUsers()            
          ↓ 
     Return Data 
          ↓ 
   Update LiveData 
          ↓ 
  Observer Triggered 
          ↓ 
      UI Updated
```

This flow is the most important MVVM interview concept.

---

# Where Should Logic Go?

## UI Formatting Logic
**Examples:**
- Sort users by name
- Filter active users
- Format date
- Format currency

**Place:** ViewModel

**Example:**
```kotlin
val sortedUsers = repository.getUsers().sortedBy { it.name }
```
**Reason:** ViewModel prepares data for the screen.

---

## Data Source Logic
**Examples:**
- API call
- Room fetch
- Cache handling
- Offline support

**Place:** Repository

**Example:**
```kotlin
fun getUsers(): List<User> {
    val cache = database.getUsers()
    if (cache.isNotEmpty()) return cache
    
    val apiUsers = api.getUsers()
    database.saveUsers(apiUsers)
    return apiUsers
}
```
**Reason:** Repository owns data retrieval.

---

## Business Rules
**Examples:**
- Discount calculation
- Premium user access
- Eligibility checks
- Validation rules

**In simple MVVM:** Place in ViewModel

**Example:**
```kotlin
val eligibleUsers = repository.getUsers().filter { it.age > 18 }
```
**Note:** As projects grow, business rules are moved into a **Domain Layer** (Clean Architecture).

---

# Scaling Mental Model

Ask yourself:

### 1. Is it UI-related?
- Sorting
- Filtering
- Formatting
**→ ViewModel**

### 2. Is it Data Source-related?
- API
- Room
- Cache
**→ Repository**

### 3. Is it a Business Rule?
- Discount
- Validation
- Permissions
**→ ViewModel (for now) / Domain Layer (later)**

---

# Interview Questions

### Why do we need ViewModel?
**Answer:** ViewModel survives configuration changes, separates business logic from UI, improves testability, and acts as a bridge between View and Repository.

### Why do we need Repository?
**Answer:** Repository abstracts data sources and provides a single point of access for data, making the ViewModel independent of where data comes from.

### Where should sorting happen?
**Answer:** If sorting is only required for UI presentation, it belongs in the ViewModel. If it is part of data retrieval or shared business logic, it should be moved to a lower layer such as Repository or Domain Layer.

---

# Memory Tricks

- **View** should not think.
- **ViewModel** should think.
- **Repository** should know.

---

# Current MVVM Scope

Covered:
- ✅ MVVM Basics
- ✅ View
- ✅ ViewModel
- ✅ Repository
- ✅ Data Flow
- ✅ Project Structure
- ✅ Responsibilities
- ✅ Scaling Concepts
- ✅ Interview Foundations

**Not Covered Yet:**
- ❌ LiveData (Deep Dive)
- ❌ State Management
- ❌ Coroutines
- ❌ StateFlow
- ❌ Hilt
- ❌ Clean Architecture
- ❌ Retrofit
- ❌ Room
