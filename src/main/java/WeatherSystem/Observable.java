package WeatherSystem;

public interface Observable
{
    void attatch(Observer observer);
    void notifyObservers();
}
