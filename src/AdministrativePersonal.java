public class AdministrativePersonal extends Employee {

    public AdministrativePersonal(int ssNo, String name, String email, String position) {
        super(ssNo, name, email);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    private String position;

}