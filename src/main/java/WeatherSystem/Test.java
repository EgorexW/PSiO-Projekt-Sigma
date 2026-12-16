package WeatherSystem;

public class Test
{
    public static void main()
    {
        WeatherData weatherData = new WeatherSystem.WeatherData();
        Machines.Content.WeatherStation.WeatherStation station1 = new Machines.Content.WeatherStation.WeatherStation("Pogodynka");
        weatherData.attatch(station1);
        System.out.println(station1.getTemperature());
        weatherData.nextDay();
        System.out.println(station1.getTemperature());
    }
}
