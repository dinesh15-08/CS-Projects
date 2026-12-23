#include <iostream>
#include <string>

using namespace std;

// Structure to represent a single game item
struct Item {
    int id;
    string name;
    string category; // e.g., Weapon, Potion, Armor
    int value;       // Gold value or power level
};

// Function prototypes
void resizeArray(Item*& inventory, int& capacity, int count);
void addItem(Item*& inventory, int& count, int& capacity);
void displayInventory(Item* inventory, int count);
void searchItem(Item* inventory, int count);
void sortItemsByValue(Item* inventory, int count);
void removeItem(Item*& inventory, int& count);

int main() {
    int capacity = 2; // Start small (2) to easily demonstrate dynamic resizing
    int count = 0;    // Current number of items in inventory

    // Dynamically allocate initial array
    Item* inventory = new Item[capacity];

    int choice;

    do {
        cout << "\n====================================\n";
        cout << "      GAME INVENTORY MANAGER        \n";
        cout << "====================================\n";
        cout << "1. Add Item\n";
        cout << "2. Display All Items\n";
        cout << "3. Search Item by Name\n";
        cout << "4. Sort Items by Value \n";
        cout << "5. Remove Item by ID\n";
        cout << "0. Exit\n";
        cout << "------------------------------------\n";
        cout << "Enter your choice: ";
        cin >> choice;

        // Basic input validation in case user types letters instead of numbers
        if (cin.fail()) {
            cin.clear();
            cin.ignore(1000, '\n');
            cout << "[Error] Invalid input. Please enter a number.\n";
            choice = -1;
            continue;
        }

        switch (choice) {
            case 1:
                addItem(inventory, count, capacity);
                break;
            case 2:
                displayInventory(inventory, count);
                break;
            case 3:
                searchItem(inventory, count);
                break;
            case 4:
                sortItemsByValue(inventory, count);
                break;
            case 5:
                removeItem(inventory, count);
                break;
            case 0:
                cout << "Exiting program. Goodbye!\n";
                break;
            default:
                cout << "[Error] Invalid menu option. Try again.\n";
        }
    } while (choice != 0);

    // Free dynamically allocated memory before exiting
    delete[] inventory;
    inventory = nullptr;

    return 0;
}

// Doubles the capacity of the dynamic array when it becomes full
void resizeArray(Item*& inventory, int& capacity, int count) {
    int newCapacity = capacity * 2;
    Item* temp = new Item[newCapacity]; // Allocate larger array

    // Copy existing items into the new array
    for (int i = 0; i < count; i++) {
        temp[i] = inventory[i];
    }

    delete[] inventory;      // Free old memory to prevent memory leaks
    inventory = temp;        // Point inventory to the new array
    capacity = newCapacity;  // Update capacity

    cout << "[System] Inventory full! Capacity automatically expanded to " << capacity << ".\n";
}

// 1. ADD OPERATION
void addItem(Item*& inventory, int& count, int& capacity) {
    // Edge Case: Array is full -> trigger dynamic resize
    if (count == capacity) {
        resizeArray(inventory, capacity, count);
    }

    Item newItem;
    cout << "\n--- Add New Item ---\n";
    cout << "Enter Item ID (number): ";
    cin >> newItem.id;
    cin.ignore(); // Clear newline from input buffer before getline

    cout << "Enter Item Name: ";
    getline(cin, newItem.name);

    cout << "Enter Category (Weapon/Potion/Armor): ";
    getline(cin, newItem.category);

    cout << "Enter Value (Gold): ";
    cin >> newItem.value;

    inventory[count] = newItem;
    count++;

    cout << "[Success] '" << newItem.name << "' added to inventory!\n";
}

// 2. DISPLAY / TRAVERSAL OPERATION
void displayInventory(Item* inventory, int count) {
    cout << "\n--- Current Inventory (" << count << " items) ---\n";

    // Edge Case: Empty inventory
    if (count == 0) {
        cout << "[Info] Inventory is currently empty.\n";
        return;
    }

    for (int i = 0; i < count; i++) {
        cout << "ID: " << inventory[i].id
             << " | Name: " << inventory[i].name
             << " | Category: " << inventory[i].category
             << " | Value: " << inventory[i].value << " gold\n";
    }
}

// 3. SEARCH OPERATION (Linear Search)
void searchItem(Item* inventory, int count) {
    // Edge Case: Empty inventory
    if (count == 0) {
        cout << "\n[Info] Cannot search. Inventory is empty.\n";
        return;
    }

    cin.ignore();
    string targetName;
    cout << "\nEnter item name to search: ";
    getline(cin, targetName);

    bool found = false;
    for (int i = 0; i < count; i++) {
        if (inventory[i].name == targetName) {
            cout << "[Found] ID: " << inventory[i].id
                 << " | Name: " << inventory[i].name
                 << " | Category: " << inventory[i].category
                 << " | Value: " << inventory[i].value << " gold\n";
            found = true;
            break; // Stop after finding the first match
        }
    }

    // Edge Case: Item not found
    if (!found) {
        cout << "[Not Found] No item named '" << targetName << "' exists in inventory.\n";
    }
}

// 4. SORT OPERATION (Bubble Sort - Ascending by Value)
void sortItemsByValue(Item* inventory, int count) {
    // Edge Case: Empty or single-item inventory
    if (count < 2) {
        cout << "\n[Info] Not enough items to sort.\n";
        return;
    }

    for (int i = 0; i < count - 1; i++) {
        for (int j = 0; j < count - i - 1; j++) {
            if (inventory[j].value > inventory[j + 1].value) {
                // Swap elements
                Item temp = inventory[j];
                inventory[j] = inventory[j + 1];
                inventory[j + 1] = temp;
            }
        }
    }

    cout << "\n[Success] Inventory sorted by value (lowest to highest)!\n";
    displayInventory(inventory, count);
}

// 5. REMOVE OPERATION (Shift elements left)
void removeItem(Item*& inventory, int& count) {
    // Edge Case: Empty inventory
    if (count == 0) {
        cout << "\n[Info] Cannot remove. Inventory is empty.\n";
        return;
    }

    int targetId;
    cout << "\nEnter Item ID to remove: ";
    cin >> targetId;

    int foundIndex = -1;
    for (int i = 0; i < count; i++) {
        if (inventory[i].id == targetId) {
            foundIndex = i;
            break;
        }
    }

    // Edge Case: Item not found
    if (foundIndex == -1) {
        cout << "[Not Found] Item with ID " << targetId << " does not exist.\n";
        return;
    }

    string removedName = inventory[foundIndex].name;

    // Shift remaining elements one position to the left
    for (int i = foundIndex; i < count - 1; i++) {
        inventory[i] = inventory[i + 1];
    }

    count--;
    cout << "[Success] Removed '" << removedName << "' from inventory.\n";
}