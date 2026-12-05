package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main()
    {
        java.util.List<Weather> weatherData = WeatherReader.readFromFile();
        for(Weather w: weatherData)
        {
            System.out.printf(w.toString());
        }
    }
}
