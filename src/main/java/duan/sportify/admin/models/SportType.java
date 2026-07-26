package duan.sportify.admin.models;

public class SportType {
    private String sportTypeId;
    private String categoryName;

    public SportType() {
    }

    public SportType(String sportTypeId, String categoryName) {
        this.sportTypeId = sportTypeId;
        this.categoryName = categoryName;
    }

    public String getSportTypeId() {
        return sportTypeId;
    }

    public void setSportTypeId(String sportTypeId) {
        this.sportTypeId = sportTypeId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public String toString() {
        return categoryName;
    }
}
