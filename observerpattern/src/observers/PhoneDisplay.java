package observers;

import interfaces.Observer;

public class PhoneDisplay implements Observer {

    private float temperature;
    private float humidity;
    private float pressure;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    public String getDisplayData() {
        return "Phone Display -> Temp: " + temperature + "°C, Humidity: "
                + humidity + "%, Pressure: " + pressure + " hPa";
    }
}
