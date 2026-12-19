import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchStaff {

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy, int weeklyLoad) {
        super(ssNo, name, email, fieldOfStudy);
        this.weeklyLoad = weeklyLoad;
    }


    private int weeklyLoad;
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public int getWeeklyLoad() {
        return weeklyLoad;
    }

    public void setWeeklyLoad(int weeklyLoad) {
        this.weeklyLoad = weeklyLoad;
    }

    /**
	 * 
	 * @param course
	 */
	public void teach(Course course) {
        courses.add(course);
	}

}