public class cloth {
     String name;
    double price;

    cloth(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return "Name: " + name + ", Price: $" + price;
    }
}
