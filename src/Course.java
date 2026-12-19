public class Course {

	private String id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course(String id, String name, int weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String name;

    public int getWeeklyDuration() {
        return weeklyDuration;
    }

    public void setWeeklyDuration(int weeklyDuration) {
        this.weeklyDuration = weeklyDuration;
    }

    private int weeklyDuration;

}