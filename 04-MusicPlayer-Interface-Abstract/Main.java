// 1. interface
interface Playable {
    void play();
}

// 2. abstract class
abstract class MusicDevice {
    String brand;

    // method ปกติ
    public void info() {
        System.out.println("เครื่องเล่นเพลงยี่ห้อ " + brand);
    }

    // abstract method
    abstract void connect();
}

// 3. CDPlayer
class CDPlayer extends MusicDevice implements Playable {

    @Override
    public void connect() {
        System.out.println("เชื่อมต่อแผ่น CD...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก CD");
    }
}

// 4. Smartphone
class Smartphone extends MusicDevice implements Playable {

    @Override
    public void connect() {
        System.out.println("เชื่อมต่อผ่าน Bluetooth...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก Spotify");
    }
}

// 5. main()
public class Main {
    public static void main(String[] args) {

        // CD Player
        CDPlayer cd = new CDPlayer();
        cd.brand = "Sony";
        cd.connect();
        cd.info();
        cd.play();

        System.out.println("------");

        // Smartphone
        Smartphone phone = new Smartphone();
        phone.brand = "Apple";
        phone.connect();
        phone.info();
        phone.play();
    }
}