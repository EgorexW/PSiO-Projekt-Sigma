package WeatherSystem;
import java.util.*;

public class WeatherData implements Observable
{
    private Set<Observer> observers = new java.util.HashSet<>();
    List<Weather> weatherForecast;
    Weather currentWeather;
    int index = 0;
    public WeatherData()
    {
        weatherForecast = WeatherReader.readFromFile();
        currentWeather = weatherForecast.get(index);
        index++;
        notifyObservers();
    }
    @Override
    public void attatch(WeatherSystem.Observer observer)
    {
        observers.add(observer);
        observer.update(currentWeather);
    }

    @Override
    public void notifyObservers()
    {
        for(Observer o: observers)
            o.update(currentWeather);
    }
    public void nextDay()
    {
        if(index < weatherForecast.size())
        {
            currentWeather = weatherForecast.get(index);
            index++;
        }
        notifyObservers();
    }
}
