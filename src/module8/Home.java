package module8;

public class Home {

    private int squareFeet;
    private String address;
    private String city;
    private String state;
    private int zipCode;
    private String modelName;
    private String saleStatus;

    // Default constructor
    public Home() {
        squareFeet = 0;
        address = "";
        city = "";
        state = "";
        zipCode = 0;
        modelName = "";
        saleStatus = "";
    }

    // Parameterized constructor
    public Home(int squareFeet, String address, String city, String state,
            int zipCode, String modelName, String saleStatus) {

        this.squareFeet = squareFeet;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.modelName = modelName;
        this.saleStatus = saleStatus;
    }

    public String addHome(int squareFeet, String address, String city,
            String state, int zipCode, String modelName, String saleStatus) {

        try {
            this.squareFeet = squareFeet;
            this.address = address;
            this.city = city;
            this.state = state;
            this.zipCode = zipCode;
            this.modelName = modelName;
            this.saleStatus = saleStatus;

            return "Home added successfully.";

        } catch (Exception e) {
            return "Unable to add home.";
        }
    }

    public String removeHome() {

        try {
            squareFeet = 0;
            address = "";
            city = "";
            state = "";
            zipCode = 0;
            modelName = "";
            saleStatus = "";

            return "Home removed successfully.";

        } catch (Exception e) {
            return "Unable to remove home.";
        }
    }

    public String updateHome(String saleStatus) {

        try {
            this.saleStatus = saleStatus;
            return "Home updated successfully.";

        } catch (Exception e) {
            return "Unable to update home.";
        }
    }

    public String[] listHome() {

        try {

            String[] homeInfo = {
                    "Square Feet: " + squareFeet,
                    "Address: " + address,
                    "City: " + city,
                    "State: " + state,
                    "Zip Code: " + zipCode,
                    "Model Name: " + modelName,
                    "Sale Status: " + saleStatus
            };

            return homeInfo;

        } catch (Exception e) {

            return new String[] { "Unable to list home information." };

        }
    }
}
