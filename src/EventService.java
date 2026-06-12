public class EventService {
    private User user;
    private VIPUser vipUser;
    private Event event;

    public EventService(User user, VIPUser vipUser, Event event) {
        this.user = user;
        this.vipUser = vipUser;
        this.event = event;
    }
    public void registerUser(){
        if (event.getCurrentCount()<event.getMaxParticipants()) {
            event.setCurrentCount(event.getCurrentCount()+1);
            System.out.println("Регистраця болду: ");
        } else {
            System.err.println("жок: ");
        }
    }
    public void cancelRegistration(){
        if (event.getCurrentCount()>0) {
            event.setCurrentCount(event.getCurrentCount()-1);
            System.err.println("Регистрация жок: ");
        } else {
            System.out.println("регистрация нет: ");
        }
    }
    public void showAllInfo(){
        System.out.println();
        System.out.println("USER");
        user.showInfo();
        System.out.println();
        System.out.println("VIP USER");
        vipUser.showInfo();
        System.out.println();
        System.out.println("EVENT");
        System.out.println(event);
    }
}
