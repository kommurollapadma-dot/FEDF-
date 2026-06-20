import java.util.*;

// ===========================================
// PETCARE SMART VETERINARY SYSTEM
// ===========================================

public class PetCareSystem {

    static Scanner sc = new Scanner(System.in);

    // ===========================================
    // PET CLASS
    // ===========================================
    static class Pet {

        int id;
        String name;
        int severity;

        ArrayList<String> medicalRecords =
                new ArrayList<>();

        Pet(int id, String name, int severity) {

            this.id = id;
            this.name = name;
            this.severity = severity;
        }

        void addRecord(String record) {

            medicalRecords.add(record);
        }

        void display() {

            System.out.println(
                    "Pet ID: " + id);

            System.out.println(
                    "Pet Name: " + name);

            System.out.println(
                    "Severity: " + severity);

            System.out.println(
                    "Medical Records:");

            if (medicalRecords.isEmpty()) {

                System.out.println(
                        "No Records");
            }

            else {

                for (String s :
                        medicalRecords) {

                    System.out.println(s);
                }
            }
        }
    }

    // ===========================================
    // AVL TREE
    // ===========================================
    static class AVLNode {

        Pet pet;

        AVLNode left, right;

        int height;

        AVLNode(Pet pet) {

            this.pet = pet;

            height = 1;
        }
    }

    static class AVLTree {

        AVLNode root;

        int height(AVLNode node) {

            return node == null ?
                    0 : node.height;
        }

        int getBalance(AVLNode node) {

            return node == null ?
                    0 :
                    height(node.left)
                            -
                            height(node.right);
        }

        AVLNode rightRotate(AVLNode y) {

            AVLNode x = y.left;

            AVLNode t2 = x.right;

            x.right = y;

            y.left = t2;

            y.height =
                    Math.max(
                            height(y.left),
                            height(y.right))
                            + 1;

            x.height =
                    Math.max(
                            height(x.left),
                            height(x.right))
                            + 1;

            return x;
        }

        AVLNode leftRotate(AVLNode x) {

            AVLNode y = x.right;

            AVLNode t2 = y.left;

            y.left = x;

            x.right = t2;

            x.height =
                    Math.max(
                            height(x.left),
                            height(x.right))
                            + 1;

            y.height =
                    Math.max(
                            height(y.left),
                            height(y.right))
                            + 1;

            return y;
        }

        AVLNode insert(
                AVLNode node,
                Pet pet) {

            if (node == null)
                return new AVLNode(pet);

            if (pet.id < node.pet.id)

                node.left =
                        insert(node.left,
                                pet);

            else if (pet.id >
                    node.pet.id)

                node.right =
                        insert(node.right,
                                pet);

            else
                return node;

            node.height =
                    1 + Math.max(
                            height(node.left),
                            height(node.right));

            int balance =
                    getBalance(node);

            // LL
            if (balance > 1 &&
                    pet.id <
                            node.left.pet.id)

                return rightRotate(node);

            // RR
            if (balance < -1 &&
                    pet.id >
                            node.right.pet.id)

                return leftRotate(node);

            // LR
            if (balance > 1 &&
                    pet.id >
                            node.left.pet.id) {

                node.left =
                        leftRotate(node.left);

                return rightRotate(node);
            }

            // RL
            if (balance < -1 &&
                    pet.id <
                            node.right.pet.id) {

                node.right =
                        rightRotate(node.right);

                return leftRotate(node);
            }

            return node;
        }

        Pet search(
                AVLNode node,
                int id) {

            if (node == null)
                return null;

            if (id == node.pet.id)

                return node.pet;

            if (id < node.pet.id)

                return search(
                        node.left,
                        id);

            return search(
                    node.right,
                    id);
        }
    }

    // ===========================================
    // APPOINTMENT CLASS
    // ===========================================
    static class Appointment {

        int appId;

        String petName;

        String doctor;

        Appointment(
                int appId,
                String petName,
                String doctor) {

            this.appId = appId;

            this.petName = petName;

            this.doctor = doctor;
        }

        void display() {

            System.out.println(
                    appId + " "
                            + petName
                            + " "
                            + doctor);
        }
    }

    // ===========================================
    // DATA STRUCTURES
    // ===========================================

    static AVLTree tree =
            new AVLTree();

    static Queue<Appointment> queue =
            new LinkedList<>();

    static PriorityQueue<Pet> emergencyQueue =
            new PriorityQueue<>(
                    (a, b) ->
                            b.severity
                                    - a.severity);

    // ===========================================
    // REGISTER PET
    // ===========================================
    static void registerPet() {

        System.out.print(
                "Enter Pet ID: ");

        int id = sc.nextInt();

        sc.nextLine();

        System.out.print(
                "Enter Pet Name: ");

        String name =
                sc.nextLine();

        System.out.print(
                "Enter Severity: ");

        int severity =
                sc.nextInt();

        Pet pet =
                new Pet(id,
                        name,
                        severity);

        tree.root =
                tree.insert(
                        tree.root,
                        pet);

        System.out.println(
                "Pet Registered");
    }

    // ===========================================
    // VIEW PET
    // ===========================================
    static void viewPet() {

        System.out.print(
                "Enter Pet ID: ");

        int id = sc.nextInt();

        Pet pet =
                tree.search(
                        tree.root,
                        id);

        if (pet == null) {

            System.out.println(
                    "Pet Not Found");
        }

        else {

            pet.display();
        }
    }

    // ===========================================
    // ADD MEDICAL RECORD
    // ===========================================
    static void addMedicalRecord() {

        System.out.print(
                "Enter Pet ID: ");

        int id = sc.nextInt();

        sc.nextLine();

        Pet pet =
                tree.search(
                        tree.root,
                        id);

        if (pet == null) {

            System.out.println(
                    "Pet Not Found");

            return;
        }

        System.out.print(
                "Enter Record: ");

        String record =
                sc.nextLine();

        pet.addRecord(record);

        System.out.println(
                "Record Added");
    }

    // ===========================================
    // BOOK APPOINTMENT
    // ===========================================
    static void bookAppointment() {

        System.out.print(
                "Enter Appointment ID: ");

        int id = sc.nextInt();

        sc.nextLine();

        System.out.print(
                "Enter Pet Name: ");

        String petName =
                sc.nextLine();

        System.out.print(
                "Enter Doctor Name: ");

        String doctor =
                sc.nextLine();

        queue.add(
                new Appointment(
                        id,
                        petName,
                        doctor));

        System.out.println(
                "Appointment Booked");
    }

    // ===========================================
    // VIEW APPOINTMENTS
    // ===========================================
    static void viewAppointments() {

        if (queue.isEmpty()) {

            System.out.println(
                    "No Appointments");

            return;
        }

        for (Appointment a :
                queue) {

            a.display();
        }
    }

    // ===========================================
    // ADD EMERGENCY
    // ===========================================
    static void addEmergencyCase() {

        System.out.print(
                "Enter Pet ID: ");

        int id = sc.nextInt();

        sc.nextLine();

        System.out.print(
                "Enter Pet Name: ");

        String name =
                sc.nextLine();

        System.out.print(
                "Enter Severity: ");

        int severity =
                sc.nextInt();

        emergencyQueue.add(
                new Pet(id,
                        name,
                        severity));

        System.out.println(
                "Emergency Added");
    }

    // ===========================================
    // HANDLE EMERGENCY
    // ===========================================
    static void handleEmergencyCase() {

        if (emergencyQueue.isEmpty()) {

            System.out.println(
                    "No Emergency Cases");

            return;
        }

        Pet pet =
                emergencyQueue.poll();

        System.out.println(
                "Handling Emergency:");

        pet.display();
    }

    // ===========================================
    // MAIN METHOD
    // ===========================================
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println(
                    "\n===== PETCARE SMART VETERINARY SYSTEM =====");

            System.out.println(
                    "1. Register Pet");

            System.out.println(
                    "2. View Pet");

            System.out.println(
                    "3. Add Medical Record");

            System.out.println(
                    "4. Book Appointment");

            System.out.println(
                    "5. View Appointments");

            System.out.println(
                    "6. Add Emergency Case");

            System.out.println(
                    "7. Handle Emergency Case");

            System.out.println(
                    "8. Exit");

            System.out.print(
                    "Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerPet();
                    break;

                case 2:
                    viewPet();
                    break;

                case 3:
                    addMedicalRecord();
                    break;

                case 4:
                    bookAppointment();
                    break;

                case 5:
                    viewAppointments();
                    break;

                case 6:
                    addEmergencyCase();
                    break;

                case 7:
                    handleEmergencyCase();
                    break;

                case 8:
                    System.out.println(
                            "System Closed");
                    break;

                default:
                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 8);
    }
}