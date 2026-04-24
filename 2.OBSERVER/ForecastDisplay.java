public class ForecastDisplay implements Observer, DisplayElement {
    private float humidity;
    private float pressure;
    private final WeatherData weatherData;

    public ForecastDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update() {
        this.humidity = weatherData.getHumidity();
        this.pressure = weatherData.getPressure();
        display();
    }

    @Override
    public void display() {
        System.out.println("Forecasting -- Humidify: " + humidity
            + " pressure: " + pressure);
    }
    
}
