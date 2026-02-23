package exercise;

public class Exercise {

    private String name;
    private String image;
    private int duration;

    public Exercise() {
    }

    public Exercise(String name, String image, int duration) {
        this.name = name;
        this.image = image;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public int getDuration() {
        return duration;
    }
}