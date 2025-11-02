package observers;

import interfaces.Observer;

public class TVDisplay implements Observer {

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
        return "TV Display -> Temp: " + temperature + "°C, Humidity: "
                + humidity + "%, Pressure: " + pressure + " hPa";
    }
}
