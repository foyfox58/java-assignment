// class แม่
class Vehicle {
    String brand;

    public void start() {
        System.out.println(brand + " กำลังสตาร์ท...");
    }
}

// class ลูก (สืบทอดจาก Vehicle)
class Car extends Vehicle {

    public void drive() {
        System.out.println(brand + " กำลังขับเคลื่อนบนถนน");
    }
}

// class สำหรับ main()
public class Main {
    public static void main(String[] args) {
        // สร้าง object ของ Car
        Car myCar = new Car();

        // กำหนดค่า brand
        myCar.brand = "Toyota";

        // เรียกใช้ method
        myCar.start();
        myCar.drive();
    }
}