import java.util.ArrayList;
import java.util.List;

public class Institute {

	private String name;
	private String address;
    private List<ResearchStaff> researchStaff = new ArrayList<>();

    public String getAddress() {
        return address;
    }

    public Institute(String address, String name, List<ResearchStaff> researchStaff) {
        this.address = address;
        this.name = name;
        this.researchStaff = researchStaff;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ResearchStaff> getResearchStaff() {
        return researchStaff;
    }

    public void setResearchStaff(List<ResearchStaff> researchStaff) {
        this.researchStaff = researchStaff;
    }
}