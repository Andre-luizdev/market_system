package entities;

public class Sections {

    private String name;
    private String type;

    public Sections(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public Sections() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Sections{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
