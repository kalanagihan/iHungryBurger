import java.util.*;

class iHungryBurger{
    //===Constants===
    public final static double UNIT_PRICE = 500;
    public final static int PREPARING = 0;
    public final static int DELIVERED = 1;
    public final static int CANCEL = 2;

    //===Global arrays (data stores)===
    public static String[] orderId = new String[0];        
    public static int[] orderQty = new int[0];             
    public static int[] status = new int[0];               
    public static int[] orIdOfCus = new int[0];           

    public static int[] cusId = new int[0];                
    public static String[] cusName = new String[0];        
    public static int[] quantity = new int[0];             

    public static void main(String[] args){ 
		mainMenu(); 
		}

    //===Menu===
    public static void mainMenu(){
        Scanner input = new Scanner(System.in);
        System.out.println("------------------------------------------------------");
        System.out.println("|                 iHungry Burger                     |");
        System.out.println("------------------------------------------------------\n");
        System.out.println("[1] Place Order \t\t[2] Search Order");
        System.out.println("[3] View Orders \t\t[4] Update Order");
        System.out.println("[5] Exit\n");
        System.out.print("Enter an option to continue > ");
        int op = input.nextInt();
        switch(op){
            case 1: clearConsole(); placeOrder(); break;
            case 2: clearConsole(); searchOrder(); break;
            case 3: clearConsole(); viewOrders(); break;
            case 4: clearConsole(); updateOrderDetails(); break;
            case 5: exit(); break;
            default: clearConsole(); mainMenu(); break;
        }
    }

    //===Place Order===
    public static void placeOrder(){
        Scanner input = new Scanner(System.in);
        PO:while (true){
            System.out.println("------------------------------------------------------");
            System.out.println("|                    PLACE ORDER                      |");
            System.out.println("------------------------------------------------------\n");
            String orId = generateOrderId();
            System.out.println("ORDER ID - " + orId);
            System.out.println("=================\n\n");

            L1:while (true){
                System.out.print("Enter Customer ID (phone no.): ");
                String phone = input.next();

                if(validatePhoneNo(phone)){
                    int phoneNo = Integer.parseInt(phone);
                    if(isCustomer(phoneNo)){ //Existing customer
                        int index = searchIndex(phoneNo);
                        System.out.println("Customer Name : " +cusName[index]);
                        System.out.print("Enter Burger Quantity - : ");
                        int qty = input.nextInt();
                        double total = qty * UNIT_PRICE;
                        System.out.println("Total value - " + total);
                        int decision = confirmOrder();
                        switch (decision){
                            case 1://confirm
                                addOrderId(orId);
                                addOrIdAndCusIdRelation(phoneNo);
                                addOrderQty(qty);
                                quantity[index] =quantity[index] + qty;//track per-customer total
                                addNewStatus();
                                System.out.println("\nYour order is entered to the system successfully\n");
                                L2:while(true){
                                    int serviceDeci = anotherService();
                                    switch (serviceDeci){
                                        case 1: clearConsole(); continue PO;
                                        case 2: clearConsole(); mainMenu();return;
                                        default: System.out.println("Invalid input, enter valid input");continue L2;
                                    }
                                }
                            case 2: //cancel at confirmation step
                                L3:while(true){
                                    int serviceDeci = anotherService();
                                    switch (serviceDeci) {
                                        case 1: clearConsole(); continue PO;
                                        case 2: clearConsole(); mainMenu(); return;
                                        default: System.out.println("Invalid input, enter valid input"); continue L3;
                                    }
                                }
                            default:
                                System.out.println("Invalid choice. Try again.");
                                continue L1;
                        }
                    }else{//New customer
                        System.out.print("Customer Name : ");
                        String name = input.next();
                        System.out.print("Enter Burger Quantity - : ");
                        int qty = input.nextInt();
                        double total = qty * UNIT_PRICE;
                        System.out.println("Total value - " + total);
                        int decision = confirmOrder();
                        switch (decision){
                            case 1:
                                addOrderId(orId);
                                addOrIdAndCusIdRelation(phoneNo);
                                addOrderQty(qty);
                                addNewCustomerId(phoneNo);
                                addNewQuantity(qty);
                                addNewCustomerName(name);
                                addNewStatus();
                                System.out.println("\nYour order is entered to the system successfully\n");
                                L4:while(true){
                                    int serviceDeci =anotherService();
                                    switch (serviceDeci){
                                        case 1: clearConsole(); continue PO;
                                        case 2: clearConsole(); mainMenu(); return;
                                        default: System.out.println("Invalid input, enter valid input"); continue L4;
                                    }
                                }
                            case 2:
                                L5:while(true){
                                    int serviceDeci =anotherService();
                                    switch(serviceDeci){
                                        case 1: clearConsole(); continue PO;
                                        case 2: clearConsole(); mainMenu(); return;
                                        default: System.out.println("Invalid input, enter valid input"); continue L5;
                                    }
                                }
                            default:
                                System.out.println("Invalid choice. Try again.");
                                continue L1;
                        }
                    }
                } else {
                    System.out.println("Invalid phone number");
                    continue L1;
                }
            }
        }
    }

    //===Search Order===
    public static void searchOrder(){
        Scanner input = new Scanner(System.in);
        SO: while (true) {
            System.out.println("------------------------------------------------------");
            System.out.println("|                    SEARCH ORDER                     |");
            System.out.println("------------------------------------------------------\n");
            System.out.print("Enter order id : ");
            String orderid = input.next();
            if (isValidateOrId(orderid)) {
                int orIndex = findIndexOfOrId(orderid);
                int customerId = findOrIdOfCus(orIndex);

                for (int i = 0; i < cusId.length; i++){
                    if (cusId[i] == customerId) {
                        System.out.println("--------------------------------------------------------------------------------");
                        System.out.printf("%s %-10s %-12s %-15s %-10s %-12s %-12s %s%n",
                                "|", "OrderID", "CustomerId", "Name", "Quantity", "OrderValue", "OrderStatus", "|");
                        System.out.println("--------------------------------------------------------------------------------");

                        System.out.printf("%s %-10s %-12s %-15s %-10s %-12.2f %-12s %s%n",
                                "|",
                                orderid,
                                "0" + cusId[i],
                                cusName[i],
                                orderQty[orIndex],
                                orderQty[orIndex] * UNIT_PRICE, //show total value
                                status[orIndex] == PREPARING ? "Preparing" : status[orIndex] == DELIVERED ? "Delivered" : "Canceled",
                                "|");
                        System.out.println("--------------------------------------------------------------------------------");
                    }
                }
                L2: while (true) {
                    int serviceDeci = anotherService1();
                    switch (serviceDeci) {
                        case 1: clearConsole(); continue SO;
                        case 2: clearConsole(); mainMenu(); return;
                        default: System.out.println("Invalid input enter valid input"); continue L2;
                    }
                }
            } else {
                System.out.println("Invalid Order Id");
                continue SO;
            }
        }
    }

    //===Update Order Details===
    public static void updateOrderDetails(){
        Scanner input = new Scanner(System.in);
        UO: while (true) {
            System.out.println("------------------------------------------------------");
            System.out.println("|              UPDATE ORDER DETAILS                   |");
            System.out.println("------------------------------------------------------\n");
            System.out.print("Enter order id : ");
            String orderid = input.next();
            System.out.println();
            if (isValidateOrId(orderid)){
                int orIndex = findIndexOfOrId(orderid);
                int customerId = findOrIdOfCus(orIndex);
                if (status[orIndex] == PREPARING) {
                    for (int i = 0; i < cusId.length; i++){
                        if (cusId[i] == customerId) {
                            System.out.println("OrderId    - " + orderid);
                            System.out.println("CustomerId - 0" + cusId[i]);
                            System.out.println("Name       - " + cusName[i]);
                            System.out.println("Quantity   - " + orderQty[orIndex]);
                            System.out.println("OrderValue - " + (orderQty[orIndex] * UNIT_PRICE));
                            System.out.println(status[orIndex] == PREPARING ? "OrderStatus - Preparing"
                                    : status[orIndex] == DELIVERED ? "OrderStatus - Delivered" : "OrderStatus - Canceled");
                            System.out.println();
                            System.out.println("What do you want to update?\n");
                            System.out.println("\t(01) Quantity");
                            System.out.println("\t(02) Status\n");
                            L2: while (true) {
                                System.out.print("Enter your option - ");
                                int op = input.nextInt();
                                switch (op) {
                                    case 1: clearConsole(); updateQuantity(customerId, orderid, orIndex); return;
                                    case 2: clearConsole(); updateStatus(customerId, orderid, orIndex); return;
                                    default: System.out.println("Invalid input, try again"); continue L2;
                                }
                            }
                        }
                    }
                }else if(status[orIndex] == DELIVERED){
                    System.out.print("This order is already delivered. You cannot update this order...\n");
                    L3: while (true) {
                        int serviceDeci = anotherService2();
                        switch (serviceDeci) {
                            case 1: clearConsole(); continue UO;
                            case 2: clearConsole(); mainMenu(); return;
                            default: System.out.println("Invalid input enter valid input"); continue L3;
                        }
                    }
                }else{//CANCELLED
                    System.out.print("This order is already cancelled. You cannot update this order...\n");
                    L4: while (true) {
                        int serviceDeci = anotherService2();
                        switch (serviceDeci) {
                            case 1: clearConsole(); continue UO;
                            case 2: clearConsole(); mainMenu(); return;
                            default: System.out.println("Invalid input enter valid input"); continue L4;
                        }
                    }
                }
            }else{
                System.out.println("Invalid Order Id");
                L5: while(true){
                    int serviceDeci = anotherService2();
                    switch (serviceDeci) {
                        case 1: clearConsole(); continue UO;
                        case 2: clearConsole(); mainMenu(); return;
                        default: System.out.println("Invalid input enter valid input"); continue L5;
                    }
               }
           }
        }
    }

    //===View Orders===
    public static void viewOrders(){
        Scanner input = new Scanner(System.in);
        System.out.println("------------------------------------------------------");
        System.out.println("|                 VIEW ORDER LIST                     |");
        System.out.println("------------------------------------------------------\n");
        System.out.println("\t(01) Delivered Order");
        System.out.println("\t(02) Preparing Order");
        System.out.println("\t(03) Cancel Order");//corrected number
        System.out.print("Enter your option - ");
        int op = input.nextInt();
        switch(op){
            case 1:
                clearConsole();
                System.out.println("------------------------------------------------------");
                System.out.println("|                 DELIVERED ORDER                     |");
                System.out.println("------------------------------------------------------\n");
                printOrdersByStatus(DELIVERED);
                L1: while (true) {
                    int serviceDeci = anotherService3();
                    switch (serviceDeci) {
                        case 1: clearConsole(); mainMenu(); return;
                        case 2: exit(); return;
                        default: System.out.println("Invalid input enter valid input"); continue L1;
                    }
                }
            case 2:
                clearConsole();
                System.out.println("------------------------------------------------------");
                System.out.println("|                PREPARING ORDER                      |");
                System.out.println("------------------------------------------------------\n");
                printOrdersByStatus(PREPARING);
                L2: while (true) {
                    int serviceDeci = anotherService3();
                    switch (serviceDeci) {
                        case 1: clearConsole(); mainMenu(); return;
                        case 2: exit(); return;
                        default: System.out.println("Invalid input enter valid input"); continue L2;
                    }
                }
            case 3:
                clearConsole();
                System.out.println("------------------------------------------------------");
                System.out.println("|                    CANCEL ORDER                      |");
                System.out.println("------------------------------------------------------\n");
                printOrdersByStatus(CANCEL);
                L3: while (true) {
                    int serviceDeci = anotherService3();
                    switch (serviceDeci) {
                        case 1: clearConsole(); mainMenu(); return;
                        case 2: exit(); return;
                        default: System.out.println("Invalid input enter valid input"); continue L3;
                    }
                }
            default:
                clearConsole();
                mainMenu();
        }
    }

    //helper to print orders of a given status with correct customer mapping
    private static void printOrdersByStatus(int wantedStatus){
        boolean any = false;
        for(int i = 0; i < orderId.length; i++){
            if(status[i] == wantedStatus){
                any = true;
                int customerId = orIdOfCus[i];
                int cIdx = searchIndex(customerId);
                System.out.println("-------------------------------------------------------------------");
                System.out.printf("%s %-10s %-12s %-15s %-10s %-12s %s%n",
                        "|", "OrderID", "CustomerId", "Name", "Quantity", "OrderValue", "|");
                System.out.println("-------------------------------------------------------------------");
                System.out.printf("%s %-10s %-12s %-15s %-10s %-12.2f %s%n",
                        "|",
                        orderId[i],
                        "0" + customerId,
                        cIdx >= 0 ? cusName[cIdx] : "-",
                        orderQty[i],
                        orderQty[i] * UNIT_PRICE,
                        "|");
                System.out.println("-------------------------------------------------------------------");
            }
        }
        if(!any){
            System.out.println("No records found.\n");
        }
    }

    //===Update: Status===
    public static void updateStatus(int customerId, String orderIdVal, int orIndex) {
        Scanner input = new Scanner(System.in);
        System.out.println("Status Update");
        System.out.println("===============\n");
        System.out.println("OrderId - " + orderIdVal);
        int cIdx = searchIndex(customerId);
        if (cIdx >= 0) {
            System.out.println("CustomerId - 0" + cusId[cIdx]);
            System.out.println("Name - " + cusName[cIdx]);
        }
        System.out.println();
        System.out.println("\t(0) Preparing");
        System.out.println("\t(1) Delivered");
        System.out.println("\t(2) Cancel\n");
        System.out.print("Enter new order status - ");
        int value = input.nextInt();

        //Adjust customer aggregate quantity only when transitioning to/from CANCEL
        int oldStatus = status[orIndex];
        if(value == 0){
            status[orIndex] = PREPARING;
            if(oldStatus == CANCEL && cIdx >= 0) quantity[cIdx] += orderQty[orIndex];
        } else if(value == 1) {
            status[orIndex] = DELIVERED;
            if(oldStatus == CANCEL && cIdx >= 0) quantity[cIdx] += orderQty[orIndex];
        } else{
            status[orIndex] = CANCEL;
            if (oldStatus != CANCEL && cIdx >= 0) quantity[cIdx] -= orderQty[orIndex];
        }

        System.out.println();
        System.out.println("\tUpdate order status successfully...\n");
        System.out.println(status[orIndex] == PREPARING ? "OrderStatus - Preparing"
                : status[orIndex] == DELIVERED ? "OrderStatus - Delivered" : "OrderStatus - Canceled");
        System.out.println();
        L2: while(true){
            int serviceDeci = anotherService2();
            switch(serviceDeci){
                case 1: clearConsole(); updateOrderDetails(); break;
                case 2: clearConsole(); mainMenu(); return;
                default: System.out.println("Invalid input enter valid input"); continue L2;
            }
            break;
        }
    }

    //===Update: Quantity===
    public static void updateQuantity(int customerId, String orderIdVal, int orIndex) {
        Scanner input = new Scanner(System.in);
        System.out.println("Quantity Update");
        System.out.println("===============\n");
        System.out.println("OrderId - " + orderIdVal);
        int cIdx = searchIndex(customerId);
        if(cIdx >= 0){
            System.out.println("CustomerId - 0" + cusId[cIdx]);
            System.out.println("Name - " + cusName[cIdx]);
        }
        System.out.println();
        System.out.print("Enter your quantity update value - ");
        int newVal = input.nextInt();
        int oldVal = orderQty[orIndex];
        orderQty[orIndex] = newVal;

        //keep per-customer aggregate in sync if not cancelled
        if(status[orIndex] != CANCEL && cIdx >= 0){
            quantity[cIdx] += (newVal - oldVal);
        }

        System.out.println("\tUpdate order quantity successfully...");
        System.out.println("New order quantity - " + orderQty[orIndex]);
        System.out.println("New order value - " + (orderQty[orIndex] * UNIT_PRICE) + "\n");
        L2: while(true){
            int serviceDeci = anotherService2();
            switch (serviceDeci) {
                case 1: clearConsole(); updateOrderDetails(); break;
                case 2: clearConsole(); mainMenu(); return;
                default: System.out.println("Invalid input enter valid input"); continue L2;
            }
            break;
        }
    }

    //===Utilities (order/customer lookups & validators)===
    public static int findOrIdOfCus(int id){
		
		return orIdOfCus[id];
		}

    public static int findIndexOfOrId(String id){
        for (int i = 0; i < orderId.length; i++) if (orderId[i].equals(id)) return i;
        return -1;
    }

    public static boolean isValidateOrId(String id){ 
		return findIndexOfOrId(id) != -1; 
		}

    public static int searchIndex(int phoneNo) {
        for (int i = 0; i < cusId.length; i++){
			 if (cusId[i] == phoneNo){
				 return i;
			} 		 
		}
			
			return -1;
    }

    public static boolean isCustomer(int phoneNo){ 
		return searchIndex(phoneNo) != -1; 
		}

    public static int anotherService(){
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to place another order (Y/N) - ");
        String decision = input.next().toUpperCase();
        switch (decision){ 
			case "Y": return 1; 
			case "N": return 2; 
			default: return 3; }
    }

    public static int anotherService1() {
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to search another order details (Y/N) - ");
        String decision = input.next().toUpperCase();
        switch (decision){ 
			case "Y": return 1; 
			case "N": return 2; 
			default: return 3; }
    }

    public static int anotherService2(){
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to update another order details (Y/N) - ");
        String decision = input.next().toUpperCase();
        switch (decision) { 
			case "Y": return 1; 
			case "N": return 2; 
			default: return 3; }
    }

    public static int anotherService3(){
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to go to home page (Y/N) - ");
        String decision = input.next().toUpperCase();
        switch (decision) { 
			case "Y": return 1; 
			case "N": return 2; 
			default: return 3; }
    }

    public static void addOrderId(String id){
        String[] t = new String[orderId.length + 1];
        for (int i = 0; i < orderId.length; i++) t[i] = orderId[i];
        t[t.length - 1] = id;
        orderId = t;
    }

    public static void addNewCustomerId(int id){
        int[] t = new int[cusId.length + 1];
        for (int i = 0; i < cusId.length; i++) t[i] = cusId[i];
        t[t.length - 1] = id;
        cusId = t;
    }

    public static void addNewCustomerName(String name){
        String[] t = new String[cusName.length + 1];
        for (int i = 0; i < cusName.length; i++) t[i] = cusName[i];
        t[t.length - 1] = name;
        cusName = t;
    }

    public static void addNewQuantity(int qty){
        int[] t = new int[quantity.length + 1];
        for (int i = 0; i < quantity.length; i++) t[i] = quantity[i];
        t[t.length - 1] = qty;
        quantity = t;
    }

    public static void addOrIdAndCusIdRelation(int phoneNo){
        int[] t = new int[orIdOfCus.length + 1];
        for (int i = 0; i < orIdOfCus.length; i++) t[i] = orIdOfCus[i];
        t[t.length - 1] = phoneNo;
        orIdOfCus = t;
    }

    public static void addNewStatus(){
        int[] t = new int[status.length + 1];
        for (int i = 0; i < status.length; i++) t[i] = status[i];
        t[t.length - 1] = PREPARING;
        status = t;
    }

    public static void addOrderQty(int qty){
        int[] t = new int[orderQty.length + 1];
        for (int i = 0; i < orderQty.length; i++) t[i] = orderQty[i];
        t[t.length - 1] = qty;
        orderQty = t;
    }

    public static int confirmOrder(){
        Scanner input = new Scanner(System.in);
        System.out.print("\tAre you confirm order (Y/N) - ");
        String decision = input.next().toUpperCase();
        switch (decision) { 
			case "Y": return 1; 
			case "N": return 2; 
			default: return 3; }
    }

    public static String generateOrderId(){
        if (orderId.length == 0){
			 return "B0001";
		 }
        String ls = orderId[orderId.length - 1].substring(1);
        return String.format("B%04d", Integer.parseInt(ls) + 1);
    }

    public static boolean validatePhoneNo(String phoneNo) {
        int ch = phoneNo.charAt(0);
        return ch == '0' && phoneNo.length() == 10 && phoneNo.matches("\\d{10}");
    }

    public static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) { e.printStackTrace(); }
    }

    public static void exit() {
        clearConsole();
        System.out.println("\n\t\tYou left the program...\n");
        System.exit(0);
    }
}
