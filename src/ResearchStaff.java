public class ResearchStaff extends Employee {

	private String researchArea;

    public ResearchStaff(int ssNo, String name, String email, String researchArea) {
        super(ssNo, name, email);
        this.researchArea = researchArea;
    }

    public String getResearchArea() {
        return researchArea;
    }

    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }
}