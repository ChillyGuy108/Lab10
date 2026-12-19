public class ProjectParticipation {

	public int hours;
    private ResearchStaff researchStaff;

    public Project getProject() {
        return project;
    }

    public ProjectParticipation(int hours, Project project, ResearchStaff researchStaff) {
        this.hours = hours;
        this.project = project;
        this.researchStaff = researchStaff;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public ResearchStaff getResearchStaff() {
        return researchStaff;
    }

    public void setResearchStaff(ResearchStaff researchStaff) {
        this.researchStaff = researchStaff;
    }

    private Project project;

}