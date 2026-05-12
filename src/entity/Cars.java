package entity;

public class Cars {
    private long id;
    private String carModel;
    private String name;

    public Cars() {
    }
    public Cars(long id, String carModel, String name) {
        this.id = id;
        this.carModel = carModel;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
