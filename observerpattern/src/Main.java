import context.WeatherStation;
import observers.PhoneDisplay;
import observers.WebDisplay;
import observers.TVDisplay;

public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        PhoneDisplay phoneDisplay = new PhoneDisplay();
        WebDisplay webDisplay = new WebDisplay();
        TVDisplay tvDisplay = new TVDisplay();

        station.addObserver(phoneDisplay);
        station.addObserver(webDisplay);
        station.addObserver(tvDisplay);

        // First date update
        System.out.println("Weather Station 1:");
        station.setMeasurements(22.5f, 60.0f, 1012.3f);

        System.out.println(phoneDisplay.getDisplayData());
        System.out.println(webDisplay.getDisplayData());
        System.out.println(tvDisplay.getDisplayData());

        // Second date update
        System.out.println("Weather Station 2:");
        station.setMeasurements(27.1f, 55.5f, 1009.8f);

        System.out.println(phoneDisplay.getDisplayData());
        System.out.println(webDisplay.getDisplayData());
        System.out.println(tvDisplay.getDisplayData());
    }
}
