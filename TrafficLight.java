public class TrafficLight {

    private String color;
    private int duration; // in seconds

    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    public void changeColor(String newColor) {
        this.color = newColor;
        System.out.println("Traffic light changed to: " + newColor);
    }

    public boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    public boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }

    public void displayStatus() {
        System.out.println("Current color: " + color + " | Duration: " + duration + " seconds");
    }

    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);

        light.displayStatus();
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());

        light.changeColor("Green");
        light.displayStatus();
    }
}
