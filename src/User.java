public class User extends Person implements Printable{
    private String  email;
    private int age;

    public User(Long id, String fullName, String email, int age) {
        super(id, fullName);
        this.email = email;
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public void showInfo() {
        System.out.println("ID: "+this.getId());
        System.out.println("FullName:"+ this.getFullName());
        System.out.println("Email:"+this.email);
        System.out.println("Age:"+this.age);
    }

    @Override
    public void printInfo() {
        showInfo();
    }
}
