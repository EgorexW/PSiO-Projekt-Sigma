package WeatherSystem;
import java.util.*;
public class WeatherReader
{
    private final static java.io.File file = new java.io.File("./src/WeatherData.txt");
    static java.util.Scanner input;
    //date;type;temperature;humidity
    private static final int DATE_COLUMN = 0, TYPE_COLUMN = 1,TEMPERATURE_COLUMN = 2, HUMIDITY_COLUMN = 3;
    public static List<Weather> readFromFile()
    {
        List<Weather> weatherData = new java.util.ArrayList<>();
        try
        {
            input = new java.util.Scanner(file);
            while (input.hasNextLine())
            {

                String[] rowData = input.nextLine().split(";");
                double temperature = Double.parseDouble(rowData[TEMPERATURE_COLUMN]);
                double humidity = Double.parseDouble(rowData[HUMIDITY_COLUMN]);
                weatherData.add(new Weather(rowData[DATE_COLUMN],WeatherTypes.valueOf(rowData[TYPE_COLUMN]),temperature,humidity));
            }
        }
        catch (java.io.FileNotFoundException e)
        {
            System.out.println("FILE NOT FOUND");
            return null;
        }
        return weatherData;
    }
}
