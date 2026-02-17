import java.util.Scanner;

class Auth_Service {
    boolean Login() {
        return true;
    }
}

class patient_module {
    void dis() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String p_name = sc.next();
        System.out.println("Patient " + p_name + " details are shown");
    }
}

class appointment_module {
    void booking() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter doctor name: ");
        String d_name = sc.next();
        System.out.println("Dr " + d_name + " appointment is booked");
    }
}

class record_module {
    void viewRecords() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter patient name: ");
        String p_name = sc.next();
        System.out.println(p_name + " medical records are displayed");
    }
}

class notify_module {
    void notifyy() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name of patient: ");
        String p_name = sc.next();
        System.out.println("Notification is sent to " + p_name);
    }
}

public class BackendSystem {
    public static void main(String[] args) {

        Auth_Service auth = new Auth_Service();

        if (auth.Login()) {
            new patient_module().dis();
            new appointment_module().booking();
            new record_module().viewRecords();
            new notify_module().notifyy();
        }
    }
}
