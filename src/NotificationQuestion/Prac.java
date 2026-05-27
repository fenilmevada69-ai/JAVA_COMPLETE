package NotificationQuestion;


interface NotificationService {
    void sendNotification(String msg);
}

class UserService{

    NotificationService notificationService;
    UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    void notifyUser(String msg) {
        notificationService.sendNotification(msg);
    }

}

class EmailNotification implements NotificationService {
    @Override
    public void sendNotification(String msg) {
        System.out.println("Email notification!--> " + msg);
    }
}

class SMSNotification implements NotificationService {
    @Override
    public void sendNotification(String msg) {
        System.out.println("SMS notification!--> " + msg);
    }
}

public class Prac {
    public static void main(String[] args) throws CloneNotSupportedException {
        EmailNotification e1 = new EmailNotification();
        SMSNotification s1 = new SMSNotification();


        UserService u1 = new UserService(e1);
        u1.notifyUser("Welcome to the system!");
    }
}
