package duan.sportify.admin.models;

public class Field {
    private int fieldId;
    private String sportTypeId;
    private String nameField;
    private String descriptionField;
    private double price;
    private String image;
    private String address;
    private boolean status;

    public Field() {
    }

    public Field(int fieldId, String sportTypeId, String nameField, String descriptionField, double price, String image, String address, boolean status) {
        this.fieldId = fieldId;
        this.sportTypeId = sportTypeId;
        this.nameField = nameField;
        this.descriptionField = descriptionField;
        this.price = price;
        this.image = image;
        this.address = address;
        this.status = status;
    }

    public int getFieldId() { return fieldId; }
    public void setFieldId(int fieldId) { this.fieldId = fieldId; }

    public String getSportTypeId() { return sportTypeId; }
    public void setSportTypeId(String sportTypeId) { this.sportTypeId = sportTypeId; }

    public String getNameField() { return nameField; }
    public void setNameField(String nameField) { this.nameField = nameField; }

    public String getDescriptionField() { return descriptionField; }
    public void setDescriptionField(String descriptionField) { this.descriptionField = descriptionField; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    @Override
    public String toString() {
        return "[" + fieldId + "] " + nameField;
    }
}
