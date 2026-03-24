class Car {
    // 1. properties (private)
    private String brand;
    private int speed;

    // 2. setter
    public void setBrand(String newBrand) {
        brand = newBrand;
    }

    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }

    // 3. getter
    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    // 4. method แสดงข้อมูล
    public void displayInfo() {
        System.out.println("Car brand: " + brand + ", Speed: " + speed + " km/h");
    }
}

// class สำหรับ main()
public class Main {
    public static void main(String[] args) {
        // สร้าง object
        Car myCar = new Car();

        // ใช้ setter กำหนดค่า
        myCar.setBrand("Toyota");
        myCar.setSpeed(120);

        // แสดงผล
        myCar.displayInfo();
    }
}