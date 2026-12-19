import java.util.Date;

public class Project {

	private String name;
	private Date start;

    public Date getEnd() {
        return end;
    }

    public void setEnd(Date end) {
        this.end = end;
    }

    public String getName() {
        return name;
    }

    public Project(Date end, String name, Date start) {
        this.end = end;
        this.name = name;
        this.start = start;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getStart() {
        return start;
    }

    public void setStart(Date start) {
        this.start = start;
    }

    private Date end;

}