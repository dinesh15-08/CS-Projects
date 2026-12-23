# DCS2103 Assignment 1
# Burger Shop POS System

# Function to display burger menu
def display_items():
    print("\nItems to order:")
    print("1. plain chicken RM4.00")
    print("2. chicken special RM5.00")
    print("3. double chicken RM6.50")
    print("4. double chicken special RM7.50")
    print("5. plain beef RM4.50")
    print("6. beef special RM5.50")
    print("7. double beef RM7.50")
    print("8. double beef special RM8.50")


# Function to process order
def process_order(choice, qty):
    global bun, chicken_patty, beef_patty, egg
    global total_sales
    global qty_sold, sales_amount

    # Item details
    price = [4.00, 5.00, 6.50, 7.50,
             4.50, 5.50, 7.50, 8.50]

    bun_need = [1, 1, 1, 1,
                1, 1, 1, 1]

    chicken_need = [1, 1, 2, 2,
                    0, 0, 0, 0]

    beef_need = [0, 0, 0, 0,
                 1, 1, 2, 2]

    egg_need = [0, 1, 0, 1,
                0, 1, 0, 1]

    index = choice - 1

    # Calculate required materials
    need_bun = bun_need[index] * qty
    need_chicken = chicken_need[index] * qty
    need_beef = beef_need[index] * qty
    need_egg = egg_need[index] * qty

    # Validation
    if (bun >= need_bun and
        chicken_patty >= need_chicken and
        beef_patty >= need_beef and
        egg >= need_egg):

        # Deduct stock
        bun -= need_bun
        chicken_patty -= need_chicken
        beef_patty -= need_beef
        egg -= need_egg

        # Update sales
        subtotal = price[index] * qty
        qty_sold[index] += qty
        sales_amount[index] += subtotal
        total_sales += subtotal

        return subtotal

    else:
        print("\nNot enough material to prepare the order.")
        print("Order is cancelled.")
        return 0


# Function to display sales and stock
def display_sales_stock():
    item_names = [
        "plain chicken",
        "chicken special",
        "double chicken",
        "double chicken special",
        "plain beef",
        "beef special",
        "double beef",
        "double beef special"
    ]

    print("\nSales:")
    print("----------------------------------------------------------------")
    print(f"{'Items':<30}{'Quantity sold':>15}{'Subtotal':>15}")
    print("----------------------------------------------------------------")

    for i in range(8):
        print(f"{item_names[i]:<30}{qty_sold[i]:>15}{sales_amount[i]:>15.2f}")

    print("----------------------------------------------------------------")
    print(f"{'Total':<45}{total_sales:>15.2f}")
    print("========================================")

    print("\nRaw material left:")
    print("---------------------------------")
    print(f"{'Material':<20}{'Qty':>5}")
    print("---------------------------------")
    print(f"{'Bun':<20}{bun:>5}")
    print(f"{'Chicken patty':<20}{chicken_patty:>5}")
    print(f"{'Beef patty':<20}{beef_patty:>5}")
    print(f"{'Egg':<20}{egg:>5}")
    print("====================")


# Main Program
print("*****Sammy Burger Shop*****")

print("\nEnter the material for:")
bun = int(input("Bun -> "))
chicken_patty = int(input("Chicken patty -> "))
beef_patty = int(input("Beef patty -> "))
egg = int(input("Egg -> "))

# Sales tracking
qty_sold = [0] * 8
sales_amount = [0] * 8
total_sales = 0

# Main menu loop
while True:

    print("\nMenu:")
    print("1. Order")
    print("2. Check sales and stock")
    print("3. End the day")

    menu = int(input("Enter selection (1-3): "))

    if menu == 1:

        customer_total = 0

        while True:

            display_items()

            choice = int(input("\nEnter selection (1-8, 0 to end): "))

            if choice == 0:
                break

            elif choice < 1 or choice > 8:
                print("Invalid selection.")

            else:
                qty = int(input("How many: "))

                subtotal = process_order(choice, qty)
                customer_total += subtotal

        print(f"\nThe total is RM {customer_total:.2f}")

    elif menu == 2:
        display_sales_stock()

    elif menu == 3:
        print("\nThank you for using the system.")
        break

    else:
        print("Invalid selection.")