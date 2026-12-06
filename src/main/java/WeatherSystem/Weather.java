package WeatherSystem;

public class Weather
{
    String date;
    WeatherTypes type;
    double temperature;
    double humidity; // wartosci od 0 do 1 jako procenty


    public Weather(String date, WeatherTypes type, double temperature, double humidity) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.type = type;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public WeatherTypes getType() {
        return type;
    }

    public void setType(WeatherTypes type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Date: " + date + "\nType: " + type + "\nTemperature: " + temperature + "\nHumidity: " + humidity + "\n";
    }
}
