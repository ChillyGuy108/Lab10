import java.util.ArrayList;
import java.util.List;


public class Faculty {
    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

	private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

	public List<Institute> getnstitutes() {
		return institutes;
	}

    public Employee getDean() {
        return dean;
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    public void setInstitutes(List<Institute> institutes) {
        this.institutes = institutes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}