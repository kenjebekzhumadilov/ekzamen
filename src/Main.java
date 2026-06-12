//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = new User(1L,"Kenjebek","kenjebek@gmail.com",26);
        VIPUser vipUser = new VIPUser(2L,"Jodar","jodar@gmail.com",20,10);
        Event event = new Event(1L,"Peaksoft",EventType.SEMINAR,6);
        EventService service = new EventService(user,vipUser,event);
        service.registerUser();
        service.registerUser();
        service.registerUser();
        service.cancelRegistration();
        service.showAllInfo();
    }
}