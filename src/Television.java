public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " (TV) đang bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " (TV) đang tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " kết nối Wifi");
    }
}