package edu.kirkwood.model.flower;

public class FlowerData {

    private int id;
    private String common_name;
    private String scientific_name;
    private String family_common_name;
    private String family;
    private String genus;
    private String image_url;

    public String getCommon_name() {
        return common_name;
    }

    public String getFamily() {
        return family;
    }

    public int getId() {
        return id;
    }

    public String getScientific_name() {
        return scientific_name;
    }

    public String getFamily_common_name() {
        return family_common_name;
    }

    public String getGenus() {
        return genus;
    }

    public String getImage_url() {
        return image_url;
    }

    @Override
    public String toString() {
        return "FlowerData{" +
                "id=" + id +
                ", common_name='" + common_name + '\'' +
                ", scientific_name='" + scientific_name + '\'' +
                ", family_common_name='" + family_common_name + '\'' +
                ", family='" + family + '\'' +
                ", genus='" + genus + '\'' +
                ", image_url='" + image_url + '\'' +
                '}';
    }
}
